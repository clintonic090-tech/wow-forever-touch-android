package app.gamenative.ui.screen.wow.touch

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.OpenWith
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import app.gamenative.ui.theme.WowBronze
import app.gamenative.ui.theme.WowGold
import app.gamenative.ui.theme.WowMuted
import com.winlator.xserver.Pointer
import com.winlator.xserver.XKeycode
import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.roundToInt

private val DeckBackgroundTop = Color(0xFF0A101B)
private val DeckBackgroundBottom = Color(0xFF050810)
private val DeckCardSurface = Color(0xFF0F1726)
private val DeckCardSurfaceBottom = Color(0xFF090E18)
private val DeckBorderGold = Color(0xFFA68049)
private val DeckBorderSubtle = Color(0xFF25354C)
internal val ObsidianGlassBrush = Brush.verticalGradient(listOf(Color(0xE0101828), Color(0xEE070B13)))
internal val GoldBevelBorderBrush = Brush.linearGradient(
    listOf(Color(0xB8F5D487), Color(0x88A67C46), Color(0x553A2B18)),
)

/**
 * Slim control divider bar sitting between the top WoW display and the bottom spell deck
 * (and also bridging hardware fold hinges in Flex Mode).
 */
@Composable
fun TouchControlDividerBar(
    config: TouchDeckConfig,
    isEditMode: Boolean,
    directTouchMode: Boolean,
    displayZoom: Float,
    lastInputFeedback: String?,
    stickyShift: Boolean,
    stickyCtrl: Boolean,
    stickyAlt: Boolean,
    alignedToHinge: Boolean,
    minHeight: Dp,
    onSelectClassClick: () -> Unit,
    onSelectBarPage: (Int) -> Unit,
    onToggleFishingMode: () -> Unit,
    onToggleVerticalFishing: () -> Unit = {},
    onToggleBags: () -> Unit = {},
    onToggleWowActionBars: () -> Unit = {},
    onCycleZoom: () -> Unit,
    onToggleTouchMode: () -> Unit,
    onToggleModifier: (SpellModifier) -> Unit,
    onToggleEditMode: () -> Unit,
    onShowKeyboard: () -> Unit,
    onOpenDeckSettings: () -> Unit,
    onToggleFullscreen: () -> Unit,
    onOpenQuickMenu: () -> Unit,
) {
    val zoomLabel = when {
        displayZoom >= 3.0f -> "3.5x"
        displayZoom > 1.05f -> "2.5x"
        else -> "ZOOM"
    }
    val zoomActive = displayZoom > 1.05f

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF0A101C), Color(0xFF131D2F), Color(0xFF0A101C)),
                ),
            )
            .border(BorderStroke(1.dp, GoldBevelBorderBrush))
            .padding(horizontal = 7.dp, vertical = 4.dp),
    ) {
        val isCompactPortrait = maxWidth < 520.dp

        if (isCompactPortrait) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    ClassPresetPill(config.resolvedSpec, onSelectClassClick, compact = true)
                    DeckChip(
                        label = if (config.fishingModeActive) "FISH ON" else "FISH",
                        active = config.fishingModeActive,
                        activeColor = Color(0xFF38BDF8),
                        onClick = onToggleFishingMode,
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    BarIconButton(Icons.Default.Edit, "Edit Spells", isEditMode, onToggleEditMode)
                    BarIconButton(Icons.Default.Keyboard, "Keyboard", false, onShowKeyboard)
                    BarIconButton(Icons.Default.Tune, "Deck Settings", false, onOpenDeckSettings)
                    BarIconButton(Icons.Default.Fullscreen, "Hide Deck", false, onToggleFullscreen)
                    BarIconButton(Icons.Default.Menu, "Game Menu", false, onOpenQuickMenu)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    DeckChip(
                        label = zoomLabel,
                        active = zoomActive,
                        activeColor = Color(0xFFFBBF24),
                        onClick = onCycleZoom,
                    )
                    DeckChip(
                        label = if (directTouchMode) "TAP" else "PAD",
                        active = directTouchMode,
                        activeColor = Color(0xFF34D399),
                        onClick = onToggleTouchMode,
                    )
                    if (config.fishingModeActive) {
                        DeckChip(
                            label = if (config.verticalFishingMode) "VERT LOCK" else "VERT",
                            active = config.verticalFishingMode,
                            activeColor = Color(0xFF38BDF8),
                            onClick = onToggleVerticalFishing,
                        )
                    } else {
                        DeckChip(
                            label = "BAGS",
                            active = false,
                            activeColor = Color(0xFFF59E0B),
                            onClick = onToggleBags,
                        )
                        DeckChip(
                            label = if (config.hideGameActionBars) "BAR OFF" else "WOW BAR",
                            active = config.hideGameActionBars,
                            activeColor = Color(0xFFA78BFA),
                            onClick = onToggleWowActionBars,
                        )
                        TouchSpellPresets.pageLabels.forEachIndexed { idx, label ->
                            val compactLabel = when (idx) {
                                0 -> "B1"
                                1 -> "B2"
                                else -> "UTIL"
                            }
                            DeckChip(
                                label = compactLabel,
                                active = config.activeBarPage == idx,
                                activeColor = WowGold,
                                onClick = { onSelectBarPage(idx) },
                            )
                        }
                        DeckChip("SHF", stickyShift, Color(0xFF60A5FA)) { onToggleModifier(SpellModifier.SHIFT) }
                        DeckChip("CTL", stickyCtrl, Color(0xFFC084FC)) { onToggleModifier(SpellModifier.CTRL) }
                        DeckChip("ALT", stickyAlt, Color(0xFF34D399)) { onToggleModifier(SpellModifier.ALT) }
                    }
                    if (!lastInputFeedback.isNullOrBlank()) {
                        Text(
                            text = lastInputFeedback,
                            color = Color(0xFFFDE68A),
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            modifier = Modifier.padding(start = 4.dp),
                        )
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                ClassPresetPill(config.resolvedSpec, onSelectClassClick)

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    DeckChip(
                        label = if (config.fishingModeActive) "FISH ON" else "FISH",
                        active = config.fishingModeActive,
                        activeColor = Color(0xFF38BDF8),
                        onClick = onToggleFishingMode,
                    )

                    if (config.fishingModeActive) {
                        DeckChip(
                            label = if (config.verticalFishingMode) "VERT LOCK" else "VERT",
                            active = config.verticalFishingMode,
                            activeColor = Color(0xFF38BDF8),
                            onClick = onToggleVerticalFishing,
                        )
                    } else {
                        DeckChip(
                            label = "BAGS",
                            active = false,
                            activeColor = Color(0xFFF59E0B),
                            onClick = onToggleBags,
                        )
                        DeckChip(
                            label = if (config.hideGameActionBars) "BAR OFF" else "WOW BAR",
                            active = config.hideGameActionBars,
                            activeColor = Color(0xFFA78BFA),
                            onClick = onToggleWowActionBars,
                        )
                        TouchSpellPresets.pageLabels.forEachIndexed { idx, label ->
                            DeckChip(
                                label = label,
                                active = config.activeBarPage == idx,
                                activeColor = WowGold,
                                onClick = { onSelectBarPage(idx) },
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(3.dp))

                    DeckChip(
                        label = zoomLabel,
                        active = zoomActive,
                        activeColor = Color(0xFFFBBF24),
                        onClick = onCycleZoom,
                    )

                    DeckChip(
                        label = if (directTouchMode) "TAP" else "PAD",
                        active = directTouchMode,
                        activeColor = Color(0xFF34D399),
                        onClick = onToggleTouchMode,
                    )

                    if (!config.fishingModeActive) {
                        DeckChip("SHF", stickyShift, Color(0xFF60A5FA)) { onToggleModifier(SpellModifier.SHIFT) }
                        DeckChip("CTL", stickyCtrl, Color(0xFFC084FC)) { onToggleModifier(SpellModifier.CTRL) }
                        DeckChip("ALT", stickyAlt, Color(0xFF34D399)) { onToggleModifier(SpellModifier.ALT) }
                    }

                    if (!lastInputFeedback.isNullOrBlank()) {
                        Text(
                            text = lastInputFeedback,
                            color = Color(0xFFFDE68A),
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            modifier = Modifier.padding(start = 4.dp),
                        )
                    } else if (alignedToHinge) {
                        Text(
                            text = "FLEX",
                            color = WowGold.copy(alpha = 0.75f),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 4.dp),
                        )
                    }
                }

                BarIconButton(Icons.Default.Edit, "Edit Spells", isEditMode, onToggleEditMode)
                BarIconButton(Icons.Default.Keyboard, "Keyboard", false, onShowKeyboard)
                BarIconButton(Icons.Default.Tune, "Deck Settings", false, onOpenDeckSettings)
                BarIconButton(Icons.Default.Fullscreen, "Hide Deck", false, onToggleFullscreen)
                BarIconButton(Icons.Default.Menu, "Game Menu", false, onOpenQuickMenu)
            }
        }
    }
    }
}

/**
 * Full bottom-half multi-touch spell deck used in Portrait Split Mode on regular Android phones
 * and in Split / Flex Mode on foldables and tablets.
 */
