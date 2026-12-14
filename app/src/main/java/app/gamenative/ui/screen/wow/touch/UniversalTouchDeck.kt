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
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.gamenative.ui.theme.WowBronze
import app.gamenative.ui.theme.WowGold
import app.gamenative.ui.theme.WowMuted
import com.winlator.xserver.Pointer
import com.winlator.xserver.XKeycode
import kotlin.math.abs
import kotlin.math.hypot

private val DeckBackgroundTop = Color(0xFF0B101A)
private val DeckBackgroundBottom = Color(0xFF06090F)
private val DeckCardSurface = Color(0xFF121A28)
private val DeckBorderGold = Color(0xFF8C6B3F)
private val DeckBorderSubtle = Color(0xFF243247)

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

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = minHeight)
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF0E1420), Color(0xFF171E2E), Color(0xFF0E1420)),
                ),
            )
            .border(BorderStroke(0.75.dp, DeckBorderGold.copy(alpha = 0.55f)))
            .padding(horizontal = 6.dp, vertical = 3.dp),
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
                    ClassPresetPill(config.selectedClass, onSelectClassClick)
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
                ClassPresetPill(config.selectedClass, onSelectClassClick)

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
    val spells = remember(config.selectedClass, config.activeBarPage, config.customOverrides) {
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
 * Anchors controls cleanly to TopCenter, BottomStart, and BottomEnd so the entire center
 * game viewport remains 100% open to direct touch taps, looting, and quests.
 */
@Composable
fun BoxScope.LandscapeOverlaySpellDeck(
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    isEditMode: Boolean,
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
    onEditSlotRequested: (SpellSlot) -> Unit,
    onShowKeyboard: () -> Unit,
    onOpenDeckSettings: () -> Unit,
    onHideOverlay: () -> Unit,
    onOpenQuickMenu: () -> Unit,
) {
    val spells = remember(config.selectedClass, config.activeBarPage, config.customOverrides) {
        config.resolvedSpellsForPage(config.activeBarPage)
    }
    var autoRunVisual by remember { mutableStateOf(false) }
    val alpha = config.overlayOpacity.coerceIn(0.35f, 0.98f)

    DisposableEffect(controller) {
        onDispose { controller.releaseAll() }
    }

    // 1. Sleek Top-Center translucent control pill (keeps camera cutout clear)
    Surface(
        shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp),
        color = Color(0xCC0D1320),
        border = BorderStroke(1.dp, DeckBorderGold.copy(alpha = 0.65f)),
        modifier = Modifier
            .align(Alignment.TopCenter)
            .displayCutoutPadding()
            .padding(horizontal = 8.dp)
            .alpha(alpha),
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 6.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            ClassPresetPill(config.selectedClass, onSelectClassClick)
            DeckChip("FISH", config.fishingModeActive, Color(0xFF38BDF8), onToggleFishingMode)
            TouchSpellPresets.pageLabels.forEachIndexed { idx, label ->
                DeckChip(label, config.activeBarPage == idx, WowGold) {
                    onConfigChange(config.copy(activeBarPage = idx))
                }
            }
            DeckChip(
                label = when {
                    displayZoom >= 3.0f -> "3.5x"
                    displayZoom > 1.05f -> "2.5x"
                    else -> "ZOOM"
                },
                active = displayZoom > 1.05f,
                activeColor = Color(0xFFFBBF24),
                onClick = onCycleZoom,
            )
            DeckChip(if (directTouchMode) "TAP" else "PAD", directTouchMode, Color(0xFF34D399), onToggleTouchMode)
            DeckChip("SHF", stickyShift, Color(0xFF60A5FA)) { onToggleModifier(SpellModifier.SHIFT) }
            DeckChip("CTL", stickyCtrl, Color(0xFFC084FC)) { onToggleModifier(SpellModifier.CTRL) }
            if (!lastInputFeedback.isNullOrBlank()) {
                Text(
                    text = lastInputFeedback,
                    color = Color(0xFFFDE68A),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                )
            }
            BarIconButton(Icons.Default.Edit, "Edit Spells", isEditMode, onToggleEditMode)
            BarIconButton(Icons.Default.Keyboard, "Keyboard", false, onShowKeyboard)
            BarIconButton(Icons.Default.Tune, "Settings", false, onOpenDeckSettings)
            BarIconButton(Icons.Default.Fullscreen, "Hide Overlay", false, onHideOverlay)
            BarIconButton(Icons.Default.Menu, "Menu", false, onOpenQuickMenu)
        }
    }

    // 2. Left thumb cluster: Movement Stick + TAB / JUMP / ENT / AUTO
    val moveAlignment = if (config.swapHands) Alignment.BottomEnd else Alignment.BottomStart
    val spellAlignment = if (config.swapHands) Alignment.BottomStart else Alignment.BottomEnd

    Box(
        modifier = Modifier
            .align(moveAlignment)
            .displayCutoutPadding()
            .padding(10.dp)
            .width(178.dp)
            .height(216.dp)
            .alpha(alpha),
    ) {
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
            modifier = Modifier.fillMaxSize(),
        )
    }

    // 3. Right thumb cluster: 4x3 Spell Matrix + Compact Camera Orbit & Mouse strip
    Row(
        modifier = Modifier
            .align(spellAlignment)
            .displayCutoutPadding()
            .padding(10.dp)
            .width(340.dp)
            .height(216.dp)
            .alpha(alpha),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        SpellIconMatrix(
            spells = spells,
            columns = 4,
            isEditMode = isEditMode,
            config = config,
            controller = controller,
            onEditSlot = onEditSlotRequested,
            modifier = Modifier.weight(0.76f).fillMaxHeight(),
        )
        CameraAndMouseCluster(
            sensitivity = config.cameraSensitivity,
            hapticEnabled = config.hapticFeedback,
            controller = controller,
            modifier = Modifier.weight(0.24f).fillMaxHeight(),
        )
    }
}

