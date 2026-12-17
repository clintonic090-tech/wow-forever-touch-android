package app.gamenative.ui.screen.wow.touch

import android.os.Handler
import android.os.Looper
import com.winlator.xserver.Keyboard
import com.winlator.xserver.Pointer
import com.winlator.xserver.Window
import com.winlator.xserver.WindowManager
import com.winlator.xserver.XKeycode
import com.winlator.xserver.XServer
import com.winlator.xserver.events.Event
import timber.log.Timber
import kotlin.math.abs

interface TouchInputSink {
    fun pressKey(key: XKeycode)
    fun releaseKey(key: XKeycode)
    fun pressPointerButton(button: Pointer.Button)
    fun releasePointerButton(button: Pointer.Button)
    fun movePointerDelta(dx: Int, dy: Int)
}

class XServerTouchInputSink(
    private val xServerProvider: () -> XServer?,
) : TouchInputSink {

    private fun ensureGameWindowFocused(xServer: XServer) {
        try {
            xServer.lock(XServer.Lockable.WINDOW_MANAGER, XServer.Lockable.INPUT_DEVICE).use {
                val wm = xServer.windowManager
                val current = wm.focusedWindow
                if (current != null && current !== wm.rootWindow && current.hasEventListenerFor(Event.KEY_PRESS)) {
                    return
                }
                val candidate = findFocusableKeyWindow(wm.rootWindow)
                if (candidate != null && candidate !== current) {
                    val parentIsRoot = candidate.parent === wm.rootWindow
                    wm.setFocus(
                        candidate,
                        if (parentIsRoot) WindowManager.FocusRevertTo.POINTER_ROOT else WindowManager.FocusRevertTo.PARENT,
                    )
                    runCatching {
                        xServer.winHandler?.bringToFront(candidate.className, candidate.handle)
                    }
                    Timber.d("TouchX11Sink restored focus to window=%s (%s)", candidate.name, candidate.className)
                }
            }
        } catch (t: Throwable) {
            Timber.w(t, "TouchX11Sink focus check failed")
        }
    }

    private fun findFocusableKeyWindow(window: Window): Window? {
        val children = window.children
        for (i in children.indices.reversed()) {
            val child = children[i]
            if (!child.attributes.isMapped()) continue
            findFocusableKeyWindow(child)?.let { return it }
            if (child.isApplicationWindow() && child.hasEventListenerFor(Event.KEY_PRESS)) {
                return child
            }
        }
        for (i in children.indices.reversed()) {
            val child = children[i]
            if (child.attributes.isMapped() && child.hasEventListenerFor(Event.KEY_PRESS)) {
                return child
            }
        }
        return null
    }

    override fun pressKey(key: XKeycode) {
        val xServer = xServerProvider() ?: return
        ensureGameWindowFocused(xServer)
        val idx = (key.id.toInt() - Keyboard.MIN_KEYCODE) * Keyboard.KEYSYMS_PER_KEYCODE
        val baseSym = if (idx in xServer.keyboard.keysyms.indices) xServer.keyboard.keysyms[idx] else 0
        val shiftSym = if (idx + 1 in xServer.keyboard.keysyms.indices) xServer.keyboard.keysyms[idx + 1] else 0
        if (baseSym != 0 && shiftSym != 0) {
            xServer.injectKeyPress(key, baseSym, shiftSym, false)
        } else {
            xServer.injectKeyPress(key, baseSym, false)
        }
    }

    override fun releaseKey(key: XKeycode) {
        xServerProvider()?.injectKeyRelease(key)
    }

    override fun pressPointerButton(button: Pointer.Button) {
        xServerProvider()?.injectPointerButtonPress(button)
    }

    override fun releasePointerButton(button: Pointer.Button) {
        xServerProvider()?.injectPointerButtonRelease(button)
    }

    override fun movePointerDelta(dx: Int, dy: Int) {
        if (dx != 0 || dy != 0) {
            xServerProvider()?.injectPointerMoveDelta(dx, dy)
        }
    }
}

/**
 * Coordinates multi-touch spell casting, sticky/chorded modifiers, 8-way WASD/QE movement,
 * and right-click camera orbiting into the running WoW Forever XServer.
 */