@Composable
fun SplitBottomSpellDeck(
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    isEditMode: Boolean,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onEditSlotRequested: (SpellSlot) -> Unit,
    modifier: Modifier = Modifier,
) {
    val spells = remember(config.selectedClass, config.selectedSpec, config.activeBarPage, config.customOverrides) {
        config.resolvedSpellsForPage(config.activeBarPage)
    }
    var autoRunVisual by remember { mutableStateOf(false) }

    DisposableEffect(controller) {
        onDispose { controller.releaseAll() }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(listOf(DeckBackgroundTop, DeckBackgroundBottom)))
            .padding(horizontal = 8.dp, vertical = 6.dp),
    ) {
        val isWideInnerScreen = maxWidth >= 520.dp

        if (isWideInnerScreen) {
            // Foldable / Tablet wide bottom pane: Movement | 4x3 Spell Matrix | Camera & Mouse
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (!config.swapHands) {
                    MovementCluster(
                        strafeMode = config.strafeMode,
                        hapticEnabled = config.hapticFeedback,
                        autoRunActive = autoRunVisual,
                        controller = controller,
                        onToggleAutoRun = {
                            autoRunVisual = !autoRunVisual
                            controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                        },
                        onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                        modifier = Modifier.weight(0.24f).fillMaxHeight(),
                    )
                    SpellIconMatrix(
                        spells = spells,
                        columns = 4,
                        isEditMode = isEditMode,
                        config = config,
                        controller = controller,
                        onEditSlot = onEditSlotRequested,
                        modifier = Modifier.weight(0.57f).fillMaxHeight(),
                    )
                    CameraAndMouseCluster(
                        sensitivity = config.cameraSensitivity,
                        hapticEnabled = config.hapticFeedback,
                        controller = controller,
                        modifier = Modifier.weight(0.19f).fillMaxHeight(),
                    )
                } else {
                    CameraAndMouseCluster(
                        sensitivity = config.cameraSensitivity,
                        hapticEnabled = config.hapticFeedback,
                        controller = controller,
                        modifier = Modifier.weight(0.19f).fillMaxHeight(),
                    )
                    SpellIconMatrix(
                        spells = spells,
                        columns = 4,
                        isEditMode = isEditMode,
                        config = config,
                        controller = controller,
                        onEditSlot = onEditSlotRequested,
                        modifier = Modifier.weight(0.57f).fillMaxHeight(),
                    )
                    MovementCluster(
                        strafeMode = config.strafeMode,
                        hapticEnabled = config.hapticFeedback,
                        autoRunActive = autoRunVisual,
                        controller = controller,
                        onToggleAutoRun = {
                            autoRunVisual = !autoRunVisual
                            controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                        },
                        onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                        modifier = Modifier.weight(0.24f).fillMaxHeight(),
                    )
                }
            }
        } else {
            // Standard tall Android bar phone in Portrait Split Mode (e.g. Galaxy S23/S24/S25, OnePlus, RedMagic, Poco):
            // Top section: Large 4x3 Spell Icon Matrix; Bottom thumb zone: Movement Joystick + Camera Orbit & Mouse
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                SpellIconMatrix(
                    spells = spells,
                    columns = 4,
                    isEditMode = isEditMode,
                    config = config,
                    controller = controller,
                    onEditSlot = onEditSlotRequested,
                    modifier = Modifier.weight(0.56f).fillMaxWidth(),
                )
                Row(
                    modifier = Modifier.weight(0.44f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    if (!config.swapHands) {
                        MovementCluster(
                            strafeMode = config.strafeMode,
                            hapticEnabled = config.hapticFeedback,
                            autoRunActive = autoRunVisual,
                            controller = controller,
                            onToggleAutoRun = {
                                autoRunVisual = !autoRunVisual
                                controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                            },
                            onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                            modifier = Modifier.weight(0.56f).fillMaxHeight(),
                        )
                        CameraAndMouseCluster(
                            sensitivity = config.cameraSensitivity,
                            hapticEnabled = config.hapticFeedback,
                            controller = controller,
                            modifier = Modifier.weight(0.44f).fillMaxHeight(),
                        )
                    } else {
                        CameraAndMouseCluster(
                            sensitivity = config.cameraSensitivity,
                            hapticEnabled = config.hapticFeedback,
                            controller = controller,
                            modifier = Modifier.weight(0.44f).fillMaxHeight(),
                        )
                        MovementCluster(
                            strafeMode = config.strafeMode,
                            hapticEnabled = config.hapticFeedback,
                            autoRunActive = autoRunVisual,
                            controller = controller,
                            onToggleAutoRun = {
                                autoRunVisual = !autoRunVisual
                                controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                            },
                            onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                            modifier = Modifier.weight(0.56f).fillMaxHeight(),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Floating translucent MMO thumb overlay for standard Android phones held in Landscape.
 * Supports independent per-cluster resizing, live drag repositioning, 1-tap Bag Clear tucking,
 * and obsidian-and-gold glass styling so WoW's Bag Bar, open Bags, and center screen stay accessible.
 */
@Composable
fun BoxScope.LandscapeOverlaySpellDeck(
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    isEditMode: Boolean,
    isLayoutMode: Boolean = false,
    directTouchMode: Boolean,
    displayZoom: Float,
    lastInputFeedback: String?,
    stickyShift: Boolean,
    stickyCtrl: Boolean,
    stickyAlt: Boolean,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onSelectClassClick: () -> Unit,
    onToggleFishingMode: () -> Unit,
    onCycleZoom: () -> Unit,
    onToggleTouchMode: () -> Unit,
    onToggleModifier: (SpellModifier) -> Unit,
    onToggleEditMode: () -> Unit,
    onToggleLayoutMode: () -> Unit = {},
    onEditSlotRequested: (SpellSlot) -> Unit,
    onShowKeyboard: () -> Unit,
    onOpenDeckSettings: () -> Unit,
    onHideOverlay: () -> Unit,
    onOpenQuickMenu: () -> Unit,
) {
    val spells = remember(config.selectedClass, config.selectedSpec, config.activeBarPage, config.customOverrides) {
        config.resolvedSpellsForPage(config.activeBarPage)
    }
    var autoRunVisual by remember { mutableStateOf(false) }
    var rightDeckTucked by remember { mutableStateOf(false) }
    var bagsModeActive by remember { mutableStateOf(false) }

    LaunchedEffect(isLayoutMode) {
        if (isLayoutMode) {
            rightDeckTucked = false
        }
    }

    val latestConfig by rememberUpdatedState(config)
    val latestOnConfigChange by rememberUpdatedState(onConfigChange)
    val isMobileArc = config.combatStyle == OverlayCombatStyle.MOBILE_ARC
    val alpha = if (isLayoutMode) 0.96f else config.overlayOpacity.coerceIn(0.25f, 0.98f)
    val moveScale = config.overlayMoveScale.coerceIn(0.60f, 1.25f)
    val spellScale = config.overlaySpellScale.coerceIn(0.60f, 1.25f)
    val camScale = config.overlayCamScale.coerceIn(0.55f, 1.35f)
    val topBarScale = config.overlayTopBarScale.coerceIn(0.75f, 1.15f)
    val density = LocalDensity.current

    DisposableEffect(controller) {
        onDispose { controller.releaseAll() }
    }

    val toggleSmartBags: () -> Unit = {
        controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_B, "All Bags")
        if (!bagsModeActive) {
            bagsModeActive = true
            rightDeckTucked = true
        } else {
            bagsModeActive = false
            rightDeckTucked = false
        }
    }

    val toggleWowActionBars: () -> Unit = {
        val nextHidden = !config.hideGameActionBars
        controller.tapChord(
            SpellModifier.SHIFT,
            XKeycode.KEY_F12,
            if (nextHidden) "Hide WoW Bars" else "Show WoW Bars",
        )
        onConfigChange(config.copy(hideGameActionBars = nextHidden))
    }

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
    // 1. Sleek Detached Top-Center Glass Pill (Collapsible to mini HUD pill on slabphones!)
    if (isLayoutMode) {
        OverlayLayoutToolbar(
            config = config,
            showCameraToggle = true,
            showStyleToggle = true,
            onConfigChange = onConfigChange,
            onDone = onToggleLayoutMode,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .displayCutoutPadding()
                .padding(top = 6.dp, start = 10.dp, end = 10.dp),
        )
    } else {
        val topOffsetXPx = with(density) { config.overlayTopBarOffsetX.coerceIn(-220f, 220f).dp.roundToPx() }
        val topOffsetYPx = with(density) { config.overlayTopBarOffsetY.coerceIn(0f, 160f).dp.roundToPx() }
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color(0xDC0B111E),
            border = BorderStroke(1.dp, GoldBevelBorderBrush),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset { IntOffset(topOffsetXPx, topOffsetYPx) }
                .displayCutoutPadding()
                .padding(top = 5.dp, start = 8.dp, end = 8.dp)
                .alpha(alpha),
        ) {
            if (config.topBarCollapsed) {
                // Ultra-compact slabphone mini HUD pill (clear of FPS HUD, buffs, and minimap!)
                Row(
                    modifier = Modifier.padding(horizontal = (6f * topBarScale).dp, vertical = (3.5f * topBarScale).dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy((4.5f * topBarScale).dp),
                ) {
                    Surface(
                        onClick = { onConfigChange(config.copy(topBarCollapsed = false)) },
                        shape = RoundedCornerShape(9.dp),
                        color = config.selectedClass.classColor.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, config.selectedClass.classColor.copy(alpha = 0.7f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = (7f * topBarScale).dp, vertical = (4f * topBarScale).dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            SpellGlyphIcon(config.resolvedSpec.emblem, config.selectedClass.classColor, Modifier.size((14f * topBarScale).dp))
                            Text(
                                text = if (config.selectedClass == WowClassPreset.ACTION_BAR) {
                                    config.selectedClass.displayName.uppercase()
                                } else {
                                    "${config.selectedClass.displayName.uppercase()} • ${config.resolvedSpec.shortSpecTag}"
                                },
                                color = config.selectedClass.classColor,
                                fontSize = (9.5f * topBarScale).coerceIn(8f, 11f).sp,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1,
                            )
                            Icon(
                                imageVector = Icons.Default.ChevronRight,
                                contentDescription = "Expand Bar",
                                tint = WowGold,
                                modifier = Modifier.size((14f * topBarScale).dp),
                            )
                        }
                    }
                    DeckChip(
                        label = if (bagsModeActive) "BAGS ON" else "BAGS",
                        active = bagsModeActive,
                        activeColor = Color(0xFFF59E0B),
                        uiScale = topBarScale,
                        onClick = toggleSmartBags,
                    )
                    DeckChip("FISH", config.fishingModeActive, Color(0xFF38BDF8), uiScale = topBarScale, onClick = onToggleFishingMode)
                    BarIconButton(Icons.Default.Menu, "Menu", false, onOpenQuickMenu, uiScale = topBarScale)
                }
            } else {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = (6f * topBarScale).dp, vertical = (3.5f * topBarScale).dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy((4f * topBarScale).dp),
                ) {
                    BarIconButton(
                        icon = Icons.Default.ChevronLeft,
                        contentDescription = "Minimize Bar",
                        active = false,
                        onClick = { onConfigChange(config.copy(topBarCollapsed = true)) },
                        uiScale = topBarScale,
                    )
                    ClassPresetPill(config.resolvedSpec, onSelectClassClick, uiScale = topBarScale)
                    BarHairlineDivider()
                    DeckChip("FISH", config.fishingModeActive, Color(0xFF38BDF8), uiScale = topBarScale, onClick = onToggleFishingMode)
                    DeckChip(
                        label = if (bagsModeActive) "BAGS ON" else "BAGS",
                        active = bagsModeActive,
                        activeColor = Color(0xFFF59E0B),
                        uiScale = topBarScale,
                        onClick = toggleSmartBags,
                    )
                    DeckChip(
                        label = if (config.hideGameActionBars) "BAR OFF" else "WOW BAR",
                        active = config.hideGameActionBars,
                        activeColor = Color(0xFFA78BFA),
                        uiScale = topBarScale,
                        onClick = toggleWowActionBars,
                    )
                    BarHairlineDivider()
                    TouchSpellPresets.pageLabels.forEachIndexed { idx, _ ->
                        val shortPage = when (idx) {
                            0 -> "B1"
                            1 -> "B2"
                            else -> "UTIL"
                        }
                        DeckChip(shortPage, config.activeBarPage == idx, WowGold, uiScale = topBarScale) {
                            onConfigChange(config.copy(activeBarPage = idx))
                            if (rightDeckTucked) rightDeckTucked = false
                        }
                    }
                    BarHairlineDivider()
                    DeckChip(
                        label = when {
                            displayZoom >= 3.0f -> "3.5x"
                            displayZoom > 1.05f -> "2.5x"
                            else -> "ZOOM"
                        },
                        active = displayZoom > 1.05f,
                        activeColor = Color(0xFFFBBF24),
                        uiScale = topBarScale,
                        onClick = onCycleZoom,
                    )
                    DeckChip(if (directTouchMode) "TAP" else "PAD", directTouchMode, Color(0xFF34D399), uiScale = topBarScale, onClick = onToggleTouchMode)
                    DeckChip("SHF", stickyShift, Color(0xFF60A5FA), uiScale = topBarScale) { onToggleModifier(SpellModifier.SHIFT) }
                    DeckChip("CTL", stickyCtrl, Color(0xFFC084FC), uiScale = topBarScale) { onToggleModifier(SpellModifier.CTRL) }
                    if (!lastInputFeedback.isNullOrBlank()) {
                        Text(
                            text = lastInputFeedback,
                            color = Color(0xFFFDE68A),
                            fontSize = (9f * topBarScale).coerceIn(8f, 10.5f).sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                    }
                    BarHairlineDivider()
                    BarIconButton(Icons.Default.OpenWith, "Resize & Move Overlay", isLayoutMode, onToggleLayoutMode, uiScale = topBarScale)
                    BarIconButton(Icons.Default.Edit, "Edit Spells", isEditMode, onToggleEditMode, uiScale = topBarScale)
                    BarIconButton(Icons.Default.Keyboard, "Keyboard", false, onShowKeyboard, uiScale = topBarScale)
                    BarIconButton(Icons.Default.Tune, "Settings", false, onOpenDeckSettings, uiScale = topBarScale)
                    BarIconButton(Icons.Default.Fullscreen, "Hide Overlay", false, onHideOverlay, uiScale = topBarScale)
                    BarIconButton(Icons.Default.Menu, "Menu", false, onOpenQuickMenu, uiScale = topBarScale)
                }
            }
        }
    }

    // 2. Movement Thumb Zone (Open Floating Mobile Stick in ARC mode, or Classic Boxed Cluster in GRID mode)
    val moveAlignment = if (config.swapHands) Alignment.BottomEnd else Alignment.BottomStart
    val spellAlignment = if (config.swapHands) Alignment.BottomStart else Alignment.BottomEnd
    val moveWidthDp = ((if (isMobileArc) 174f else 176f) * moveScale).dp
    val moveHeightDp = ((if (isMobileArc) 168f else 212f) * moveScale).dp
    val moveOffsetXPx = with(density) { config.overlayMoveOffsetX.coerceIn(-360f, 360f).dp.roundToPx() }
    val moveOffsetYPx = with(density) { config.overlayMoveOffsetY.coerceIn(-220f, 40f).dp.roundToPx() }

    Box(
        modifier = Modifier
            .align(moveAlignment)
            .offset { IntOffset(moveOffsetXPx, moveOffsetYPx) }
            .displayCutoutPadding()
            .padding(10.dp)
            .width(moveWidthDp)
            .height(moveHeightDp)
            .alpha(alpha),
    ) {
        if (isMobileArc) {
            MobileFloatingMovementPad(
                strafeMode = config.strafeMode,
                hapticEnabled = config.hapticFeedback,
                autoRunActive = autoRunVisual,
                mirrorHorizontal = config.swapHands,
                controller = controller,
                onToggleAutoRun = {
                    autoRunVisual = !autoRunVisual
                    controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                },
                onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                uiScale = moveScale,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            MovementCluster(
                strafeMode = config.strafeMode,
                hapticEnabled = config.hapticFeedback,
                autoRunActive = autoRunVisual,
                controller = controller,
                onToggleAutoRun = {
                    autoRunVisual = !autoRunVisual
                    controller.tapKey(XKeycode.KEY_NUM_LOCK, "Auto-Run")
                },
                onToggleStrafe = { onConfigChange(config.copy(strafeMode = !config.strafeMode)) },
                uiScale = moveScale,
                modifier = Modifier.fillMaxSize(),
            )
        }
        if (isLayoutMode) {
            OverlayLayoutHandle(
                label = "MOVE",
                scale = moveScale,
                onScaleDelta = { delta ->
                    val next = (latestConfig.overlayMoveScale + delta).coerceIn(0.60f, 1.25f)
                    latestOnConfigChange(latestConfig.copy(overlayMoveScale = next))
                },
                onDragDeltaDp = { dxDp, dyDp ->
                    latestOnConfigChange(
                        latestConfig.copy(
                            overlayMoveOffsetX = (latestConfig.overlayMoveOffsetX + dxDp).coerceIn(-360f, 360f),
                            overlayMoveOffsetY = (latestConfig.overlayMoveOffsetY + dyDp).coerceIn(-220f, 40f),
                        ),
                    )
                },
            )
        }
    }

    // 3. Independent Spell Zone (Mobile Thumb-Arc or Classic 4x3 Grid — resizes & drags separately from CAM!)
    val spellBaseWidth = if (isMobileArc) MOBILE_ARC_BASE_WIDTH_DP else 256f
    val spellBaseHeight = if (isMobileArc) MOBILE_ARC_BASE_HEIGHT_DP else 212f
    val spellWidthDp = (spellBaseWidth * spellScale).dp
    val spellHeightDp = (spellBaseHeight * spellScale).dp
    val spellOffsetXPx = with(density) { config.overlaySpellOffsetX.coerceIn(-460f, 260f).dp.roundToPx() }
    val spellOffsetYPx = with(density) { config.overlaySpellOffsetY.coerceIn(-220f, 40f).dp.roundToPx() }
    val camBaseClearanceDp = if (config.showOverlayCameraPad) 76.dp else 10.dp

    if (!rightDeckTucked || isLayoutMode) {
        Box(
            modifier = Modifier
                .align(spellAlignment)
                .offset { IntOffset(spellOffsetXPx, spellOffsetYPx) }
                .displayCutoutPadding()
                .padding(
                    start = if (config.swapHands) camBaseClearanceDp else 10.dp,
                    end = if (config.swapHands) 10.dp else camBaseClearanceDp,
                    top = 10.dp,
                    bottom = 10.dp,
                )
                .width(spellWidthDp)
                .height(spellHeightDp)
                .alpha(alpha),
        ) {
            if (isMobileArc) {
                MobileThumbArcDeck(
                    spells = spells,
                    isEditMode = isEditMode,
                    config = config,
                    controller = controller,
                    onEditSlot = onEditSlotRequested,
                    uiScale = spellScale,
                    onTuckDeck = if (!isLayoutMode && !isEditMode) {
                        { rightDeckTucked = true }
                    } else {
                        null
                    },
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                SpellIconMatrix(
                    spells = spells,
                    columns = 4,
                    isEditMode = isEditMode,
                    config = config,
                    controller = controller,
                    onEditSlot = onEditSlotRequested,
                    uiScale = spellScale,
                    onTuckDeck = if (!isLayoutMode && !isEditMode) {
                        { rightDeckTucked = true }
                    } else {
                        null
                    },
                    modifier = Modifier.fillMaxSize(),
                )
            }
            if (isLayoutMode) {
                OverlayLayoutHandle(
                    label = if (isMobileArc) "MOBILE ARC" else "SPELLS",
                    scale = spellScale,
                    onScaleDelta = { delta ->
                        val next = (latestConfig.overlaySpellScale + delta).coerceIn(0.60f, 1.25f)
                        latestOnConfigChange(latestConfig.copy(overlaySpellScale = next))
                    },
                    onDragDeltaDp = { dxDp, dyDp ->
                        latestOnConfigChange(
                            latestConfig.copy(
                                overlaySpellOffsetX = (latestConfig.overlaySpellOffsetX + dxDp).coerceIn(-460f, 260f),
                                overlaySpellOffsetY = (latestConfig.overlaySpellOffsetY + dyDp).coerceIn(-220f, 40f),
                            ),
                        )
                    },
                )
            }
        }

        // 4. Independent Standalone Camera & Mouse Pad (resizes & drags completely separately from ARC / SPELLS!)
        if (config.showOverlayCameraPad) {
            val camWidthDp = (62f * camScale).dp
            val camHeightDp = ((if (isMobileArc) 182f else 212f) * camScale).dp
            val camOffsetXPx = with(density) { config.overlayCamOffsetX.coerceIn(-480f, 220f).dp.roundToPx() }
            val camOffsetYPx = with(density) { config.overlayCamOffsetY.coerceIn(-220f, 40f).dp.roundToPx() }
            Box(
                modifier = Modifier
                    .align(spellAlignment)
                    .offset { IntOffset(camOffsetXPx, camOffsetYPx) }
                    .displayCutoutPadding()
                    .padding(10.dp)
                    .width(camWidthDp)
                    .height(camHeightDp)
                    .alpha(alpha),
            ) {
                CameraAndMouseCluster(
                    sensitivity = config.cameraSensitivity,
                    hapticEnabled = config.hapticFeedback,
                    controller = controller,
                    uiScale = camScale,
                    modifier = Modifier.fillMaxSize(),
                )
                if (isLayoutMode) {
                    OverlayLayoutHandle(
                        label = "CAM",
                        scale = camScale,
                        onScaleDelta = { delta ->
                            val next = (latestConfig.overlayCamScale + delta).coerceIn(0.55f, 1.35f)
                            latestOnConfigChange(latestConfig.copy(overlayCamScale = next))
                        },
                        onDragDeltaDp = { dxDp, dyDp ->
                            latestOnConfigChange(
                                latestConfig.copy(
                                    overlayCamOffsetX = (latestConfig.overlayCamOffsetX + dxDp).coerceIn(-480f, 220f),
                                    overlayCamOffsetY = (latestConfig.overlayCamOffsetY + dyDp).coerceIn(-220f, 40f),
                                ),
                            )
                        },
                    )
                }
            }
        }
    } else {
        // Sleek Bottom-Center restore pill (keeps right-side Bag Bar & open Bag Panels 100% uncovered!)
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .displayCutoutPadding()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (bagsModeActive) {
                Surface(
                    onClick = toggleSmartBags,
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xE61A140A),
                    border = BorderStroke(1.dp, Color(0xFFF59E0B)),
                ) {
                    Text(
                        text = "CLOSE BAGS",
                        color = Color(0xFFFDE68A),
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                    )
                }
            }
            Surface(
                onClick = {
                    rightDeckTucked = false
                    bagsModeActive = false
                },
                shape = RoundedCornerShape(12.dp),
                color = Color(0xE60C1322),
                border = BorderStroke(1.dp, GoldBevelBorderBrush),
            ) {
                Text(
                    text = "SHOW SPELLS",
                    color = WowGold,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }
        }
    }
    }
}

@Composable
internal fun OverlayLayoutToolbar(
    config: TouchDeckConfig,
    showCameraToggle: Boolean,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onDone: () -> Unit,
    modifier: Modifier = Modifier,
    showStyleToggle: Boolean = false,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color(0xF00B111E),
        border = BorderStroke(1.5.dp, WowGold),
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Text(
                text = "LAYOUT",
                color = WowGold,
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 0.8.sp,
            )
            if (showStyleToggle) {
                BarHairlineDivider()
                val nextStyle = if (config.combatStyle == OverlayCombatStyle.MOBILE_ARC) {
                    OverlayCombatStyle.CLASSIC_GRID
                } else {
                    OverlayCombatStyle.MOBILE_ARC
                }
                DeckChip(
                    label = if (config.combatStyle == OverlayCombatStyle.MOBILE_ARC) "STYLE: ARC" else "STYLE: GRID",
                    active = true,
                    activeColor = Color(0xFF34D399),
                    onClick = { onConfigChange(config.copy(combatStyle = nextStyle)) },
                )
            }
            BarHairlineDivider()
            OverlayLayoutPreset.entries.forEach { preset ->
                val isClose = abs(config.overlaySpellScale - preset.spellScale) < 0.03f &&
                    abs(config.overlaySpellOffsetY - preset.spellOffsetY) < 4f
                DeckChip(preset.label, isClose, WowGold) {
                    onConfigChange(config.applyOverlayPreset(preset))
                }
            }
            BarHairlineDivider()
            DeckChip("BAR-", false, Color(0xFF94A3B8)) {
                onConfigChange(config.copy(overlayTopBarScale = (config.overlayTopBarScale - 0.06f).coerceIn(0.75f, 1.15f)))
            }
            Text(
                text = "${(config.overlayTopBarScale * 100).roundToInt()}%",
                color = Color(0xFFE2E8F0),
                fontSize = 9.5.sp,
                fontWeight = FontWeight.Bold,
            )
            DeckChip("BAR+", false, Color(0xFF94A3B8)) {
                onConfigChange(config.copy(overlayTopBarScale = (config.overlayTopBarScale + 0.06f).coerceIn(0.75f, 1.15f)))
            }
            if (showCameraToggle) {
                DeckChip(
                    label = if (config.showOverlayCameraPad) "CAM ON" else "CAM OFF",
                    active = config.showOverlayCameraPad,
                    activeColor = Color(0xFF38BDF8),
                    onClick = { onConfigChange(config.copy(showOverlayCameraPad = !config.showOverlayCameraPad)) },
                )
            }
            DeckChip("RESET", false, Color(0xFFF87171)) {
                onConfigChange(config.resetOverlayLayout())
            }
            Surface(
                onClick = onDone,
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF15803D),
                border = BorderStroke(1.dp, Color(0xFF4ADE80)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Icon(Icons.Default.Check, contentDescription = "Done", tint = Color.White, modifier = Modifier.size(13.dp))
                    Text("DONE", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
internal fun OverlayLayoutHandle(
    label: String,
    scale: Float,
    onScaleDelta: (Float) -> Unit,
    onDragDeltaDp: (Float, Float) -> Unit,
) {
    val density = LocalDensity.current
    val latestOnDrag by rememberUpdatedState(onDragDeltaDp)
    val latestOnScale by rememberUpdatedState(onScaleDelta)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x66060B14))
            .border(BorderStroke(2.dp, WowGold), RoundedCornerShape(14.dp))
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    val dxDp = dragAmount.x / density.density
                    val dyDp = dragAmount.y / density.density
                    latestOnDrag(dxDp, dyDp)
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        val isNarrow = maxWidth < 110.dp
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = Color(0xE80A111D),
            border = BorderStroke(1.dp, WowGold.copy(alpha = 0.85f)),
            modifier = Modifier.padding(3.dp),
        ) {
            if (isNarrow) {
                Column(
                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = label,
                        color = WowGold,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                    )
                    Surface(
                        onClick = { latestOnScale(0.06f) },
                        shape = CircleShape,
                        color = Color(0xFF1E293B),
                        border = BorderStroke(1.dp, WowGold.copy(alpha = 0.7f)),
                    ) {
                        Text(
                            text = "+",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 1.dp),
                        )
                    }
                    Text(
                        text = "${(scale * 100).roundToInt()}%",
                        color = Color.White,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Surface(
                        onClick = { latestOnScale(-0.06f) },
                        shape = CircleShape,
                        color = Color(0xFF1E293B),
                        border = BorderStroke(1.dp, WowGold.copy(alpha = 0.7f)),
                    ) {
                        Text(
                            text = "−",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 1.dp),
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(Icons.Default.OpenWith, contentDescription = null, tint = WowGold, modifier = Modifier.size(12.dp))
                        Text(
                            text = "$label • DRAG",
                            color = WowGold,
                            fontSize = 8.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Surface(
                            onClick = { latestOnScale(-0.06f) },
                            shape = CircleShape,
                            color = Color(0xFF1E293B),
                            border = BorderStroke(1.dp, WowGold.copy(alpha = 0.7f)),
                        ) {
                            Text(
                                text = "−",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 1.dp),
                            )
                        }
                        Text(
                            text = "${(scale * 100).roundToInt()}%",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Surface(
                            onClick = { latestOnScale(0.06f) },
                            shape = CircleShape,
                            color = Color(0xFF1E293B),
                            border = BorderStroke(1.dp, WowGold.copy(alpha = 0.7f)),
                        ) {
                            Text(
                                text = "+",
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 1.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun BarHairlineDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(16.dp)
            .background(DeckBorderGold.copy(alpha = 0.35f)),
    )
}

@Composable
private fun ClassPresetPill(
    spec: WowSpecPreset,
    onClick: () -> Unit,
    uiScale: Float = 1f,
    compact: Boolean = false,
) {
    val wowClass = spec.wowClass
    val label = when {
        wowClass == WowClassPreset.ACTION_BAR -> wowClass.displayName.uppercase()
        compact -> wowClass.displayName.uppercase()
        else -> "${wowClass.displayName.uppercase()} • ${spec.shortSpecTag}"
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(9.dp),
        color = wowClass.classColor.copy(alpha = 0.16f),
        border = BorderStroke(1.dp, wowClass.classColor.copy(alpha = 0.7f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = (7.5f * uiScale).dp, vertical = (4f * uiScale).dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy((4f * uiScale).dp),
        ) {
            SpellGlyphIcon(spec.emblem, wowClass.classColor, Modifier.size((15f * uiScale).coerceIn(12f, 18f).dp))
            Text(
                text = label,
                color = wowClass.classColor,
                fontSize = (9.5f * uiScale).coerceIn(8f, 11.2f).sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1,
            )
        }
    }
}

@Composable
internal fun DeckChip(
    label: String,
    active: Boolean,
    activeColor: Color,
    uiScale: Float = 1f,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (active) activeColor.copy(alpha = 0.24f) else Color(0xFF131C2B),
        border = BorderStroke(1.dp, if (active) activeColor else DeckBorderSubtle.copy(alpha = 0.85f)),
    ) {
        Text(
            text = label,
            color = if (active) Color.White else Color(0xFF9FB0C7),
            fontSize = (9.6f * uiScale).coerceIn(8f, 11.2f).sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = (7.5f * uiScale).dp, vertical = (5.5f * uiScale).dp),
            maxLines = 1,
        )
    }
}

@Composable
internal fun BarIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    active: Boolean,
    onClick: () -> Unit,
    uiScale: Float = 1f,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (active) WowBronze else Color(0xFF141E30),
        border = BorderStroke(1.dp, if (active) WowGold else DeckBorderSubtle.copy(alpha = 0.9f)),
    ) {
        Box(
            modifier = Modifier.size((27f * uiScale).coerceIn(22f, 32f).dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (active) Color.White else WowGold,
                modifier = Modifier.size((15.5f * uiScale).coerceIn(13f, 19f).dp),
            )
        }
    }
}

@Composable
private fun SpellIconMatrix(
    spells: List<SpellSlot>,
    columns: Int,
    isEditMode: Boolean,
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    onEditSlot: (SpellSlot) -> Unit,
    modifier: Modifier = Modifier,
    uiScale: Float = 1f,
    onTuckDeck: (() -> Unit)? = null,
) {
    val rows = remember(spells, columns) { spells.chunked(columns) }
    val gapDp = (4.5f * uiScale).coerceIn(3f, 6f).dp

    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(14.dp))
                .background(ObsidianGlassBrush)
                .border(
                    BorderStroke(
                        width = if (isEditMode) 1.5.dp else 1.dp,
                        brush = if (isEditMode) Brush.linearGradient(listOf(WowGold, WowGold)) else GoldBevelBorderBrush,
                    ),
                    RoundedCornerShape(14.dp),
                )
                .padding(gapDp),
            verticalArrangement = Arrangement.spacedBy(gapDp),
        ) {
            if (isEditMode) {
                Text(
                    text = "EDIT MODE — TAP ANY ICON TO MATCH YOUR WOW BAR (1-=)",
                    color = WowGold,
                    fontSize = (8.2f * uiScale).coerceIn(7f, 9.5f).sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            rows.forEach { rowSlots ->
                Row(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(gapDp),
                ) {
                    rowSlots.forEach { slot ->
                        SpellTouchTile(
                            slot = slot,
                            isEditMode = isEditMode,
                            showKeybind = config.showKeybindBadges,
                            showLabel = config.showSpellNames,
                            hapticEnabled = config.hapticFeedback,
                            controller = controller,
                            onEdit = { onEditSlot(slot) },
                            uiScale = uiScale,
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                        )
                    }
                }
            }
        }

        // Subtle 1-tap tuck handle in top-right corner so players can clear the right side for Bags/Vendors anytime
        if (onTuckDeck != null) {
            Surface(
                onClick = onTuckDeck,
                shape = CircleShape,
                color = Color(0xDC0A101B),
                border = BorderStroke(1.dp, WowGold.copy(alpha = 0.65f)),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 4.dp, y = (-6).dp)
                    .size(20.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Tuck Spell Deck",
                        tint = WowGold,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun SpellTouchTile(
    slot: SpellSlot,
    isEditMode: Boolean,
    showKeybind: Boolean,
    showLabel: Boolean,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    onEdit: () -> Unit,
    modifier: Modifier = Modifier,
    uiScale: Float = 1f,
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    var castPulseCount by remember { mutableIntStateOf(0) }
    val cooldownSweep = remember { Animatable(0f) }

    LaunchedEffect(castPulseCount) {
        if (castPulseCount == 0) return@LaunchedEffect
        val durationMs = ((slot.cooldownSeconds.coerceIn(0f, 15f)) * 1000f).toInt()
        if (durationMs > 0) {
            cooldownSweep.snapTo(1f)
            cooldownSweep.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = durationMs, easing = LinearEasing),
            )
        }
    }

    val shape = RoundedCornerShape((10f * uiScale).coerceIn(7f, 12f).dp)
    val borderBrush = if (isPressed) {
        Brush.linearGradient(listOf(Color(0xFFFFF7D6), WowGold, Color(0xFFFFF7D6)))
    } else if (isEditMode) {
        Brush.linearGradient(listOf(WowGold, WowBronze))
    } else {
        Brush.linearGradient(
            listOf(
                slot.school.accentColor.copy(alpha = 0.75f),
                DeckBorderGold.copy(alpha = 0.68f),
                Color(0xFF231B12),
            ),
        )
    }

    val touchModifier = if (isEditMode) {
        Modifier.clickable(onClick = onEdit)
    } else {
        Modifier.pointerInput(slot) {
            awaitEachGesture {
                awaitFirstDown(requireUnconsumed = false)
                isPressed = true
                if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                controller.pressSpellSlot(slot)
                castPulseCount++
                try {
                    waitForUpOrCancellation()
                } finally {
                    isPressed = false
                    controller.releaseSpellSlot(slot.id)
                }
            }
        }
    }

    Box(
        modifier = modifier
            .graphicsLayer {
                val pressScale = if (isPressed) 0.93f else 1f
                scaleX = pressScale
                scaleY = pressScale
            }
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    if (isPressed) {
                        listOf(slot.school.accentColor.copy(alpha = 0.62f), slot.school.topColor)
                    } else {
                        listOf(slot.school.topColor, slot.school.bottomColor)
                    },
                ),
            )
            .border(BorderStroke(if (isPressed) 1.8.dp else 1.15.dp, borderBrush), shape)
            .then(touchModifier),
    ) {
        // Subtle glossy jewel top sheen
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.45f)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.White.copy(alpha = 0.14f), Color.Transparent),
                    ),
                ),
        )

        SpellGlyphIcon(
            glyph = slot.glyph,
            accent = slot.school.accentColor,
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = (4.5f * uiScale).coerceIn(2.5f, 6f).dp,
                    bottom = if (showLabel) (13.5f * uiScale).coerceIn(9f, 16f).dp else (4.5f * uiScale).coerceIn(2.5f, 6f).dp,
                    start = (6f * uiScale).coerceIn(3f, 8f).dp,
                    end = (6f * uiScale).coerceIn(3f, 8f).dp,
                ),
        )

        if (cooldownSweep.value > 0.01f && !isEditMode) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawArc(
                    color = Color.Black.copy(alpha = 0.44f),
                    startAngle = -90f,
                    sweepAngle = 360f * cooldownSweep.value,
                    useCenter = true,
                )
            }
        }

        if (showKeybind) {
            val badgeSp = (8f * uiScale).coerceIn(6.5f, 9.5f)
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(2.dp)
                    .background(Color.Black.copy(alpha = 0.72f), RoundedCornerShape(4.dp))
                    .padding(horizontal = (3.5f * uiScale).coerceIn(2.5f, 4.5f).dp, vertical = 1.dp),
            ) {
                Text(
                    text = slot.keybindBadge,
                    color = Color(0xFFFDE68A),
                    fontSize = badgeSp.sp,
                    lineHeight = (badgeSp + 1f).sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                )
            }
        }

        if (isEditMode) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(3.dp)
                    .background(WowBronze.copy(alpha = 0.9f), CircleShape)
                    .padding(3.dp),
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(9.dp))
            }
        }

        if (showLabel) {
            val labelSp = (8.6f * uiScale).coerceIn(6.8f, 10f)
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.82f)),
                        ),
                    )
                    .padding(horizontal = 2.dp, vertical = 1.5.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = slot.label,
                    color = Color(0xFFF8FAFC),
                    fontSize = labelSp.sp,
                    lineHeight = (labelSp + 1.5f).sp,
                    letterSpacing = (-0.2).sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                )
            }
        }
    }
}