@Composable
private fun ClassPresetPill(
    wowClass: WowClassPreset,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = wowClass.classColor.copy(alpha = 0.18f),
        border = BorderStroke(1.dp, wowClass.classColor.copy(alpha = 0.65f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            SpellGlyphIcon(wowClass.emblem, wowClass.classColor, Modifier.size(15.dp))
            Text(
                text = wowClass.displayName.uppercase(),
                color = wowClass.classColor,
                fontSize = 10.sp,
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
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(7.dp),
        color = if (active) activeColor.copy(alpha = 0.24f) else Color(0xFF141C2B),
        border = BorderStroke(1.dp, if (active) activeColor else DeckBorderSubtle),
    ) {
        Text(
            text = label,
            color = if (active) Color.White else Color(0xFF94A3B8),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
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
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(7.dp),
        color = if (active) WowBronze else Color(0xFF162032),
        border = BorderStroke(1.dp, if (active) WowGold else DeckBorderSubtle),
    ) {
        Box(modifier = Modifier.size(28.dp), contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = if (active) Color.White else WowGold,
                modifier = Modifier.size(16.dp),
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
) {
    val rows = remember(spells, columns) { spells.chunked(columns) }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xE00E1522))
            .border(
                BorderStroke(
                    width = if (isEditMode) 1.5.dp else 1.dp,
                    color = if (isEditMode) WowGold else DeckBorderGold.copy(alpha = 0.45f),
                ),
                RoundedCornerShape(12.dp),
            )
            .padding(5.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        if (isEditMode) {
            Text(
                text = "EDIT MODE — TAP ANY ICON TO MATCH YOUR WOW BAR (1-=)",
                color = WowGold,
                fontSize = 8.5.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        rows.forEach { rowSlots ->
            Row(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(5.dp),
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
                        modifier = Modifier.weight(1f).fillMaxHeight(),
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

    val shape = RoundedCornerShape(10.dp)
    val borderBrush = if (isPressed) {
        Brush.linearGradient(listOf(Color(0xFFFFF3C4), WowGold, Color(0xFFFFF3C4)))
    } else if (isEditMode) {
        Brush.linearGradient(listOf(WowGold, WowBronze))
    } else {
        Brush.linearGradient(
            listOf(
                slot.school.accentColor.copy(alpha = 0.72f),
                DeckBorderGold.copy(alpha = 0.75f),
                Color(0xFF2B2218),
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
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    if (isPressed) {
                        listOf(slot.school.accentColor.copy(alpha = 0.55f), slot.school.topColor)
                    } else {
                        listOf(slot.school.topColor, slot.school.bottomColor)
                    },
                ),
            )
            .border(BorderStroke(if (isPressed) 2.dp else 1.25.dp, borderBrush), shape)
            .then(touchModifier),
    ) {
        SpellGlyphIcon(
            glyph = slot.glyph,
            accent = slot.school.accentColor,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 5.dp, bottom = if (showLabel) 15.dp else 5.dp, start = 7.dp, end = 7.dp),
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
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(3.dp)
                    .background(Color.Black.copy(alpha = 0.68f), RoundedCornerShape(4.dp))
                    .padding(horizontal = 4.dp, vertical = 1.dp),
            ) {
                Text(
                    text = slot.keybindBadge,
                    color = Color(0xFFFDE68A),
                    fontSize = 8.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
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
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.64f))
                    .padding(horizontal = 2.dp, vertical = 1.5.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = slot.label,
                    color = Color(0xFFF8FAFC),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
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
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DeckCardSurface.copy(alpha = 0.92f))
            .border(BorderStroke(1.dp, DeckBorderSubtle), RoundedCornerShape(12.dp))
            .padding(5.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            InstantKeyButton("TAB", "Target", XKeycode.KEY_TAB, Color(0xFFF59E0B), hapticEnabled, controller, Modifier.weight(1f))
            Surface(
                onClick = onToggleAutoRun,
                shape = RoundedCornerShape(8.dp),
                color = if (autoRunActive) Color(0xFF1E3A5F) else Color(0xFF162030),
                border = BorderStroke(1.dp, if (autoRunActive) Color(0xFF60A5FA) else DeckBorderSubtle),
                modifier = Modifier.weight(1f).height(32.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (autoRunActive) "RUN ON" else "AUTO",
                        color = if (autoRunActive) Color(0xFF93C5FD) else WowMuted,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }

        VirtualMoveJoystick(
            strafeMode = strafeMode,
            controller = controller,
            modifier = Modifier.weight(1f).fillMaxWidth().padding(vertical = 3.dp),
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            InstantKeyButton("JUMP", "Space", XKeycode.KEY_SPACE, Color(0xFF34D399), hapticEnabled, controller, Modifier.weight(1.1f))
            InstantKeyButton("ENT", "Accept", XKeycode.KEY_ENTER, WowGold, hapticEnabled, controller, Modifier.weight(0.85f))
            Surface(
                onClick = onToggleStrafe,
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF162030),
                border = BorderStroke(1.dp, DeckBorderGold.copy(alpha = 0.5f)),
                modifier = Modifier.weight(0.75f).height(32.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (strafeMode) "Q/E" else "A/D",
                        color = WowGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold,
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
) {
    val haptic = LocalHapticFeedback.current
    var orbiting by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DeckCardSurface.copy(alpha = 0.92f))
            .border(BorderStroke(1.dp, DeckBorderSubtle), RoundedCornerShape(12.dp))
            .padding(5.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(9.dp))
                .background(
                    Brush.verticalGradient(
                        if (orbiting) {
                            listOf(Color(0xFF283752), Color(0xFF162033))
                        } else {
                            listOf(Color(0xFF151E2E), Color(0xFF0D131F))
                        },
                    ),
                )
                .border(
                    BorderStroke(1.dp, if (orbiting) WowGold else DeckBorderGold.copy(alpha = 0.4f)),
                    RoundedCornerShape(9.dp),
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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (orbiting) "LOOK" else "CAM",
                    color = if (orbiting) WowGold else Color(0xFFCBD5E1),
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp,
                )
                Text(text = "R-Drag", color = WowMuted, fontSize = 8.sp)
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            ActionMiniButton("L", Color(0xFF60A5FA), {
                if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                controller.clickMouse(Pointer.Button.BUTTON_LEFT)
            }, Modifier.weight(1f))
            ActionMiniButton("R", WowGold, {
                if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                controller.clickMouse(Pointer.Button.BUTTON_RIGHT)
            }, Modifier.weight(1f))
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
            ActionMiniButton("Z+", Color(0xFF94A3B8), { controller.scrollWheel(zoomIn = true) }, Modifier.weight(1f))
            ActionMiniButton("Z-", Color(0xFF94A3B8), { controller.scrollWheel(zoomIn = false) }, Modifier.weight(1f))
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
) {
    val haptic = LocalHapticFeedback.current
    var pressed by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .height(32.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (pressed) accent.copy(alpha = 0.35f) else Color(0xFF162030))
            .border(BorderStroke(1.dp, if (pressed) accent else accent.copy(alpha = 0.5f)), RoundedCornerShape(8.dp))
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
            Text(text = label, color = Color.White, fontSize = 9.5.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 10.sp)
            Text(text = subLabel, color = accent.copy(alpha = 0.85f), fontSize = 7.sp, lineHeight = 8.sp)
        }
    }
}

@Composable
private fun ActionMiniButton(
    label: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(7.dp),
        color = Color(0xFF162030),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = modifier.height(26.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = label, color = accent, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TouchClassPickerDialog(
    selected: WowClassPreset,
    onSelect: (WowClassPreset) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF131D2E),
        shape = RoundedCornerShape(16.dp),
        title = {
            Text("CHOOSE SPELL DECK CLASS", color = WowGold, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        },
        text = {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.heightIn(max = 340.dp),
            ) {
                items(WowClassPreset.entries) { preset ->
                    val isSelected = preset == selected
                    Surface(
                        onClick = { onSelect(preset) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) preset.classColor.copy(alpha = 0.25f) else Color(0xFF0E1624),
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) preset.classColor else DeckBorderSubtle,
                        ),
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            SpellGlyphIcon(preset.emblem, preset.classColor, Modifier.size(30.dp))
                            Text(
                                text = preset.displayName,
                                color = preset.classColor,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("CLOSE", color = WowGold) }
        },
    )
}

@Composable
fun TouchSpellEditorDialog(
    slot: SpellSlot,
    wowClass: WowClassPreset,
    onSave: (SpellSlot) -> Unit,
    onDismiss: () -> Unit,
) {
    var label by remember(slot) { mutableStateOf(slot.label) }
    var selectedKey by remember(slot) { mutableStateOf(slot.key) }
    var selectedModifier by remember(slot) { mutableStateOf(slot.modifier) }
    var selectedGlyph by remember(slot) { mutableStateOf(slot.glyph) }
    var selectedSchool by remember(slot) { mutableStateOf(slot.school) }
    var selectedCooldown by remember(slot) { mutableFloatStateOf(slot.cooldownSeconds) }
    val classTemplates = remember(wowClass) { TouchSpellPresets.classAbilityCatalog(wowClass) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF131D2E),
        shape = RoundedCornerShape(16.dp),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Brush.verticalGradient(listOf(selectedSchool.topColor, selectedSchool.bottomColor)))
                        .border(1.dp, WowGold, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    SpellGlyphIcon(selectedGlyph, selectedSchool.accentColor, Modifier.size(28.dp))
                }
                Column {
                    Text("CUSTOMIZE SPELL ICON", color = WowGold, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("Sends key: ${selectedModifier.badge}${selectedKey.badge} to WoW", color = WowMuted, fontSize = 11.sp)
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 400.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = "QUICK PICK ${wowClass.displayName.uppercase()} ABILITY (1-TAP)",
                    color = WowGold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    classTemplates.forEach { tpl ->
                        val active = label.equals(tpl.label, ignoreCase = true)
                        Surface(
                            onClick = {
                                label = tpl.label
                                selectedGlyph = tpl.glyph
                                selectedSchool = tpl.school
                                selectedCooldown = tpl.cooldownSeconds
                            },
                            shape = RoundedCornerShape(8.dp),
                            color = if (active) tpl.school.topColor else Color(0xFF0E1624),
                            border = BorderStroke(1.dp, if (active) WowGold else tpl.school.accentColor.copy(alpha = 0.45f)),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                SpellGlyphIcon(tpl.glyph, tpl.school.accentColor, Modifier.size(16.dp))
                                Text(tpl.label, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                            }
                        }
                    }
                }

                Text("WOW KEYBIND (MATCHES YOUR IN-GAME ACTION BAR)", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    SpellKey.entries.forEach { key ->
                        DeckChip(key.badge, selectedKey == key, Color(0xFF60A5FA)) { selectedKey = key }
                    }
                }

                Text("MODIFIER", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    SpellModifier.entries.forEach { mod ->
                        DeckChip(if (mod == SpellModifier.NONE) "None" else mod.name, selectedModifier == mod, WowGold) {
                            selectedModifier = mod
                        }
                    }
                }

                OutlinedTextField(
                    value = label,
                    onValueChange = { if (it.length <= 16) label = it },
                    label = { Text("Custom Spell Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )

                Text("SPELL SCHOOL COLOR", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SpellSchoolColor.entries.forEach { school ->
                        val active = selectedSchool == school
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(Brush.verticalGradient(listOf(school.accentColor, school.topColor)))
                                .border(if (active) 2.5.dp else 1.dp, if (active) Color.White else DeckBorderSubtle, CircleShape)
                                .clickable { selectedSchool = school },
                        )
                    }
                }

                Text("ICON EMBLEM", color = WowGold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SpellGlyph.entries.forEach { glyph ->
                        val active = selectedGlyph == glyph
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (active) selectedSchool.topColor else Color(0xFF0C121D))
                                .border(1.dp, if (active) WowGold else DeckBorderSubtle, RoundedCornerShape(8.dp))
                                .clickable { selectedGlyph = glyph }
                                .padding(4.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            SpellGlyphIcon(glyph, selectedSchool.accentColor, Modifier.fillMaxSize())
                        }
                    }
                }
            }
        },
        confirmButton = {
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
            ) {
                Text("SAVE SPELL", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("CANCEL", color = WowMuted) }
        },
    )
}

@Composable
fun TouchDeckSettingsDialog(
    config: TouchDeckConfig,
    onConfigChange: (TouchDeckConfig) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF131D2E),
        shape = RoundedCornerShape(16.dp),
        title = {
            Text("TOUCH DECK SETTINGS", color = WowGold, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        },
        text = {
            Column(
                modifier = Modifier
                    .heightIn(max = 440.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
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

                Text(
                    text = "Landscape Overlay Opacity: ${(config.overlayOpacity * 100).toInt()}%",
                    color = Color(0xFFE2E8F0),
                    fontSize = 11.sp,
                )
                Slider(
                    value = config.overlayOpacity,
                    onValueChange = { onConfigChange(config.copy(overlayOpacity = it)) },
                    valueRange = 0.35f..0.95f,
                    colors = SliderDefaults.colors(thumbColor = WowGold, activeTrackColor = WowBronze),
                )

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

                Text(
                    text = "Camera Orbit Sensitivity: ${"%.1f".format(config.cameraSensitivity)}x",
                    color = Color(0xFFE2E8F0),
                    fontSize = 11.sp,
                )
                Slider(
                    value = config.cameraSensitivity,
                    onValueChange = { onConfigChange(config.copy(cameraSensitivity = it)) },
                    valueRange = 0.6f..3.2f,
                    colors = SliderDefaults.colors(thumbColor = WowGold, activeTrackColor = WowBronze),
                )

                OutlinedButton(
                    onClick = { onConfigChange(config.resetCurrentClass()) },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 8.dp),
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = WowGold, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Reset ${config.selectedClass.displayName} Spells to Default", color = WowGold, fontSize = 11.sp)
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