class TouchX11Controller(
    private val sink: TouchInputSink,
    private val minTapHoldMs: Long = DEFAULT_MIN_TAP_HOLD_MS,
    private val clockMs: () -> Long = { System.nanoTime() / 1_000_000L },
    private val scheduleDelayed: ((delayMs: Long, action: () -> Unit) -> Unit)? = null,
    private val onInputFeedback: ((String) -> Unit)? = null,
) {
    private val lock = Any()
    private val keyRefCounts = HashMap<XKeycode, Int>()
    private val activeMoveKeys = LinkedHashSet<XKeycode>()
    private val stickyModifiers = LinkedHashSet<SpellModifier>()
    private val activeSlotTokens = HashMap<String, ActiveSlotPress>()
    private val activeSlotMouseButtons = HashMap<String, ActiveMousePress>()

    private var cameraOrbitActive = false
    private var cameraRemainderX = 0f
    private var cameraRemainderY = 0f

    private data class ActiveSlotPress(
        val keys: List<XKeycode>,
        val pressedAtMs: Long,
    )

    private data class ActiveMousePress(
        val button: Pointer.Button,
        val pressedAtMs: Long,
    )

    fun pressKeyRef(key: XKeycode) = synchronized(lock) {
        val prev = keyRefCounts[key] ?: 0
        keyRefCounts[key] = prev + 1
        if (prev == 0) {
            sink.pressKey(key)
        }
    }

    fun releaseKeyRef(key: XKeycode) = synchronized(lock) {
        val prev = keyRefCounts[key] ?: 0
        if (prev <= 1) {
            keyRefCounts.remove(key)
            if (prev == 1) {
                sink.releaseKey(key)
            }
        } else {
            keyRefCounts[key] = prev - 1
        }
    }

    fun setStickyModifier(modifier: SpellModifier, active: Boolean) = synchronized(lock) {
        val modKey = modifier.xKeycode ?: return@synchronized
        val wasActive = stickyModifiers.contains(modifier)
        if (active && !wasActive) {
            stickyModifiers.add(modifier)
            pressKeyRef(modKey)
        } else if (!active && wasActive) {
            stickyModifiers.remove(modifier)
            releaseKeyRef(modKey)
        }
    }

    fun pressSpellSlot(slot: SpellSlot) {
        var feedback: String? = null
        synchronized(lock) {
            if (activeSlotTokens.containsKey(slot.id) || activeSlotMouseButtons.containsKey(slot.id)) {
                return
            }
            val now = clockMs()
            when (slot.key) {
                SpellKey.MOUSE_LEFT -> {
                    activeSlotMouseButtons[slot.id] = ActiveMousePress(Pointer.Button.BUTTON_LEFT, now)
                    sink.pressPointerButton(Pointer.Button.BUTTON_LEFT)
                    feedback = "${slot.keybindBadge} • ${slot.label}"
                }
                SpellKey.MOUSE_RIGHT -> {
                    activeSlotMouseButtons[slot.id] = ActiveMousePress(Pointer.Button.BUTTON_RIGHT, now)
                    sink.pressPointerButton(Pointer.Button.BUTTON_RIGHT)
                    feedback = "${slot.keybindBadge} • ${slot.label}"
                }
                else -> {
                    val mainKey = slot.key.xKeycode ?: return
                    val pressedKeys = ArrayList<XKeycode>(2)
                    slot.modifier.xKeycode?.let { modKey ->
                        pressKeyRef(modKey)
                        pressedKeys.add(modKey)
                    }
                    pressKeyRef(mainKey)
                    pressedKeys.add(mainKey)
                    activeSlotTokens[slot.id] = ActiveSlotPress(pressedKeys, now)
                    feedback = "${slot.keybindBadge} • ${slot.label}"
                }
            }
        }
        feedback?.let { onInputFeedback?.invoke(it) }
    }

    fun releaseSpellSlot(slotId: String) {
        val scheduler = scheduleDelayed
        var remainingMs = 0L
        var mouseToRelease: Pointer.Button? = null
        var keysToRelease: List<XKeycode>? = null

        synchronized(lock) {
            val mouse = activeSlotMouseButtons.remove(slotId)
            val keys = activeSlotTokens.remove(slotId)
            val now = clockMs()
            if (mouse != null) {
                mouseToRelease = mouse.button
                remainingMs = maxOf(remainingMs, minTapHoldMs - (now - mouse.pressedAtMs))
            }
            if (keys != null) {
                keysToRelease = keys.keys
                remainingMs = maxOf(remainingMs, minTapHoldMs - (now - keys.pressedAtMs))
            }
        }

        val doRelease: () -> Unit = {
            synchronized(lock) {
                mouseToRelease?.let { sink.releasePointerButton(it) }
                keysToRelease?.let { list ->
                    for (i in list.indices.reversed()) {
                        releaseKeyRef(list[i])
                    }
                }
            }
            Unit
        }

        if (scheduler != null && remainingMs > 0L) {
            scheduler(remainingMs, doRelease)
        } else {
            doRelease()
        }
    }

    fun tapKey(key: XKeycode, label: String? = null) {
        pressKeyRef(key)
        label?.let { onInputFeedback?.invoke(it) }
        val scheduler = scheduleDelayed
        if (scheduler != null && minTapHoldMs > 0L) {
            scheduler(minTapHoldMs) { releaseKeyRef(key) }
        } else {
            releaseKeyRef(key)
        }
    }

    fun tapChord(modifier: SpellModifier, key: XKeycode, label: String? = null) {
        val modKey = modifier.xKeycode
        if (modKey == null) {
            tapKey(key, label)
            return
        }
        synchronized(lock) {
            pressKeyRef(modKey)
            pressKeyRef(key)
        }
        label?.let { onInputFeedback?.invoke(it) }
        val doRelease: () -> Unit = {
            synchronized(lock) {
                releaseKeyRef(key)
                releaseKeyRef(modKey)
            }
        }
        val scheduler = scheduleDelayed
        if (scheduler != null && minTapHoldMs > 0L) {
            scheduler(minTapHoldMs, doRelease)
        } else {
            doRelease()
        }
    }

    fun updateMovementVector(
        normalizedX: Float,
        normalizedY: Float,
        strafeMode: Boolean,
        deadzone: Float = 0.24f,
    ) = synchronized(lock) {
        val desired = LinkedHashSet<XKeycode>(2)
        val leftKey = if (strafeMode) XKeycode.KEY_Q else XKeycode.KEY_A
        val rightKey = if (strafeMode) XKeycode.KEY_E else XKeycode.KEY_D

        if (normalizedY <= -deadzone) desired.add(XKeycode.KEY_W)
        if (normalizedY >= deadzone) desired.add(XKeycode.KEY_S)
        if (normalizedX <= -deadzone) desired.add(leftKey)
        if (normalizedX >= deadzone) desired.add(rightKey)

        val toRelease = activeMoveKeys.filter { it !in desired }
        val toPress = desired.filter { it !in activeMoveKeys }

        for (k in toRelease) {
            activeMoveKeys.remove(k)
            releaseKeyRef(k)
        }
        for (k in toPress) {
            activeMoveKeys.add(k)
            pressKeyRef(k)
        }
    }

    fun clearMovement() = updateMovementVector(0f, 0f, strafeMode = true)

    fun beginCameraOrbit() = synchronized(lock) {
        if (!cameraOrbitActive) {
            cameraOrbitActive = true
            cameraRemainderX = 0f
            cameraRemainderY = 0f
            sink.pressPointerButton(Pointer.Button.BUTTON_RIGHT)
        }
    }

    fun moveCameraOrbit(deltaX: Float, deltaY: Float, sensitivity: Float) = synchronized(lock) {
        if (!cameraOrbitActive) beginCameraOrbit()
        val scaledX = (deltaX * sensitivity) + cameraRemainderX
        val scaledY = (deltaY * sensitivity) + cameraRemainderY
        val intX = scaledX.toInt()
        val intY = scaledY.toInt()
        cameraRemainderX = scaledX - intX
        cameraRemainderY = scaledY - intY
        if (abs(intX) > 0 || abs(intY) > 0) {
            sink.movePointerDelta(intX, intY)
        }
    }

    fun endCameraOrbit() = synchronized(lock) {
        if (cameraOrbitActive) {
            cameraOrbitActive = false
            cameraRemainderX = 0f
            cameraRemainderY = 0f
            sink.releasePointerButton(Pointer.Button.BUTTON_RIGHT)
        }
    }

    fun clickMouse(button: Pointer.Button) {
        synchronized(lock) {
            sink.pressPointerButton(button)
        }
        val scheduler = scheduleDelayed
        if (scheduler != null && minTapHoldMs > 0L) {
            scheduler(minTapHoldMs) {
                synchronized(lock) {
                    sink.releasePointerButton(button)
                }
            }
        } else {
            synchronized(lock) {
                sink.releasePointerButton(button)
            }
        }
    }

    fun scrollWheel(zoomIn: Boolean) = synchronized(lock) {
        val btn = if (zoomIn) Pointer.Button.BUTTON_SCROLL_UP else Pointer.Button.BUTTON_SCROLL_DOWN
        sink.pressPointerButton(btn)
        sink.releasePointerButton(btn)
    }

    fun releaseAll() = synchronized(lock) {
        if (cameraOrbitActive) {
            cameraOrbitActive = false
            cameraRemainderX = 0f
            cameraRemainderY = 0f
            sink.releasePointerButton(Pointer.Button.BUTTON_RIGHT)
        }
        for (mouse in activeSlotMouseButtons.values) {
            sink.releasePointerButton(mouse.button)
        }
        activeSlotMouseButtons.clear()
        activeSlotTokens.clear()
        activeMoveKeys.clear()
        stickyModifiers.clear()
        val heldKeys = keyRefCounts.keys.toList()
        keyRefCounts.clear()
        for (key in heldKeys) {
            sink.releaseKey(key)
        }
    }

    companion object {
        const val DEFAULT_MIN_TAP_HOLD_MS = 75L

        fun mainThreadScheduler(): (Long, () -> Unit) -> Unit {
            val handler = Handler(Looper.getMainLooper())
            return { delayMs, action -> handler.postDelayed(action, delayMs) }
        }
    }
}