/**
 * Ergonomic slabphone MOBA / ARPG radial thumb-arc combat deck:
 * - Slot 1: Giant circular primary attack medallion right at the thumb resting spot
 * - Slots 2-5: Inner core-rotation arc
 * - Slots 6-=: Outer cooldown/utility arc
 * Zero heavy rectangular background wall so the game world & bag bar stay open.
 */
@Composable
private fun MobileThumbArcDeck(
    spells: List<SpellSlot>,
    isEditMode: Boolean,
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    onEditSlot: (SpellSlot) -> Unit,
    uiScale: Float,
    onTuckDeck: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val placements = remember(spells.size, uiScale, config.swapHands) {
        computeMobileArcSlotPlacements(
            slotCount = spells.size,
            uiScale = uiScale,
            mirrorHorizontal = config.swapHands,
        )
    }

    Box(modifier = modifier) {
        // Subtle translucent radial guide arcs for an authentic mobile ARPG HUD feel
        Canvas(modifier = Modifier.fillMaxSize()) {
            val scale = uiScale.coerceIn(0.60f, 1.25f)
            val heroBaseX = if (config.swapHands) MOBILE_ARC_BASE_WIDTH_DP - 178f else 178f
            val center = Offset(heroBaseX * scale * density, 166f * scale * density)
            val guideColor = if (isEditMode) WowGold.copy(alpha = 0.35f) else WowGold.copy(alpha = 0.13f)
            val startAngle = if (config.swapHands) -108f else 160f
            val sweepAngle = 128f
            listOf(80f, 136f).forEach { rDp ->
                val rPx = rDp * scale * density
                drawArc(
                    color = guideColor,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    topLeft = Offset(center.x - rPx, center.y - rPx),
                    size = androidx.compose.ui.geometry.Size(rPx * 2f, rPx * 2f),
                    style = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round),
                )
            }
        }

        placements.forEach { placement ->
            val slot = spells.getOrNull(placement.slotIndex) ?: return@forEach
            val leftDp = (placement.centerXDp - placement.diameterDp / 2f).dp
            val topDp = (placement.centerYDp - placement.diameterDp / 2f).dp
            CircularSpellMedallion(
                slot = slot,
                tier = placement.tier,
                isEditMode = isEditMode,
                showKeybind = config.showKeybindBadges,
                showLabel = config.showSpellNames,
                hapticEnabled = config.hapticFeedback,
                controller = controller,
                onEdit = { onEditSlot(slot) },
                uiScale = uiScale,
                modifier = Modifier
                    .offset(x = leftDp, y = topDp)
                    .size(placement.diameterDp.dp),
            )
        }

        if (isEditMode) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xEB0A101C),
                border = BorderStroke(1.2.dp, WowGold),
                modifier = Modifier
                    .align(if (config.swapHands) Alignment.TopEnd else Alignment.TopStart)
                    .padding(top = 2.dp, start = 4.dp, end = 4.dp),
            ) {
                Text(
                    text = "EDIT • TAP ANY SPELL",
                    color = WowGold,
                    fontSize = 8.5.sp,
                    lineHeight = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                )
            }
        }

        // Subtle 1-tap tuck handle to clear the right arc for Bags/Vendors anytime
        if (onTuckDeck != null) {
            Surface(
                onClick = onTuckDeck,
                shape = CircleShape,
                color = Color(0xDC0A101B),
                border = BorderStroke(1.dp, WowGold.copy(alpha = 0.65f)),
                modifier = Modifier
                    .align(if (config.swapHands) Alignment.TopStart else Alignment.TopEnd)
                    .padding(2.dp)
                    .size(20.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Tuck Spell Arc",
                        tint = WowGold,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun CircularSpellMedallion(
    slot: SpellSlot,
    tier: Int,
    isEditMode: Boolean,
    showKeybind: Boolean,
    showLabel: Boolean,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    onEdit: () -> Unit,
    uiScale: Float,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    var castPulseCount by remember { mutableIntStateOf(0) }
    val cooldownSweep = remember { Animatable(0f) }

    LaunchedEffect(castPulseCount) {
        if (castPulseCount == 0) return@LaunchedEffect
        val durationMs = ((slot.cooldownSeconds.coerceIn(0f, 15f)) * 1000f).toInt()
        if (durationMs > 0) {
            cooldownSweep.snapTo(1f)
            cooldownSweep.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = durationMs, easing = LinearEasing),
            )
        }
    }

    val isHero = tier == 0
    val borderWidth = when {
        isPressed -> 2.4.dp
        isHero -> 2.2.dp
        tier == 1 -> 1.6.dp
        else -> 1.25.dp
    }
    val borderBrush = when {
        isPressed -> Brush.linearGradient(listOf(Color(0xFFFFF8DC), WowGold, Color(0xFFFFF8DC)))
        isEditMode -> Brush.linearGradient(listOf(WowGold, WowBronze))
        isHero -> Brush.linearGradient(listOf(Color(0xFFFFEEB0), WowGold, Color(0xFF9A6F32)))
        else -> Brush.linearGradient(
            listOf(
                slot.school.accentColor.copy(alpha = 0.85f),
                DeckBorderGold.copy(alpha = 0.72f),
                Color(0xFF1F1810),
            ),
        )
    }

    val touchModifier = if (isEditMode) {
        Modifier.clickable(onClick = onEdit)
    } else {
        Modifier.pointerInput(slot) {
            awaitEachGesture {
                awaitFirstDown(requireUnconsumed = false)
                isPressed = true
                if (hapticEnabled) {
                    haptic.performHapticFeedback(
                        if (isHero) HapticFeedbackType.LongPress else HapticFeedbackType.TextHandleMove,
                    )
                }
                controller.pressSpellSlot(slot)
                castPulseCount++
                try {
                    waitForUpOrCancellation()
                } finally {
                    isPressed = false
                    controller.releaseSpellSlot(slot.id)
                }
            }
        }
    }

    val shouldShowLabel = showLabel && when (tier) {
        0 -> true
        1 -> uiScale >= 0.70f
        else -> uiScale >= 0.80f
    }

    // Outer unclipped medallion wrapper so the keybind rim pill straddles the bezel without covering icon art!
    Box(
        modifier = modifier
            .graphicsLayer {
                val pressScale = if (isPressed) 0.90f else 1f
                scaleX = pressScale
                scaleY = pressScale
            }
            .then(touchModifier),
        contentAlignment = Alignment.Center,
    ) {
        // Inner circular jewel frame containing 100% unobstructed custom vector spell artwork
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        if (isPressed) {
                            listOf(slot.school.accentColor.copy(alpha = 0.78f), slot.school.topColor)
                        } else if (isHero) {
                            listOf(slot.school.topColor.copy(alpha = 0.98f), Color(0xFF0A0F1A))
                        } else {
                            listOf(slot.school.topColor.copy(alpha = 0.95f), slot.school.bottomColor.copy(alpha = 0.96f))
                        },
                    ),
                )
                .border(BorderStroke(borderWidth, borderBrush), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            // Glossy upper dome jewel sheen
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .fillMaxHeight(0.42f)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.White.copy(alpha = if (isHero) 0.22f else 0.14f), Color.Transparent),
                        ),
                    ),
            )

            val sidePad = when (tier) {
                0 -> (9.5f * uiScale).coerceIn(6f, 13f).dp
                1 -> (6.2f * uiScale).coerceIn(4f, 8.5f).dp
                else -> (5.2f * uiScale).coerceIn(3.5f, 7.5f).dp
            }
            val topPad = when (tier) {
                0 -> (7.5f * uiScale).coerceIn(5f, 11f).dp
                1 -> (5f * uiScale).coerceIn(3.5f, 7f).dp
                else -> (4.2f * uiScale).coerceIn(3f, 6f).dp
            }
            val bottomPad = if (shouldShowLabel) {
                when (tier) {
                    0 -> (16.5f * uiScale).coerceIn(12f, 21f).dp
                    1 -> (12f * uiScale).coerceIn(8.5f, 15f).dp
                    else -> (10.5f * uiScale).coerceIn(7.5f, 13.5f).dp
                }
            } else {
                topPad
            }
            SpellGlyphIcon(
                glyph = slot.glyph,
                accent = slot.school.accentColor,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        start = sidePad,
                        end = sidePad,
                        top = topPad,
                        bottom = bottomPad,
                    ),
            )

            if (cooldownSweep.value > 0.01f && !isEditMode) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawArc(
                        color = Color.Black.copy(alpha = 0.50f),
                        startAngle = -90f,
                        sweepAngle = 360f * cooldownSweep.value,
                        useCenter = true,
                    )
                }
            }

            if (shouldShowLabel) {
                val labelSp = (when (tier) {
                    0 -> 9.0f
                    1 -> 6.8f
                    else -> 6.2f
                } * uiScale).coerceIn(5.6f, 10.2f)
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.84f)),
                            ),
                        )
                        .padding(
                            start = if (isHero) 5.dp else 2.dp,
                            end = if (isHero) 5.dp else 2.dp,
                            top = 1.dp,
                            bottom = if (isHero) 4.dp else 2.5.dp,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = slot.label,
                        color = Color(0xFFF8FAFC),
                        fontSize = labelSp.sp,
                        lineHeight = (labelSp + 1.2f).sp,
                        letterSpacing = (-0.25).sp,
                        fontWeight = if (isHero) FontWeight.ExtraBold else FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                    )
                }
            }
        }

        // Sleek gold-rimmed keybind badge perched cleanly on the 10:30 o'clock rim (ZERO icon overlap!)
        if (showKeybind) {
            val badgeSp = (when (tier) {
                0 -> 8.2f
                1 -> 6.8f
                else -> 6.2f
            } * uiScale).coerceIn(5.6f, 9.5f)
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = if (isHero) 2.dp else (-1).dp, y = if (isHero) 1.dp else (-1).dp)
                    .background(Color(0xEE080D17), RoundedCornerShape(6.dp))
                    .border(
                        width = 0.9.dp,
                        color = if (isHero) WowGold else DeckBorderGold.copy(alpha = 0.8f),
                        shape = RoundedCornerShape(6.dp),
                    )
                    .padding(horizontal = if (isHero) 4.5.dp else 3.2.dp, vertical = 1.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = slot.keybindBadge,
                    color = Color(0xFFFDE68A),
                    fontSize = badgeSp.sp,
                    lineHeight = (badgeSp + 1f).sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false)),
                )
            }
        }

        if (isEditMode) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 1.dp, y = (-1).dp)
                    .background(WowBronze, CircleShape)
                    .border(1.dp, WowGold, CircleShape)
                    .padding(3.dp),
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(8.5.dp))
            }
        }
    }
}

