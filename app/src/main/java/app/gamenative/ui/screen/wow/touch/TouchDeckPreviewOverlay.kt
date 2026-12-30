package app.gamenative.ui.screen.wow.touch

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.gamenative.PluviaApp
import app.gamenative.events.AndroidEvent
import app.gamenative.ui.enums.Orientation
import app.gamenative.ui.theme.WowBronze
import app.gamenative.ui.theme.WowGold
import app.gamenative.ui.theme.WowMuted
import com.winlator.xserver.Pointer
import com.winlator.xserver.XKeycode
import java.util.EnumSet

/**
 * Interactive preview & customizer accessible directly from the launcher on any Android phone,
 * showing the live resolved mode (Portrait Split, Landscape Floating MMO Overlay, or Flex Split).
 */
@Composable
fun TouchDeckPreviewOverlay(
    activity: Activity?,
    config: TouchDeckConfig,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onClose: () -> Unit,
) {
    val posture = rememberDevicePostureState(activity)
    var lastEvent by remember { mutableStateOf("Tap spells, drag stick, or rotate phone to preview Portrait Split & Landscape Overlay") }
    var isEditMode by remember { mutableStateOf(false) }
    var isLayoutMode by remember { mutableStateOf(false) }
    var showClassPicker by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var editingSlot by remember { mutableStateOf<SpellSlot?>(null) }
    var stickyShift by remember { mutableStateOf(false) }
    var stickyCtrl by remember { mutableStateOf(false) }
    var stickyAlt by remember { mutableStateOf(false) }

    val previewSink = remember {
        object : TouchInputSink {
            override fun pressKey(key: XKeycode) {
                lastEvent = "X11 KeyDown: ${key.name}"
            }

            override fun releaseKey(key: XKeycode) {
                lastEvent = "X11 KeyUp: ${key.name}"
            }

            override fun pressPointerButton(button: Pointer.Button) {
                lastEvent = "X11 MouseDown: ${button.name}"
            }

            override fun releasePointerButton(button: Pointer.Button) {
                lastEvent = "X11 MouseUp: ${button.name}"
            }

            override fun movePointerDelta(dx: Int, dy: Int) {
                lastEvent = "X11 Camera Orbit Delta: dx=$dx, dy=$dy"
            }
        }
    }
    val controller = remember(previewSink) { TouchX11Controller(previewSink) }

    DisposableEffect(controller) {
        onDispose {
            controller.releaseAll()
            PluviaApp.events.emit(AndroidEvent.SetAllowedOrientation(EnumSet.of(Orientation.UNSPECIFIED)))
        }
    }

    LaunchedEffect(config.forcesPortraitForFishing) {
        PluviaApp.events.emit(
            AndroidEvent.SetAllowedOrientation(
                if (config.forcesPortraitForFishing) {
                    EnumSet.of(Orientation.PORTRAIT)
                } else {
                    EnumSet.of(Orientation.UNSPECIFIED)
                },
            ),
        )
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF05080F)),
    ) {
        val density = LocalDensity.current
        val totalWidthPx = constraints.maxWidth
        val totalHeightPx = constraints.maxHeight
        val cutoutTopPx = WindowInsets.displayCutout.getTop(density)
        val minDividerPx = with(density) { 36.dp.roundToPx() }
        val presentation = remember(config.layoutMode, config.forcesPortraitForFishing, totalWidthPx, totalHeightPx, posture) {
            resolveTouchPresentation(
                mode = config.layoutMode,
                windowWidthPx = totalWidthPx,
                windowHeightPx = totalHeightPx,
                posture = posture,
                forceVerticalSplit = config.forcesPortraitForFishing,
            )
        }
        val split = remember(totalWidthPx, totalHeightPx, cutoutTopPx, minDividerPx, config.splitRatio, config.fitPortraitTo16By9, posture) {
            computeSplitDisplayLayout(
                totalWidthPx = totalWidthPx,
                totalHeightPx = totalHeightPx,
                topCutoutInsetPx = cutoutTopPx,
                minDividerHeightPx = minDividerPx,
                preferredTopRatio = config.splitRatio,
                fitPortraitTo16By9 = config.fitPortraitTo16By9,
                posture = posture,
            )
        }
        val previewRes = remember(
            totalWidthPx,
            totalHeightPx,
            config.layoutMode,
            config.splitRatio,
            config.fitPortraitTo16By9,
            config.preferFlexWideAspect,
            config.forcesPortraitForFishing,
        ) {
            fitUniversalScreenSize(
                baseSize = "1280x720",
                windowWidth = totalWidthPx,
                windowHeight = totalHeightPx,
                mode = config.layoutMode,
                topRatio = config.splitRatio,
                fitPortraitTo16By9 = config.fitPortraitTo16By9,
                forceFlexWide = config.preferFlexWideAspect,
                forceVerticalSplit = config.forcesPortraitForFishing,
            )
        }

        if (presentation == ResolvedTouchPresentation.SPLIT_TOP_BOTTOM) {
            Column(modifier = Modifier.fillMaxSize()) {
                if (split.topCutoutSpacerPx > 0) {
                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(with(density) { split.topCutoutSpacerPx.toDp() })
                            .background(Color.Black),
                    )
                }
                PreviewGameBanner(
                    title = "TOP DISPLAY • WOW FOREVER",
                    subtitle = "Render Target: $previewRes • ${if (split.alignedToHardwareHinge) "Flex Hinge Snapped" else "Portrait Split"}",
                    lastEvent = lastEvent,
                    onClose = onClose,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(with(density) { split.topDisplayHeightPx.toDp() }),
                )
                TouchControlDividerBar(
                    config = config,
                    isEditMode = isEditMode,
                    directTouchMode = true,
                    displayZoom = 1.0f,
                    lastInputFeedback = null,
                    stickyShift = stickyShift,
                    stickyCtrl = stickyCtrl,
                    stickyAlt = stickyAlt,
                    alignedToHinge = split.alignedToHardwareHinge,
                    minHeight = with(density) { split.dividerHeightPx.toDp() },
                    onSelectClassClick = { showClassPicker = true },
                    onSelectBarPage = { onConfigChange(config.copy(activeBarPage = it)) },
                    onToggleFishingMode = {
                        isEditMode = false
                        val next = !config.fishingModeActive
                        onConfigChange(config.copy(fishingModeActive = next))
                        lastEvent = if (next) "Fishing Mode ON (F9 Cast/Reel)" else "Combat Spell Deck ON"
                    },
                    onToggleVerticalFishing = {
                        val nextVert = !config.verticalFishingMode
                        onConfigChange(config.copy(fishingModeActive = true, verticalFishingMode = nextVert))
                        lastEvent = if (nextVert) "Vertical Portrait Lock ON (1-Hand Fishing)" else "Auto-Rotate Fishing ON"
                    },
                    onToggleBags = {
                        controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_B, "All Bags")
                    },
                    onToggleWowActionBars = {
                        val nextHidden = !config.hideGameActionBars
                        controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_F12, if (nextHidden) "Hide WoW Bars" else "Show WoW Bars")
                        onConfigChange(config.copy(hideGameActionBars = nextHidden))
                    },
                    onCycleZoom = { lastEvent = "In-game display zoom cycles 1x -> 2.5x -> 3.5x" },
                    onToggleTouchMode = { lastEvent = "Top touch mode toggled (Direct Tap / Trackpad)" },
                    onToggleModifier = { mod ->
                        when (mod) {
                            SpellModifier.SHIFT -> {
                                stickyShift = !stickyShift
                                controller.setStickyModifier(mod, stickyShift)
                            }
                            SpellModifier.CTRL -> {
                                stickyCtrl = !stickyCtrl
                                controller.setStickyModifier(mod, stickyCtrl)
                            }
                            SpellModifier.ALT -> {
                                stickyAlt = !stickyAlt
                                controller.setStickyModifier(mod, stickyAlt)
                            }
                            SpellModifier.NONE -> Unit
                        }
                    },
                    onToggleEditMode = { isEditMode = !isEditMode },
                    onShowKeyboard = { lastEvent = "Keyboard toggle (opens Android IME in-game)" },
                    onOpenDeckSettings = { showSettings = true },
                    onToggleFullscreen = { lastEvent = "Deck collapse toggle" },
                    onOpenQuickMenu = onClose,
                )
                if (config.fishingModeActive) {
                    SplitBottomFishingDeck(
                        config = config,
                        controller = controller,
                        onExitFishingMode = {
                            onConfigChange(config.copy(fishingModeActive = false))
                            lastEvent = "Combat Spell Deck ON"
                        },
                        modifier = Modifier.fillMaxWidth().weight(1f),
                    )
                } else {
                    SplitBottomSpellDeck(
                        config = config,
                        controller = controller,
                        isEditMode = isEditMode,
                        onConfigChange = onConfigChange,
                        onEditSlotRequested = { editingSlot = it },
                        modifier = Modifier.fillMaxWidth().weight(1f),
                    )
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize()) {
                PreviewGameBanner(
                    title = "FULLSCREEN • LANDSCAPE MMO OVERLAY",
                    subtitle = "Render Target: $previewRes • Translucent Edge Controls (${(config.overlayOpacity * 100).toInt()}%)",
                    lastEvent = lastEvent,
                    onClose = onClose,
                    modifier = Modifier.fillMaxSize(),
                )
                if (presentation == ResolvedTouchPresentation.LANDSCAPE_OVERLAY) {
                    if (config.fishingModeActive) {
                        LandscapeOverlayFishingDeck(
                            config = config,
                            controller = controller,
                            isLayoutMode = isLayoutMode,
                            directTouchMode = true,
                            displayZoom = 1.0f,
                            lastInputFeedback = null,
                            onConfigChange = onConfigChange,
                            onToggleLayoutMode = {
                                isEditMode = false
                                isLayoutMode = !isLayoutMode
                                lastEvent = if (isLayoutMode) "Layout Mode ON — Drag panels or tap - / + to resize" else "Layout saved"
                            },
                            onCycleZoom = { lastEvent = "In-game display zoom cycles 1x -> 2.5x -> 3.5x" },
                            onToggleTouchMode = { lastEvent = "Touch mode toggled (Direct Tap / Trackpad)" },
                            onToggleVerticalFishing = {
                                isLayoutMode = false
                                onConfigChange(config.copy(fishingModeActive = true, verticalFishingMode = true))
                                lastEvent = "Vertical Portrait Lock ON (1-Hand Fishing)"
                            },
                            onExitFishingMode = {
                                isLayoutMode = false
                                onConfigChange(config.copy(fishingModeActive = false))
                                lastEvent = "Combat Spell Deck ON"
                            },
                            onShowKeyboard = { lastEvent = "Keyboard toggle (opens Android IME in-game)" },
                            onOpenDeckSettings = { showSettings = true },
                            onHideOverlay = { lastEvent = "Overlay hide toggle" },
                            onOpenQuickMenu = onClose,
                        )
                    } else {
                        LandscapeOverlaySpellDeck(
                            config = config,
                            controller = controller,
                            isEditMode = isEditMode,
                            isLayoutMode = isLayoutMode,
                            directTouchMode = true,
                            displayZoom = 1.0f,
                            lastInputFeedback = null,
                            stickyShift = stickyShift,
                            stickyCtrl = stickyCtrl,
                            stickyAlt = stickyAlt,
                            onConfigChange = onConfigChange,
                            onSelectClassClick = { showClassPicker = true },
                            onToggleFishingMode = {
                                isEditMode = false
                                isLayoutMode = false
                                onConfigChange(config.copy(fishingModeActive = true))
                                lastEvent = "Fishing Mode ON (F9 Cast/Reel)"
                            },
                            onCycleZoom = { lastEvent = "In-game display zoom cycles 1x -> 2.5x -> 3.5x" },
                            onToggleTouchMode = { lastEvent = "Touch mode toggled (Direct Tap / Trackpad)" },
                            onToggleModifier = { mod ->
                                when (mod) {
                                    SpellModifier.SHIFT -> {
                                        stickyShift = !stickyShift
                                        controller.setStickyModifier(mod, stickyShift)
                                    }
                                    SpellModifier.CTRL -> {
                                        stickyCtrl = !stickyCtrl
                                        controller.setStickyModifier(mod, stickyCtrl)
                                    }
                                    SpellModifier.ALT -> {
                                        stickyAlt = !stickyAlt
                                        controller.setStickyModifier(mod, stickyAlt)
                                    }
                                    SpellModifier.NONE -> Unit
                                }
                            },
                            onToggleEditMode = {
                                isLayoutMode = false
                                isEditMode = !isEditMode
                            },
                            onToggleLayoutMode = {
                                isEditMode = false
                                isLayoutMode = !isLayoutMode
                                lastEvent = if (isLayoutMode) "Layout Mode ON — Drag panels or tap - / + to resize" else "Layout saved"
                            },
                            onEditSlotRequested = { editingSlot = it },
                            onShowKeyboard = { lastEvent = "Keyboard toggle (opens Android IME in-game)" },
                            onOpenDeckSettings = { showSettings = true },
                            onHideOverlay = { lastEvent = "Overlay hide toggle" },
                            onOpenQuickMenu = onClose,
                        )
                    }
                }
            }
        }

        if (showClassPicker) {
            TouchClassPickerDialog(
                selectedClass = config.selectedClass,
                selectedSpec = config.resolvedSpec,
                onSelect = { preset, spec ->
                    showClassPicker = false
                    onConfigChange(config.withClassAndSpec(preset, spec))
                },
                onDismiss = { showClassPicker = false },
            )
        }

        editingSlot?.let { slot ->
            TouchSpellEditorDialog(
                slot = slot,
                spec = config.resolvedSpec,
                onSave = { updated ->
                    editingSlot = null
                    onConfigChange(config.withEditedSlot(updated))
                },
                onDismiss = { editingSlot = null },
            )
        }

        if (showSettings) {
            TouchDeckSettingsDialog(
                config = config,
                onConfigChange = onConfigChange,
                onEnterLayoutMode = if (presentation == ResolvedTouchPresentation.LANDSCAPE_OVERLAY) {
                    {
                        showSettings = false
                        isEditMode = false
                        isLayoutMode = true
                        lastEvent = "Layout Mode ON — Drag panels or tap - / + to resize"
                    }
                } else {
                    null
                },
                onToggleWowActionBars = {
                    val nextHidden = !config.hideGameActionBars
                    controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_F12, if (nextHidden) "Hide WoW Bars" else "Show WoW Bars")
                    onConfigChange(config.copy(hideGameActionBars = nextHidden))
                },
                onDismiss = { showSettings = false },
            )
        }
    }
}

@Composable
private fun PreviewGameBanner(
    title: String,
    subtitle: String,
    lastEvent: String,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(
                Brush.verticalGradient(listOf(Color(0xFF0E1B30), Color(0xFF172942), Color(0xFF0B1322))),
            )
            .padding(14.dp),
    ) {
        Button(
            onClick = onClose,
            colors = ButtonDefaults.buttonColors(containerColor = WowBronze, contentColor = Color.White),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.align(Alignment.TopEnd),
        ) {
            Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
            Text(" DONE", fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Text(
                text = title,
                color = WowGold,
                fontSize = 13.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.Serif,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center,
            )
            Text(
                text = subtitle,
                color = Color(0xFFCBD5E1),
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
            )
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color.Black.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, WowGold.copy(alpha = 0.5f)),
            ) {
                Text(
                    text = lastEvent,
                    color = Color(0xFFFDE68A),
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
            }
            Text(
                text = "Tap Edit pencil to match icons to your WoW Action Bar (1-=).",
                color = WowMuted,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
            )
        }
    }
}
