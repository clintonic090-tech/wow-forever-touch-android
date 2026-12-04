package app.gamenative.ui.screen.wow.touch

import com.winlator.xserver.Pointer
import com.winlator.xserver.XKeycode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UniversalTouchDeckTest {

    private class RecordingSink : TouchInputSink {
        val events = mutableListOf<String>()

        override fun pressKey(key: XKeycode) {
            events.add("KD:${key.name}")
        }

        override fun releaseKey(key: XKeycode) {
            events.add("KU:${key.name}")
        }

        override fun pressPointerButton(button: Pointer.Button) {
            events.add("MD:${button.name}")
        }

        override fun releasePointerButton(button: Pointer.Button) {
            events.add("MU:${button.name}")
        }

        override fun movePointerDelta(dx: Int, dy: Int) {
            events.add("MM:$dx,$dy")
        }
    }

    @Test
    fun autoMode_barPhonePortrait_usesSplitWithExact16By9TopAndCutoutSpacer() {
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 1080,
            windowHeightPx = 2400,
            posture = DevicePostureState(),
        )
        assertEquals(ResolvedTouchPresentation.SPLIT_TOP_BOTTOM, presentation)

        val split = computeSplitDisplayLayout(
            totalWidthPx = 1080,
            totalHeightPx = 2400,
            topCutoutInsetPx = 88,
            minDividerHeightPx = 80,
            preferredTopRatio = 0.50f,
            fitPortraitTo16By9 = true,
            posture = DevicePostureState(),
        )
        assertFalse(split.alignedToHardwareHinge)
        assertEquals(88, split.topCutoutSpacerPx)
        // Exact 16:9 height for 1080px width = 608px, clamped cleanly above 30% of usable height (670px)
        assertTrue(split.topDisplayHeightPx in 608..700)
        assertEquals(2400, split.topCutoutSpacerPx + split.topDisplayHeightPx + split.dividerHeightPx + split.bottomDeckHeightPx)

        val res = fitUniversalScreenSize("1280x720", windowWidth = 1080, windowHeight = 2400, mode = TouchLayoutMode.AUTO)
        assertEquals("1280x720", res)
    }

    @Test
    fun autoMode_barPhoneLandscape_usesFloatingLandscapeOverlayAndWideRender() {
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 2400,
            windowHeightPx = 1080,
            posture = DevicePostureState(),
        )
        assertEquals(ResolvedTouchPresentation.LANDSCAPE_OVERLAY, presentation)

        val res = fitUniversalScreenSize("1280x720", windowWidth = 2400, windowHeight = 1080, mode = TouchLayoutMode.AUTO)
        val (w, h) = res.split("x").map { it.toInt() }
        assertTrue("Expected ~2.22:1 landscape aspect, got $w x $h", w.toFloat() / h in 2.15f..2.28f)
    }

    @Test
    fun autoMode_foldableFlexHinge_snapsToHardwareHingeInSplitMode() {
        val posture = DevicePostureState(
            hasHorizontalHinge = true,
            isHalfOpened = true,
            hingeTopPx = 960,
            hingeBottomPx = 1008,
        )
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 2184,
            windowHeightPx = 1968,
            posture = posture,
        )
        assertEquals(ResolvedTouchPresentation.SPLIT_TOP_BOTTOM, presentation)

        val split = computeSplitDisplayLayout(
            totalWidthPx = 2184,
            totalHeightPx = 1968,
            topCutoutInsetPx = 0,
            minDividerHeightPx = 80,
            preferredTopRatio = 0.50f,
            fitPortraitTo16By9 = true,
            posture = posture,
        )
        assertTrue(split.alignedToHardwareHinge)
        assertEquals(944, split.topDisplayHeightPx)
        assertEquals(944, split.bottomDeckHeightPx)
    }

    @Test
    fun spellTapAndModifiers_respectStickyShiftAnd75msMinHold() {
        val sink = RecordingSink()
        var nowMs = 500L
        var scheduledDelay: Long? = null
        var scheduledAction: (() -> Unit)? = null
        val controller = TouchX11Controller(
            sink = sink,
            minTapHoldMs = 75L,
            clockMs = { nowMs },
            scheduleDelayed = { d, action ->
                scheduledDelay = d
                scheduledAction = action
            },
        )
        val shiftSpell = SpellSlot(
            id = "p1_s0",
            label = "Kick",
            key = SpellKey.KEY_1,
            modifier = SpellModifier.SHIFT,
            glyph = SpellGlyph.FIST,
            school = SpellSchoolColor.BLOOD,
        )

        controller.setStickyModifier(SpellModifier.SHIFT, true)
        controller.pressSpellSlot(shiftSpell)
        nowMs += 25L
        controller.releaseSpellSlot(shiftSpell.id)

        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_1"), sink.events)
        assertEquals(50L, scheduledDelay)
        scheduledAction!!.invoke()
        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_1", "KU:KEY_1"), sink.events)

        controller.setStickyModifier(SpellModifier.SHIFT, false)
        assertEquals("KU:KEY_SHIFT_L", sink.events.last())
    }

    @Test
    fun allClassPresetsAndCatalogs_areComplete() {
        for (preset in WowClassPreset.entries) {
            val cfg = TouchDeckConfig(selectedClass = preset)
            for (page in 0..2) {
                val slots = cfg.resolvedSpellsForPage(page)
                assertEquals(12, slots.size)
                assertEquals(12, slots.map { it.id }.toSet().size)
            }
            assertTrue(TouchSpellPresets.classAbilityCatalog(preset).size >= 12)
        }
    }

    @Test
    fun inputPlayStyles_resolveLayoutGamepadAndOverlayFlagsCorrectly() {
        val touch = TouchDeckConfig(inputStyle = InputPlayStyle.TOUCH_DECK, layoutMode = TouchLayoutMode.AUTO)
        assertEquals(TouchLayoutMode.AUTO, touch.effectiveLayoutMode)
        assertTrue(touch.usesTouchControls)
        assertTrue(touch.usesDirectTouchMode)
        assertFalse(touch.enablesGamePad)
        assertTrue(touch.suppressesVirtualGamepadOverlay)

        val controller = TouchDeckConfig(inputStyle = InputPlayStyle.CONTROLLER, layoutMode = TouchLayoutMode.SPLIT_TOP_BOTTOM)
        assertEquals(TouchLayoutMode.FULLSCREEN_CLEAN, controller.effectiveLayoutMode)
        assertFalse(controller.usesTouchControls)
        assertFalse(controller.usesDirectTouchMode)
        assertTrue(controller.enablesGamePad)
        assertFalse(controller.suppressesVirtualGamepadOverlay)

        val kbMouse = TouchDeckConfig(inputStyle = InputPlayStyle.KEYBOARD_MOUSE, layoutMode = TouchLayoutMode.SPLIT_TOP_BOTTOM)
        assertEquals(TouchLayoutMode.FULLSCREEN_CLEAN, kbMouse.effectiveLayoutMode)
        assertFalse(kbMouse.usesTouchControls)
        assertFalse(kbMouse.usesDirectTouchMode)
        assertFalse(kbMouse.enablesGamePad)
        assertTrue(kbMouse.suppressesVirtualGamepadOverlay)

        val hybrid = TouchDeckConfig(inputStyle = InputPlayStyle.HYBRID_CONTROLLER_TOUCH, layoutMode = TouchLayoutMode.AUTO)
        assertEquals(TouchLayoutMode.AUTO, hybrid.effectiveLayoutMode)
        assertTrue(hybrid.usesTouchControls)
        assertTrue(hybrid.usesDirectTouchMode)
        assertTrue(hybrid.enablesGamePad)
        assertTrue(hybrid.suppressesVirtualGamepadOverlay)
    }
}