/**
 * Open, box-free floating mobile thumbstick & satellite controls for slabphones.
 * Leaves guild chat, party frames, and left-side HUD dramatically more visible than a solid box.
 */
@Composable
private fun MobileFloatingMovementPad(
    strafeMode: Boolean,
    hapticEnabled: Boolean,
    autoRunActive: Boolean,
    mirrorHorizontal: Boolean,
    controller: TouchX11Controller,
    onToggleAutoRun: () -> Unit,
    onToggleStrafe: () -> Unit,
    uiScale: Float,
    modifier: Modifier = Modifier,
) {
    val pillHeight = (25f * uiScale).coerceIn(20f, 32f).dp
    val stickDiameter = (118f * uiScale).coerceIn(78f, 150f).dp
    val jumpDiameter = (46f * uiScale).coerceIn(34f, 60f).dp

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = if (mirrorHorizontal) Alignment.End else Alignment.Start,
    ) {
        // Floating top satellite pills (TAB Target | AUTO Run | Q/E Strafe)
        Row(
            horizontalArrangement = Arrangement.spacedBy((4.5f * uiScale).coerceIn(3f, 6f).dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            InstantKeyButton(
                label = "TAB",
                subLabel = "",
                key = XKeycode.KEY_TAB,
                accent = Color(0xFFF59E0B),
                hapticEnabled = hapticEnabled,
                controller = controller,
                buttonHeight = pillHeight,
                uiScale = uiScale,
                modifier = Modifier.width((48f * uiScale).coerceIn(36f, 62f).dp),
            )
            Surface(
                onClick = onToggleAutoRun,
                shape = RoundedCornerShape(10.dp),
                color = if (autoRunActive) Color(0xD81B3A63) else Color(0xB80C1320),
                border = BorderStroke(1.dp, if (autoRunActive) Color(0xFF60A5FA) else DeckBorderGold.copy(alpha = 0.45f)),
                modifier = Modifier.height(pillHeight),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = (8f * uiScale).dp),
                ) {
                    Text(
                        text = if (autoRunActive) "RUN" else "AUTO",
                        color = if (autoRunActive) Color(0xFF93C5FD) else Color(0xFFCBD5E1),
                        fontSize = (8.6f * uiScale).coerceIn(7.2f, 10.2f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                    )
                }
            }
            Surface(
                onClick = onToggleStrafe,
                shape = RoundedCornerShape(10.dp),
                color = Color(0xB80C1320),
                border = BorderStroke(1.dp, DeckBorderGold.copy(alpha = 0.55f)),
                modifier = Modifier.height(pillHeight),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = (7.5f * uiScale).dp),
                ) {
                    Text(
                        text = if (strafeMode) "Q/E" else "A/D",
                        color = WowGold,
                        fontSize = (8.4f * uiScale).coerceIn(7f, 10f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                    )
                }
            }
        }

        // Open circular floating joystick + circular JUMP & ENT satellites
        Row(
            modifier = Modifier.fillMaxWidth().weight(1f),
            horizontalArrangement = Arrangement.spacedBy((6f * uiScale).coerceIn(4f, 8f).dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            val stickNode: @Composable () -> Unit = {
                Box(
                    modifier = Modifier
                        .size(stickDiameter)
                        .clip(CircleShape)
                        .background(Color(0x66060A13))
                        .border(BorderStroke(1.dp, DeckBorderGold.copy(alpha = 0.35f)), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    VirtualMoveJoystick(
                        strafeMode = strafeMode,
                        controller = controller,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
            val jumpAndEntColumn: @Composable () -> Unit = {
                Column(
                    verticalArrangement = Arrangement.spacedBy((6f * uiScale).coerceIn(4f, 8f).dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    InstantKeyButton(
                        label = "ENT",
                        subLabel = "",
                        key = XKeycode.KEY_ENTER,
                        accent = WowGold,
                        hapticEnabled = hapticEnabled,
                        controller = controller,
                        buttonHeight = pillHeight,
                        uiScale = uiScale,
                        modifier = Modifier.width(jumpDiameter),
                    )
                    // Circular emerald JUMP button right beside the thumbstick
                    CircularInstantKeyButton(
                        label = "JUMP",
                        key = XKeycode.KEY_SPACE,
                        accent = Color(0xFF34D399),
                        hapticEnabled = hapticEnabled,
                        controller = controller,
                        uiScale = uiScale,
                        modifier = Modifier.size(jumpDiameter),
                    )
                }
            }

            if (mirrorHorizontal) {
                jumpAndEntColumn()
                stickNode()
            } else {
                stickNode()
                jumpAndEntColumn()
            }
        }
    }
}

@Composable
private fun CircularInstantKeyButton(
    label: String,
    key: XKeycode,
    accent: Color,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    uiScale: Float,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    var pressed by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .graphicsLayer {
                val s = if (pressed) 0.90f else 1f
                scaleX = s
                scaleY = s
            }
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    if (pressed) {
                        listOf(accent.copy(alpha = 0.55f), Color(0xFF0A1F18))
                    } else {
                        listOf(Color(0xD80E201D), Color(0xE8070D14))
                    },
                ),
            )
            .border(BorderStroke(if (pressed) 2.dp else 1.4.dp, if (pressed) Color.White else accent.copy(alpha = 0.78f)), CircleShape)
            .pointerInput(key) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    pressed = true
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.pressKeyRef(key)
                    try {
                        waitForUpOrCancellation()
                    } finally {
                        pressed = false
                        controller.releaseKeyRef(key)
                    }
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = (9f * uiScale).coerceIn(7.5f, 10.8f).sp,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 1,
        )
    }
}

@Composable
private fun MovementCluster(
    strafeMode: Boolean,
    hapticEnabled: Boolean,
    autoRunActive: Boolean,
    controller: TouchX11Controller,
    onToggleAutoRun: () -> Unit,
    onToggleStrafe: () -> Unit,
    modifier: Modifier = Modifier,
    uiScale: Float = 1f,
) {
    val rowHeight = (29f * uiScale).coerceIn(21f, 35f).dp
    val showSubLabel = uiScale >= 0.82f

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(ObsidianGlassBrush)
            .border(BorderStroke(1.dp, GoldBevelBorderBrush), RoundedCornerShape(14.dp))
            .padding((5f * uiScale).coerceIn(3.5f, 6.5f).dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            InstantKeyButton(
                label = "TAB",
                subLabel = if (showSubLabel) "Target" else "",
                key = XKeycode.KEY_TAB,
                accent = Color(0xFFF59E0B),
                hapticEnabled = hapticEnabled,
                controller = controller,
                buttonHeight = rowHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1f),
            )
            Surface(
                onClick = onToggleAutoRun,
                shape = RoundedCornerShape(8.dp),
                color = if (autoRunActive) Color(0xFF1B3A63) else Color(0xFF131D2D),
                border = BorderStroke(1.dp, if (autoRunActive) Color(0xFF60A5FA) else DeckBorderSubtle),
                modifier = Modifier.weight(1f).height(rowHeight),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (autoRunActive) "RUN ON" else "AUTO",
                        color = if (autoRunActive) Color(0xFF93C5FD) else Color(0xFF9FB0C7),
                        fontSize = (8.8f * uiScale).coerceIn(7.2f, 10.5f).sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                    )
                }
            }
        }

        VirtualMoveJoystick(
            strafeMode = strafeMode,
            controller = controller,
            modifier = Modifier.weight(1f).fillMaxWidth().padding(vertical = 2.dp),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            InstantKeyButton(
                label = "JUMP",
                subLabel = if (showSubLabel) "Space" else "",
                key = XKeycode.KEY_SPACE,
                accent = Color(0xFF34D399),
                hapticEnabled = hapticEnabled,
                controller = controller,
                buttonHeight = rowHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1.1f),
            )
            InstantKeyButton(
                label = "ENT",
                subLabel = if (showSubLabel) "Accept" else "",
                key = XKeycode.KEY_ENTER,
                accent = WowGold,
                hapticEnabled = hapticEnabled,
                controller = controller,
                buttonHeight = rowHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(0.85f),
            )
            Surface(
                onClick = onToggleStrafe,
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF131D2D),
                border = BorderStroke(1.dp, DeckBorderGold.copy(alpha = 0.55f)),
                modifier = Modifier.weight(0.75f).height(rowHeight),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (strafeMode) "Q/E" else "A/D",
                        color = WowGold,
                        fontSize = (8.5f * uiScale).coerceIn(7f, 10f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Composable
internal fun VirtualMoveJoystick(
    strafeMode: Boolean,
    controller: TouchX11Controller,
    modifier: Modifier = Modifier,
    onMoveStarted: (() -> Unit)? = null,
) {
    var knobOffsetX by remember { mutableFloatStateOf(0f) }
    var knobOffsetY by remember { mutableFloatStateOf(0f) }
    var active by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.pointerInput(strafeMode) {
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                val cx = size.width / 2f
                val cy = size.height / 2f
                val maxRadius = (minOf(size.width, size.height) * 0.36f).coerceAtLeast(22f)

                fun updateFrom(pos: Offset) {
                    val dx = pos.x - cx
                    val dy = pos.y - cy
                    val dist = hypot(dx, dy)
                    val clampedDist = dist.coerceAtMost(maxRadius)
                    val nx = if (dist > 0.001f) (dx / dist) * (clampedDist / maxRadius) else 0f
                    val ny = if (dist > 0.001f) (dy / dist) * (clampedDist / maxRadius) else 0f
                    knobOffsetX = nx * maxRadius
                    knobOffsetY = ny * maxRadius
                    controller.updateMovementVector(nx, ny, strafeMode)
                }

                active = true
                onMoveStarted?.invoke()
                updateFrom(down.position)
                try {
                    while (true) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == down.id } ?: break
                        if (!change.pressed) break
                        updateFrom(change.position)
                    }
                } finally {
                    active = false
                    knobOffsetX = 0f
                    knobOffsetY = 0f
                    controller.clearMovement()
                }
            }
        },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = (minOf(size.width, size.height) * 0.44f).coerceAtLeast(24f)
            val center = Offset(size.width / 2f, size.height / 2f)

            drawCircle(
                brush = Brush.radialGradient(listOf(Color(0xFF1A2538), Color(0xFF0A0F18)), center, radius),
                radius = radius,
                center = center,
            )
            drawCircle(
                color = if (active) WowGold else DeckBorderGold.copy(alpha = 0.55f),
                radius = radius,
                center = center,
                style = Stroke(width = 2.dp.toPx()),
            )

            val tickInner = radius * 0.65f
            val tickOuter = radius * 0.88f
            val tickColor = WowGold.copy(alpha = 0.45f)
            drawLine(tickColor, Offset(center.x, center.y - tickInner), Offset(center.x, center.y - tickOuter), 2.dp.toPx(), StrokeCap.Round)
            drawLine(tickColor, Offset(center.x, center.y + tickInner), Offset(center.x, center.y + tickOuter), 2.dp.toPx(), StrokeCap.Round)
            drawLine(tickColor, Offset(center.x - tickInner, center.y), Offset(center.x - tickOuter, center.y), 2.dp.toPx(), StrokeCap.Round)
            drawLine(tickColor, Offset(center.x + tickInner, center.y), Offset(center.x + tickOuter, center.y), 2.dp.toPx(), StrokeCap.Round)

            val knobCenter = Offset(center.x + knobOffsetX, center.y + knobOffsetY)
            val knobRadius = radius * 0.36f
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(
                        if (active) WowGold else Color(0xFF3B4D6B),
                        if (active) WowBronze else Color(0xFF1B2436),
                    ),
                    knobCenter,
                    knobRadius,
                ),
                radius = knobRadius,
                center = knobCenter,
            )
            drawCircle(
                color = Color.White.copy(alpha = if (active) 0.7f else 0.25f),
                radius = knobRadius,
                center = knobCenter,
                style = Stroke(width = 1.5.dp.toPx()),
            )
        }
    }
}

@Composable
internal fun CameraAndMouseCluster(
    sensitivity: Float,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    modifier: Modifier = Modifier,
    uiScale: Float = 1f,
) {
    val haptic = LocalHapticFeedback.current
    var orbiting by remember { mutableStateOf(false) }
    val miniBtnHeight = (24f * uiScale).coerceIn(19f, 30f).dp
    val showSubLabel = uiScale >= 0.80f

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(ObsidianGlassBrush)
            .border(BorderStroke(1.dp, GoldBevelBorderBrush), RoundedCornerShape(14.dp))
            .padding((5f * uiScale).coerceIn(3.5f, 6.5f).dp),
        verticalArrangement = Arrangement.spacedBy((4f * uiScale).coerceIn(2.5f, 5f).dp),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(
                    Brush.verticalGradient(
                        if (orbiting) {
                            listOf(Color(0xFF283A58), Color(0xFF131D30))
                        } else {
                            listOf(Color(0xFF141E30), Color(0xFF0A101B))
                        },
                    ),
                )
                .border(
                    BorderStroke(1.dp, if (orbiting) WowGold else DeckBorderGold.copy(alpha = 0.48f)),
                    RoundedCornerShape(10.dp),
                )
                .pointerInput(sensitivity) {
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        var prev = down.position
                        orbiting = true
                        controller.beginCameraOrbit()
                        try {
                            while (true) {
                                val event = awaitPointerEvent()
                                val change = event.changes.firstOrNull { it.id == down.id } ?: break
                                if (!change.pressed) break
                                val dx = change.position.x - prev.x
                                val dy = change.position.y - prev.y
                                prev = change.position
                                if (dx != 0f || dy != 0f) {
                                    controller.moveCameraOrbit(dx, dy, sensitivity)
                                }
                            }
                        } finally {
                            orbiting = false
                            controller.endCameraOrbit()
                        }
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            // Subtle directional orbit indicators
            Canvas(modifier = Modifier.fillMaxSize()) {
                val c = if (orbiting) WowGold.copy(alpha = 0.55f) else WowGold.copy(alpha = 0.22f)
                val cx = size.width / 2f
                val cy = size.height / 2f
                val m = 6.dp.toPx()
                val s = 3.5.dp.toPx()
                // Top / Bottom / Left / Right micro chevrons
                drawLine(c, Offset(cx - s, m + s), Offset(cx, m), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(cx + s, m + s), Offset(cx, m), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(cx - s, size.height - m - s), Offset(cx, size.height - m), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(cx + s, size.height - m - s), Offset(cx, size.height - m), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(m + s, cy - s), Offset(m, cy), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(m + s, cy + s), Offset(m, cy), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(size.width - m - s, cy - s), Offset(size.width - m, cy), 1.3.dp.toPx(), StrokeCap.Round)
                drawLine(c, Offset(size.width - m - s, cy + s), Offset(size.width - m, cy), 1.3.dp.toPx(), StrokeCap.Round)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (orbiting) "LOOK" else "CAM",
                    color = if (orbiting) WowGold else Color(0xFFDCE6F2),
                    fontSize = (9.2f * uiScale).coerceIn(7.5f, 11f).sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp,
                )
                if (showSubLabel) {
                    Text(
                        text = "R-Drag",
                        color = WowMuted,
                        fontSize = (7.5f * uiScale).coerceIn(6.5f, 8.8f).sp,
                    )
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            ActionMiniButton(
                label = "L",
                accent = Color(0xFF60A5FA),
                onClick = {
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.clickMouse(Pointer.Button.BUTTON_LEFT)
                },
                buttonHeight = miniBtnHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1f),
            )
            ActionMiniButton(
                label = "R",
                accent = WowGold,
                onClick = {
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.clickMouse(Pointer.Button.BUTTON_RIGHT)
                },
                buttonHeight = miniBtnHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1f),
            )
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            ActionMiniButton(
                label = "Z+",
                accent = Color(0xFF9FB0C7),
                onClick = { controller.scrollWheel(zoomIn = true) },
                buttonHeight = miniBtnHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1f),
            )
            ActionMiniButton(
                label = "Z-",
                accent = Color(0xFF9FB0C7),
                onClick = { controller.scrollWheel(zoomIn = false) },
                buttonHeight = miniBtnHeight,
                uiScale = uiScale,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun InstantKeyButton(
    label: String,
    subLabel: String,
    key: XKeycode,
    accent: Color,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    modifier: Modifier = Modifier,
    buttonHeight: Dp = 32.dp,
    uiScale: Float = 1f,
) {
    val haptic = LocalHapticFeedback.current
    var pressed by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .height(buttonHeight)
            .clip(RoundedCornerShape(8.dp))
            .background(if (pressed) accent.copy(alpha = 0.35f) else Color(0xFF131D2D))
            .border(BorderStroke(1.dp, if (pressed) accent else accent.copy(alpha = 0.52f)), RoundedCornerShape(8.dp))
            .pointerInput(key) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    pressed = true
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.pressKeyRef(key)
                    try {
                        waitForUpOrCancellation()
                    } finally {
                        pressed = false
                        controller.releaseKeyRef(key)
                    }
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label,
                color = Color.White,
                fontSize = (9.2f * uiScale).coerceIn(7.5f, 10.5f).sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 10.sp,
                maxLines = 1,
            )
            if (subLabel.isNotEmpty()) {
                Text(
                    text = subLabel,
                    color = accent.copy(alpha = 0.85f),
                    fontSize = (6.8f * uiScale).coerceIn(6f, 7.8f).sp,
                    lineHeight = 8.sp,
                    maxLines = 1,
                )
            }
        }
    }
}

@Composable
private fun ActionMiniButton(
    label: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    buttonHeight: Dp = 26.dp,
    uiScale: Float = 1f,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(7.dp),
        color = Color(0xFF131D2D),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.48f)),
        modifier = modifier.height(buttonHeight),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                color = accent,
                fontSize = (8.8f * uiScale).coerceIn(7.2f, 10.2f).sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
            )
        }
    }
}

@Composable
fun TouchClassPickerDialog(
    selectedClass: WowClassPreset,
    selectedSpec: WowSpecPreset = selectedClass.defaultSpec,
    onSelect: (WowClassPreset, WowSpecPreset) -> Unit,
    onDismiss: () -> Unit,
) {
    var activeClass by remember(selectedClass) { mutableStateOf(selectedClass) }
    var activeSpec by remember(selectedClass, selectedSpec) {
        mutableStateOf(if (selectedSpec.wowClass == selectedClass) selectedSpec else selectedClass.defaultSpec)
    }
    val specsForClass = remember(activeClass) { WowSpecPreset.forClass(activeClass) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .heightIn(max = 520.dp),
            contentAlignment = Alignment.Center,
        ) {
            val isWide = maxWidth >= 540.dp
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xF50C1322),
                border = BorderStroke(1.4.dp, GoldBevelBorderBrush),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = if (isWide) 390.dp else 520.dp),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    // Compact Header Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "WOW FOREVER CLASS & SPEC",
                                color = WowGold,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                lineHeight = 16.sp,
                                letterSpacing = 0.7.sp,
                            )
                            Text(
                                text = "Loads authentic WoW Forever rotation icons onto Bar 1 & Bar 2",
                                color = WowMuted,
                                fontSize = 10.sp,
                                lineHeight = 12.sp,
                            )
                        }
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            TextButton(
                                onClick = onDismiss,
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            ) { Text("CANCEL", color = WowMuted, fontSize = 11.sp) }
                            Button(
                                onClick = { onSelect(activeClass, activeSpec) },
                                colors = ButtonDefaults.buttonColors(containerColor = WowBronze, contentColor = Color.White),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            ) {
                                Text(
                                    text = "USE ${activeSpec.fullTitle.uppercase()}",
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 10.5.sp,
                                    maxLines = 1,
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = DeckBorderSubtle)

                    val classGridNode: @Composable (Modifier) -> Unit = { mod ->
                        val cols = if (isWide) 2 else 5
                        val classRows = remember(cols) { WowClassPreset.entries.chunked(cols) }
                        Column(
                            modifier = mod.verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            classRows.forEach { rowPresets ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    rowPresets.forEach { preset ->
                                        val isChosen = preset == activeClass
                                        Surface(
                                            onClick = {
                                                activeClass = preset
                                                if (activeSpec.wowClass != preset) {
                                                    activeSpec = preset.defaultSpec
                                                }
                                            },
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (isChosen) preset.classColor.copy(alpha = 0.24f) else Color(0xFF090F1B),
                                            border = BorderStroke(
                                                width = if (isChosen) 1.6.dp else 1.dp,
                                                color = if (isChosen) preset.classColor else DeckBorderSubtle,
                                            ),
                                            modifier = Modifier.weight(1f),
                                        ) {
                                            if (isWide) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 7.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                ) {
                                                    SpellGlyphIcon(preset.emblem, preset.classColor, Modifier.size(20.dp))
                                                    Text(
                                                        text = if (preset == WowClassPreset.ACTION_BAR) "Bar 1-=" else preset.displayName,
                                                        color = if (isChosen) Color.White else preset.classColor,
                                                        fontSize = 10.5.sp,
                                                        lineHeight = 12.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                }
                                            } else {
                                                Column(
                                                    modifier = Modifier.padding(vertical = 6.dp, horizontal = 2.dp),
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    verticalArrangement = Arrangement.spacedBy(3.dp),
                                                ) {
                                                    SpellGlyphIcon(preset.emblem, preset.classColor, Modifier.size(21.dp))
                                                    Text(
                                                        text = if (preset == WowClassPreset.ACTION_BAR) "1-=" else preset.displayName,
                                                        color = if (isChosen) Color.White else preset.classColor,
                                                        fontSize = 8.5.sp,
                                                        lineHeight = 10.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    val specCardsNode: @Composable (Modifier) -> Unit = { mod ->
                        Column(
                            modifier = mod.verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(7.dp),
                        ) {
                            Text(
                                text = "${activeClass.displayName.uppercase()} SPECIALIZATIONS (${specsForClass.size})",
                                color = activeClass.classColor,
                                fontSize = 9.8.sp,
                                lineHeight = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.6.sp,
                            )
                            specsForClass.forEach { spec ->
                                val isSpecSelected = spec == activeSpec
                                val previewSpells = remember(spec) { WowForeverSpellCatalog.mainBarForSpec(spec).take(6) }
                                val roleColor = when (spec.roleTag) {
                                    "TANK" -> Color(0xFF60A5FA)
                                    "HEAL" -> Color(0xFF34D399)
                                    "DPS" -> Color(0xFFF87171)
                                    else -> WowGold
                                }
                                Surface(
                                    onClick = {
                                        if (isSpecSelected) {
                                            onSelect(activeClass, spec)
                                        } else {
                                            activeSpec = spec
                                        }
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isSpecSelected) activeClass.classColor.copy(alpha = 0.16f) else Color(0xFF090F1B),
                                    border = BorderStroke(
                                        width = if (isSpecSelected) 1.6.dp else 1.dp,
                                        color = if (isSpecSelected) activeClass.classColor else DeckBorderSubtle,
                                    ),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 7.dp),
                                        verticalArrangement = Arrangement.spacedBy(5.dp),
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(7.dp),
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(30.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        Brush.radialGradient(
                                                            listOf(activeClass.classColor.copy(alpha = 0.35f), Color(0xFF070B13)),
                                                        ),
                                                    )
                                                    .border(1.2.dp, activeClass.classColor.copy(alpha = 0.85f), CircleShape)
                                                    .padding(4.dp),
                                                contentAlignment = Alignment.Center,
                                            ) {
                                                SpellGlyphIcon(spec.emblem, activeClass.classColor, Modifier.fillMaxSize())
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                                ) {
                                                    Text(
                                                        text = spec.specName,
                                                        color = Color.White,
                                                        fontSize = 12.sp,
                                                        lineHeight = 14.sp,
                                                        fontWeight = FontWeight.ExtraBold,
                                                        maxLines = 1,
                                                    )
                                                    Surface(
                                                        shape = RoundedCornerShape(4.dp),
                                                        color = roleColor.copy(alpha = 0.22f),
                                                        border = BorderStroke(0.8.dp, roleColor.copy(alpha = 0.7f)),
                                                    ) {
                                                        Text(
                                                            text = spec.roleTag,
                                                            color = roleColor,
                                                            fontSize = 7.8.sp,
                                                            lineHeight = 9.sp,
                                                            fontWeight = FontWeight.Black,
                                                            modifier = Modifier.padding(horizontal = 4.5.dp, vertical = 1.dp),
                                                        )
                                                    }
                                                }
                                                Text(
                                                    text = spec.rotationSummary,
                                                    color = Color(0xFFB6C6DC),
                                                    fontSize = 9.sp,
                                                    lineHeight = 11.sp,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis,
                                                )
                                            }
                                            if (isSpecSelected) {
                                                Surface(
                                                    onClick = { onSelect(activeClass, spec) },
                                                    shape = RoundedCornerShape(7.dp),
                                                    color = WowBronze,
                                                    border = BorderStroke(1.dp, WowGold),
                                                ) {
                                                    Text(
                                                        text = "LOAD",
                                                        color = Color.White,
                                                        fontSize = 9.sp,
                                                        lineHeight = 11.sp,
                                                        fontWeight = FontWeight.ExtraBold,
                                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                    )
                                                }
                                            }
                                        }

                                        // 6-icon visual Bar 1 rotation preview
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            previewSpells.forEachIndexed { idx, previewSlot ->
                                                Column(
                                                    modifier = Modifier.weight(1f),
                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                    verticalArrangement = Arrangement.spacedBy(2.dp),
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(31.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                Brush.radialGradient(
                                                                    listOf(previewSlot.school.topColor, previewSlot.school.bottomColor),
                                                                ),
                                                            )
                                                            .border(
                                                                width = if (idx == 0) 1.5.dp else 1.dp,
                                                                color = if (idx == 0) WowGold else previewSlot.school.accentColor.copy(alpha = 0.72f),
                                                                shape = CircleShape,
                                                            )
                                                            .padding(4.dp),
                                                        contentAlignment = Alignment.Center,
                                                    ) {
                                                        SpellGlyphIcon(previewSlot.glyph, previewSlot.school.accentColor, Modifier.fillMaxSize())
                                                    }
                                                    Text(
                                                        text = previewSlot.label,
                                                        color = if (idx == 0) WowGold else Color(0xFFCBD5E1),
                                                        fontSize = 7.5.sp,
                                                        lineHeight = 9.sp,
                                                        fontWeight = if (idx == 0) FontWeight.Bold else FontWeight.Medium,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                        textAlign = TextAlign.Center,
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            classGridNode(Modifier.weight(0.36f))
                            specCardsNode(Modifier.weight(0.64f))
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            classGridNode(Modifier.fillMaxWidth())
                            HorizontalDivider(color = DeckBorderSubtle)
                            specCardsNode(Modifier.fillMaxWidth().weight(1f, fill = false))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TouchSpellEditorDialog(
    slot: SpellSlot,
    spec: WowSpecPreset,
    onSave: (SpellSlot) -> Unit,
    onDismiss: () -> Unit,
) {
    val wowClass = spec.wowClass
    var label by remember(slot) { mutableStateOf(slot.label) }
    var selectedKey by remember(slot) { mutableStateOf(slot.key) }
    var selectedModifier by remember(slot) { mutableStateOf(slot.modifier) }
    var selectedGlyph by remember(slot) { mutableStateOf(slot.glyph) }
    var selectedSchool by remember(slot) { mutableStateOf(slot.school) }
    var selectedCooldown by remember(slot) { mutableFloatStateOf(slot.cooldownSeconds) }
    var searchQuery by remember { mutableStateOf("") }
    var showAllClasses by remember { mutableStateOf(false) }

    val classTemplates = remember(spec) { TouchSpellPresets.specAbilityCatalog(spec) }
    val allClassTemplates = remember {
        WowClassPreset.entries
            .filter { it != WowClassPreset.ACTION_BAR }
            .flatMap { TouchSpellPresets.classAbilityCatalog(it) }
            .distinctBy { it.label.lowercase() }
    }
    val filteredTemplates = remember(searchQuery, showAllClasses, classTemplates, allClassTemplates) {
        val base = if (showAllClasses) allClassTemplates else classTemplates
        val q = searchQuery.trim()
        if (q.isEmpty()) base
        else base.filter {
            it.label.contains(q, ignoreCase = true) ||
                it.glyph.displayName.contains(q, ignoreCase = true)
        }
    }
    val filteredGlyphs = remember(searchQuery) {
        val q = searchQuery.trim()
        if (q.isEmpty()) SpellGlyph.entries
        else SpellGlyph.entries.filter {
            it.displayName.contains(q, ignoreCase = true) || it.name.contains(q, ignoreCase = true)
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .heightIn(max = 560.dp),
            contentAlignment = Alignment.Center,
        ) {
            val isWide = maxWidth >= 560.dp
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xF50C1322),
                border = BorderStroke(1.4.dp, GoldBevelBorderBrush),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = if (isWide) 390.dp else 560.dp),
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    // Header with live jewel icon preview + Save / Cancel
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Brush.radialGradient(listOf(selectedSchool.topColor, selectedSchool.bottomColor)))
                                .border(1.8.dp, WowGold, CircleShape)
                                .padding(5.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            SpellGlyphIcon(selectedGlyph, selectedSchool.accentColor, Modifier.fillMaxSize())
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "CUSTOMIZE SPELL SLOT",
                                color = WowGold,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                lineHeight = 16.sp,
                            )
                            Text(
                                text = "${spec.fullTitle} • Sends ${selectedModifier.badge}${selectedKey.badge} to WoW",
                                color = WowMuted,
                                fontSize = 10.sp,
                                lineHeight = 12.sp,
                            )
                        }
                        TextButton(
                            onClick = onDismiss,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        ) { Text("CANCEL", color = WowMuted, fontSize = 11.sp) }
                        Button(
                            onClick = {
                                onSave(
                                    slot.copy(
                                        label = label.trim().ifEmpty { slot.label },
                                        key = selectedKey,
                                        modifier = selectedModifier,
                                        glyph = selectedGlyph,
                                        school = selectedSchool,
                                        cooldownSeconds = selectedCooldown,
                                    ),
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = WowBronze, contentColor = Color.White),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        ) {
                            Text("SAVE SPELL", fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                        }
                    }

                    HorizontalDivider(color = DeckBorderSubtle)

                    val spellbookPane: @Composable (Modifier) -> Unit = { mod ->
                        Column(
                            modifier = mod,
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = { Text("Search WoW Forever spells or icons...", fontSize = 11.sp) },
                                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = WowGold, modifier = Modifier.size(17.dp)) },
                                trailingIcon = if (searchQuery.isNotEmpty()) {
                                    {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Clear",
                                            tint = WowMuted,
                                            modifier = Modifier.size(16.dp).clickable { searchQuery = "" },
                                        )
                                    }
                                } else null,
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                DeckChip("${wowClass.displayName.uppercase()} (${classTemplates.size})", !showAllClasses, WowGold) {
                                    showAllClasses = false
                                }
                                DeckChip("ALL WOW FOREVER (${allClassTemplates.size})", showAllClasses, Color(0xFF38BDF8)) {
                                    showAllClasses = true
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(if (isWide) 195.dp else 150.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFF070C15))
                                    .border(1.dp, DeckBorderSubtle, RoundedCornerShape(10.dp))
                                    .padding(6.dp),
                            ) {
                                if (filteredTemplates.isEmpty()) {
                                    Text(
                                        text = "No matching spells — tap ALL WOW FOREVER or type a custom name",
                                        color = WowMuted,
                                        fontSize = 10.sp,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.align(Alignment.Center).padding(8.dp),
                                    )
                                } else {
                                    LazyVerticalGrid(
                                        columns = GridCells.Fixed(2),
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                        verticalArrangement = Arrangement.spacedBy(5.dp),
                                        modifier = Modifier.fillMaxSize(),
                                    ) {
                                        items(filteredTemplates, key = { "${it.label}_${it.glyph.name}" }) { tpl ->
                                            val active = label.equals(tpl.label, ignoreCase = true) && selectedGlyph == tpl.glyph
                                            Surface(
                                                onClick = {
                                                    label = tpl.label
                                                    selectedGlyph = tpl.glyph
                                                    selectedSchool = tpl.school
                                                    selectedCooldown = tpl.cooldownSeconds
                                                },
                                                shape = RoundedCornerShape(9.dp),
                                                color = if (active) tpl.school.topColor else Color(0xFF101929),
                                                border = BorderStroke(
                                                    width = if (active) 1.5.dp else 1.dp,
                                                    color = if (active) WowGold else tpl.school.accentColor.copy(alpha = 0.42f),
                                                ),
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.5.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(25.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                Brush.radialGradient(
                                                                    listOf(tpl.school.topColor, tpl.school.bottomColor),
                                                                ),
                                                            )
                                                            .border(0.9.dp, tpl.school.accentColor.copy(alpha = 0.7f), CircleShape)
                                                            .padding(3.dp),
                                                        contentAlignment = Alignment.Center,
                                                    ) {
                                                        SpellGlyphIcon(tpl.glyph, tpl.school.accentColor, Modifier.fillMaxSize())
                                                    }
                                                    Text(
                                                        text = tpl.label,
                                                        color = Color.White,
                                                        fontSize = 9.8.sp,
                                                        lineHeight = 11.sp,
                                                        fontWeight = FontWeight.SemiBold,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    val detailsPane: @Composable (Modifier) -> Unit = { mod ->
                        Column(
                            modifier = mod.verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(7.dp),
                        ) {
                            Text("WOW KEYBIND", color = WowGold, fontSize = 9.5.sp, lineHeight = 11.sp, fontWeight = FontWeight.Bold)
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                SpellKey.entries.forEach { key ->
                                    DeckChip(key.badge, selectedKey == key, Color(0xFF60A5FA)) { selectedKey = key }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SpellModifier.entries.forEach { modItem ->
                                    DeckChip(
                                        if (modItem == SpellModifier.NONE) "No Mod" else modItem.name,
                                        selectedModifier == modItem,
                                        WowGold,
                                    ) {
                                        selectedModifier = modItem
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = label,
                                onValueChange = { if (it.length <= 16) label = it },
                                label = { Text("Custom Spell Name", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )

                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SpellSchoolColor.entries.forEach { school ->
                                    val active = selectedSchool == school
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(Brush.verticalGradient(listOf(school.accentColor, school.topColor)))
                                            .border(if (active) 2.2.dp else 1.dp, if (active) Color.White else DeckBorderSubtle, CircleShape)
                                            .clickable { selectedSchool = school },
                                    )
                                }
                            }

                            Text(
                                text = "CUSTOM ICONS (${filteredGlyphs.size} • ${selectedGlyph.displayName})",
                                color = WowGold,
                                fontSize = 9.5.sp,
                                lineHeight = 11.sp,
                                fontWeight = FontWeight.Bold,
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(104.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFF070C15))
                                    .border(1.dp, DeckBorderSubtle, RoundedCornerShape(10.dp))
                                    .padding(5.dp),
                            ) {
                                LazyVerticalGrid(
                                    columns = GridCells.Fixed(if (isWide) 6 else 5),
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    verticalArrangement = Arrangement.spacedBy(5.dp),
                                    modifier = Modifier.fillMaxSize(),
                                ) {
                                    items(filteredGlyphs, key = { it.name }) { glyph ->
                                        val active = selectedGlyph == glyph
                                        Box(
                                            modifier = Modifier.fillMaxWidth(),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(38.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        if (active) {
                                                            Brush.radialGradient(listOf(selectedSchool.topColor, selectedSchool.bottomColor))
                                                        } else {
                                                            Brush.radialGradient(listOf(Color(0xFF152033), Color(0xFF0A0F19)))
                                                        },
                                                    )
                                                    .border(
                                                        width = if (active) 1.6.dp else 1.dp,
                                                        color = if (active) WowGold else DeckBorderSubtle,
                                                        shape = CircleShape,
                                                    )
                                                    .clickable { selectedGlyph = glyph }
                                                    .padding(5.dp),
                                                contentAlignment = Alignment.Center,
                                            ) {
                                                SpellGlyphIcon(glyph, selectedSchool.accentColor, Modifier.fillMaxSize())
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            spellbookPane(Modifier.weight(0.50f))
                            detailsPane(Modifier.weight(0.50f))
                        }
                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f, fill = false)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            spellbookPane(Modifier.fillMaxWidth())
                            detailsPane(Modifier.fillMaxWidth())
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TouchDeckSettingsDialog(
    config: TouchDeckConfig,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onDismiss: () -> Unit,
    onEnterLayoutMode: (() -> Unit)? = null,
    onToggleWowActionBars: (() -> Unit)? = null,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF0F1726),
        shape = RoundedCornerShape(18.dp),
        title = {
            Text("TOUCH DECK CUSTOMIZATION", color = WowGold, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, letterSpacing = 0.6.sp)
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 460.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("COMBAT OVERLAY STYLE (SLABPHONES)", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    OverlayCombatStyle.entries.forEach { style ->
                        DeckChip(style.label, config.combatStyle == style, Color(0xFF34D399)) {
                            onConfigChange(config.copy(combatStyle = style))
                        }
                    }
                }
                Text(
                    text = config.combatStyle.description,
                    color = WowMuted,
                    fontSize = 10.sp,
                )

                Text("OVERLAY SIZE, POSITION & BAG CLEARANCE", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)

                if (onEnterLayoutMode != null) {
                    Button(
                        onClick = onEnterLayoutMode,
                        colors = ButtonDefaults.buttonColors(containerColor = WowBronze, contentColor = Color.White),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(vertical = 9.dp),
                    ) {
                        Icon(Icons.Default.OpenWith, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("DRAG & RESIZE OVERLAY LIVE", fontSize = 11.5.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }

                if (onToggleWowActionBars != null) {
                    OutlinedButton(
                        onClick = onToggleWowActionBars,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(
                            1.dp,
                            if (config.hideGameActionBars) Color(0xFFA78BFA) else DeckBorderGold.copy(alpha = 0.7f),
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(vertical = 8.dp),
                    ) {
                        Text(
                            text = if (config.hideGameActionBars) {
                                "SHOW IN-GAME WOW ACTION BARS (Shift+F12)"
                            } else {
                                "HIDE IN-GAME WOW ACTION BARS (Shift+F12)"
                            },
                            color = if (config.hideGameActionBars) Color(0xFFC4B5FD) else WowGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                        )
                    }
                }

                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    OverlayLayoutPreset.entries.forEach { preset ->
                        val active = abs(config.overlaySpellScale - preset.spellScale) < 0.03f &&
                            abs(config.overlaySpellOffsetY - preset.spellOffsetY) < 4f
                        DeckChip(preset.label, active, WowGold) {
                            onConfigChange(config.applyOverlayPreset(preset))
                        }
                    }
                }

                SettingsSliderRow(
                    label = "Spell Deck / Arc Size",
                    valueText = "${(config.overlaySpellScale * 100).roundToInt()}%",
                    value = config.overlaySpellScale,
                    range = 0.60f..1.25f,
                ) { onConfigChange(config.copy(overlaySpellScale = it)) }

                SettingsSliderRow(
                    label = "Camera Pad Size (Independent)",
                    valueText = "${(config.overlayCamScale * 100).roundToInt()}%",
                    value = config.overlayCamScale,
                    range = 0.55f..1.35f,
                ) { onConfigChange(config.copy(overlayCamScale = it)) }

                SettingsSliderRow(
                    label = "Move Stick Size",
                    valueText = "${(config.overlayMoveScale * 100).roundToInt()}%",
                    value = config.overlayMoveScale,
                    range = 0.60f..1.25f,
                ) { onConfigChange(config.copy(overlayMoveScale = it)) }

                SettingsSliderRow(
                    label = "Top Control Bar Size",
                    valueText = "${(config.overlayTopBarScale * 100).roundToInt()}%",
                    value = config.overlayTopBarScale,
                    range = 0.75f..1.15f,
                ) { onConfigChange(config.copy(overlayTopBarScale = it)) }

                SettingsSliderRow(
                    label = "Fishing Overlay Size",
                    valueText = "${(config.overlayFishingScale * 100).roundToInt()}%",
                    value = config.overlayFishingScale,
                    range = 0.65f..1.25f,
                ) { onConfigChange(config.copy(overlayFishingScale = it)) }

                SettingsSliderRow(
                    label = "Overlay Opacity",
                    valueText = "${(config.overlayOpacity * 100).roundToInt()}%",
                    value = config.overlayOpacity,
                    range = 0.25f..0.98f,
                ) { onConfigChange(config.copy(overlayOpacity = it)) }

                DeckToggleRow("Show Right Camera Pad in Overlay", config.showOverlayCameraPad) {
                    onConfigChange(config.copy(showOverlayCameraPad = it))
                }
                DeckToggleRow("Collapse Top Bar to Compact Mini Pill", config.topBarCollapsed) {
                    onConfigChange(config.copy(topBarCollapsed = it))
                }

                OutlinedButton(
                    onClick = { onConfigChange(config.resetOverlayLayout()) },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 7.dp),
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = WowGold, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Reset Overlay Sizes & Positions (Bag Clear)", color = WowGold, fontSize = 11.sp)
                }

                HorizontalDivider(color = DeckBorderSubtle)

                Text("CONTROL MODE (GAMEPAD CVAR APPLIES ON NEXT LAUNCH)", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    InputPlayStyle.entries.forEach { style ->
                        DeckChip(style.shortLabel, config.inputStyle == style, WowGold) {
                            onConfigChange(config.copy(inputStyle = style))
                        }
                    }
                }
                Text(
                    text = config.inputStyle.description,
                    color = WowMuted,
                    fontSize = 10.sp,
                )

                Text("LAYOUT MODE", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    TouchLayoutMode.entries.forEach { mode ->
                        DeckChip(mode.shortLabel, config.layoutMode == mode, WowGold) {
                            onConfigChange(config.copy(layoutMode = mode))
                        }
                    }
                }

                Text(
                    text = "SPLIT TOP DISPLAY RATIO: ${(config.splitRatio * 100).toInt()}%",
                    color = Color(0xFFE2E8F0),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(0.45f to "45% Top", 0.50f to "50 / 50", 0.55f to "55% Top").forEach { (ratio, label) ->
                        DeckChip(label, abs(config.splitRatio - ratio) < 0.02f, WowGold) {
                            onConfigChange(config.copy(splitRatio = ratio))
                        }
                    }
                }

                HorizontalDivider(color = DeckBorderSubtle)

                DeckToggleRow("Easy Fishing Mode (One-Thumb Deck)", config.fishingModeActive) {
                    onConfigChange(config.copy(fishingModeActive = it))
                }
                DeckToggleRow("Vertical Fishing Mode (Lock Portrait)", config.verticalFishingMode) { enabled ->
                    onConfigChange(
                        config.copy(
                            verticalFishingMode = enabled,
                            fishingModeActive = if (enabled) true else config.fishingModeActive,
                        ),
                    )
                }
                DeckToggleRow("Built-in WoWForeverFishing Addon (Next Launch)", config.installFishingAddon) {
                    onConfigChange(config.copy(installFishingAddon = it))
                }
                DeckToggleRow("Portrait Phone: Exact 16:9 Top Fit", config.fitPortraitTo16By9) {
                    onConfigChange(config.copy(fitPortraitTo16By9 = it))
                }
                DeckToggleRow("Foldable Flex 21:9 Lid (Next Launch)", config.preferFlexWideAspect) {
                    onConfigChange(config.copy(preferFlexWideAspect = it))
                }
                DeckToggleRow("Swap Left/Right Hands", config.swapHands) {
                    onConfigChange(config.copy(swapHands = it))
                }
                DeckToggleRow("Stick Strafe Mode (Q/E vs A/D)", config.strafeMode) {
                    onConfigChange(config.copy(strafeMode = it))
                }
                DeckToggleRow("Haptic Feedback on Cast", config.hapticFeedback) {
                    onConfigChange(config.copy(hapticFeedback = it))
                }
                DeckToggleRow("Show Keybind Badges", config.showKeybindBadges) {
                    onConfigChange(config.copy(showKeybindBadges = it))
                }
                DeckToggleRow("Show Spell Labels", config.showSpellNames) {
                    onConfigChange(config.copy(showSpellNames = it))
                }

                SettingsSliderRow(
                    label = "Camera Orbit Sensitivity",
                    valueText = "${"%.1f".format(config.cameraSensitivity)}x",
                    value = config.cameraSensitivity,
                    range = 0.6f..3.2f,
                ) { onConfigChange(config.copy(cameraSensitivity = it)) }

                OutlinedButton(
                    onClick = { onConfigChange(config.resetCurrentClass()) },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 8.dp),
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = WowGold, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Reset ${config.resolvedSpec.fullTitle} Spells to Default", color = WowGold, fontSize = 11.sp)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = WowBronze, contentColor = Color.White),
            ) {
                Text("DONE", fontWeight = FontWeight.Bold)
            }
        },
    )
}

@Composable
private fun SettingsSliderRow(
    label: String,
    valueText: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = label, color = Color(0xFFE2E8F0), fontSize = 11.sp, fontWeight = FontWeight.Medium)
            Text(text = valueText, color = WowGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        Slider(
            value = value.coerceIn(range.start, range.endInclusive),
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(thumbColor = WowGold, activeTrackColor = WowBronze),
            modifier = Modifier.height(32.dp),
        )
    }
}

@Composable
private fun DeckToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(text = label, color = Color(0xFFCBD5E1), fontSize = 12.sp, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
