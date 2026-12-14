package app.gamenative.ui.screen.wow.touch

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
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
import kotlinx.coroutines.delay

private val FishBgTop = Color(0xFF07131E)
private val FishBgBottom = Color(0xFF040910)
private val FishCardSurface = Color(0xFF0E1B2A)
private val FishBorderSubtle = Color(0xFF1F3852)
private val FishAqua = Color(0xFF38BDF8)
private val FishEmerald = Color(0xFF34D399)
private val FishAmber = Color(0xFFFBBF24)
private val FishCrimson = Color(0xFFF87171)

// Classic / WoW Forever Fishing channels for 30.0 seconds (plus ~350ms server cast-start latency).
private const val WOW_FISHING_CHANNEL_MS = 30_000L
private const val WOW_FISHING_CAST_START_DELAY_MS = 350L

/**
 * Ergonomic one-thumb Fishing Deck for Portrait Split phones and Foldable Flex Mode.
 *
 * Pairs directly with the bundled `WoWForeverFishing` Lua add-on:
 * - Giant primary orb sends `F9` (Smart Cast / Reel via Soft-Target Interact)
 * - Quick utility strip triggers Auto-Lure (`Shift+F9`), Pole Swap (`Shift+F10`),
 *   Splash Audio Boost (`F12`), Auto-Loot (`Shift+F11`), explicit Recast (`F10`),
 *   explicit Reel (`F11`), Bags (`B`), and 1-tap instant exit back to Combat Deck.
 */
@Composable
fun SplitBottomFishingDeck(
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    onExitFishingMode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var lineOut by remember { mutableStateOf(false) }
    var castStartedMs by remember { mutableLongStateOf(0L) }
    var castRemainingFraction by remember { mutableFloatStateOf(0f) }
    var castRemainingSeconds by remember { mutableIntStateOf(0) }
    var sessionReels by remember { mutableIntStateOf(0) }
    var audioBoostOn by remember { mutableStateOf(false) }
    var autoLootOn by remember { mutableStateOf(true) }

    LaunchedEffect(lineOut, castStartedMs) {
        if (!lineOut) {
            castRemainingFraction = 0f
            castRemainingSeconds = 0
            return@LaunchedEffect
        }
        while (lineOut) {
            val elapsedAfterStart =
                (System.currentTimeMillis() - castStartedMs - WOW_FISHING_CAST_START_DELAY_MS).coerceAtLeast(0L)
            val remaining = (WOW_FISHING_CHANNEL_MS - elapsedAfterStart).coerceAtLeast(0L)
            castRemainingFraction = remaining.toFloat() / WOW_FISHING_CHANNEL_MS.toFloat()
            castRemainingSeconds = ((remaining + 999L) / 1000L).toInt()
            if (remaining <= 0L) {
                lineOut = false
                break
            }
            delay(100L)
        }
    }

    val handleSmartCastOrReelTap: () -> Unit = {
        if (!lineOut) {
            lineOut = true
            castStartedMs = System.currentTimeMillis()
        } else {
            lineOut = false
            sessionReels++
        }
    }
    val handleExplicitRecast: () -> Unit = {
        lineOut = true
        castStartedMs = System.currentTimeMillis()
    }
    val handleExplicitReel: () -> Unit = {
        if (lineOut) sessionReels++
        lineOut = false
    }

    BoxWithConstraints(
        modifier = modifier
            .background(Brush.verticalGradient(listOf(FishBgTop, FishBgBottom)))
            .padding(horizontal = 8.dp, vertical = 6.dp),
    ) {
        val isCompactPortrait = maxWidth < 560.dp
        val useOneHandVerticalLayout = isCompactPortrait && maxHeight >= 340.dp

        val movePadCard: @Composable (Modifier) -> Unit = { cardMod ->
            Column(
                modifier = cardMod
                    .clip(RoundedCornerShape(12.dp))
                    .background(FishCardSurface.copy(alpha = 0.92f))
                    .border(BorderStroke(1.dp, FishBorderSubtle), RoundedCornerShape(12.dp))
                    .padding(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "STEP / TURN",
                    color = WowMuted,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.7.sp,
                )
                VirtualMoveJoystick(
                    strafeMode = config.strafeMode,
                    controller = controller,
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    onMoveStarted = { lineOut = false },
                )
            }
        }

        val moveAndCamBlock: @Composable (Modifier) -> Unit = { blockMod ->
            Row(
                modifier = blockMod,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                movePadCard(Modifier.weight(1f).fillMaxHeight())
                CameraAndMouseCluster(
                    sensitivity = config.cameraSensitivity,
                    hapticEnabled = config.hapticFeedback,
                    controller = controller,
                    modifier = Modifier
                        .width(if (isCompactPortrait) 78.dp else 94.dp)
                        .fillMaxHeight(),
                )
            }
        }

        val heroCastReelBlock: @Composable (Modifier, Boolean) -> Unit = { blockMod, oneHandHero ->
            GiantCastReelOrb(
                lineOut = lineOut,
                remainingFraction = castRemainingFraction,
                remainingSeconds = castRemainingSeconds,
                sessionReels = sessionReels,
                hapticEnabled = config.hapticFeedback,
                controller = controller,
                onTapCompleted = handleSmartCastOrReelTap,
                onResetCount = { sessionReels = 0 },
                oneHandHero = oneHandHero,
                portraitLocked = config.verticalFishingMode,
                modifier = blockMod,
            )
        }

        val utilityGrid: @Composable (Modifier) -> Unit = { gridMod ->
            Column(
                modifier = gridMod,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    FishingActionTile(
                        title = "LURE",
                        subLabel = "Best Bait",
                        keyBadge = "S-F9",
                        accent = FishEmerald,
                        highlighted = false,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.APPLY_LURE,
                        controller = controller,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    FishingActionTile(
                        title = "POLE",
                        subLabel = "Swap Wpn",
                        keyBadge = "S-F10",
                        accent = WowGold,
                        highlighted = false,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.SWAP_POLE,
                        controller = controller,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    FishingActionTile(
                        title = if (audioBoostOn) "SFX MAX" else "SPLASH",
                        subLabel = "Audio Boost",
                        keyBadge = "F12",
                        accent = FishAmber,
                        highlighted = audioBoostOn,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.SPLASH_AUDIO,
                        controller = controller,
                        onAfterTap = { audioBoostOn = !audioBoostOn },
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    FishingActionTile(
                        title = if (autoLootOn) "LOOT ON" else "LOOT",
                        subLabel = "Auto-Loot",
                        keyBadge = "S-F11",
                        accent = FishAqua,
                        highlighted = autoLootOn,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.TOGGLE_AUTOLOOT,
                        controller = controller,
                        onAfterTap = { autoLootOn = !autoLootOn },
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    FishingActionTile(
                        title = "RECAST",
                        subLabel = "Cast Line",
                        keyBadge = "F10",
                        accent = FishAqua,
                        highlighted = false,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.CAST_ONLY,
                        controller = controller,
                        onAfterTap = handleExplicitRecast,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    FishingActionTile(
                        title = "REEL",
                        subLabel = "Bobber",
                        keyBadge = "F11",
                        accent = FishEmerald,
                        highlighted = lineOut,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.REEL_ONLY,
                        controller = controller,
                        onAfterTap = handleExplicitReel,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    FishingActionTile(
                        title = "BAGS",
                        subLabel = "Check Fish",
                        keyBadge = "B",
                        accent = WowGold,
                        highlighted = false,
                        hapticEnabled = config.hapticFeedback,
                        slot = FishingDeckActions.OPEN_BAGS,
                        controller = controller,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    )
                    Surface(
                        onClick = onExitFishingMode,
                        shape = RoundedCornerShape(10.dp),
                        color = FishCrimson.copy(alpha = 0.22f),
                        border = BorderStroke(1.5.dp, FishCrimson.copy(alpha = 0.8f)),
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = "COMBAT",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1,
                            )
                            Text(
                                text = "Exit Fish",
                                color = FishCrimson,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }

        if (useOneHandVerticalLayout) {
            // Dedicated One-Handed Vertical Fishing layout:
            // Top utility strip -> crisp square Step/Cam row -> full-width bottom thumb Cast/Reel hero zone.
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                utilityGrid(Modifier.fillMaxWidth().height(100.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().height(138.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (config.swapHands) {
                        CameraAndMouseCluster(
                            sensitivity = config.cameraSensitivity,
                            hapticEnabled = config.hapticFeedback,
                            controller = controller,
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                        )
                        movePadCard(Modifier.weight(1f).fillMaxHeight())
                    } else {
                        movePadCard(Modifier.weight(1f).fillMaxHeight())
                        CameraAndMouseCluster(
                            sensitivity = config.cameraSensitivity,
                            hapticEnabled = config.hapticFeedback,
                            controller = controller,
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                        )
                    }
                }
                heroCastReelBlock(Modifier.fillMaxWidth().weight(1f), true)
            }
        } else if (isCompactPortrait) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                utilityGrid(Modifier.fillMaxWidth().height(104.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    if (config.swapHands) {
                        heroCastReelBlock(Modifier.weight(1.12f).fillMaxHeight(), false)
                        moveAndCamBlock(Modifier.weight(0.95f).fillMaxHeight())
                    } else {
                        moveAndCamBlock(Modifier.weight(0.95f).fillMaxHeight())
                        heroCastReelBlock(Modifier.weight(1.12f).fillMaxHeight(), false)
                    }
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (config.swapHands) {
                    heroCastReelBlock(Modifier.width(196.dp).fillMaxHeight(), false)
                    utilityGrid(Modifier.weight(1f).fillMaxHeight())
                    moveAndCamBlock(Modifier.width(214.dp).fillMaxHeight())
                } else {
                    moveAndCamBlock(Modifier.width(214.dp).fillMaxHeight())
                    utilityGrid(Modifier.weight(1f).fillMaxHeight())
                    heroCastReelBlock(Modifier.width(196.dp).fillMaxHeight(), false)
                }
            }
        }
    }
}

/**
 * Translucent floating Fishing Overlay for Landscape bar phones — keeps the entire center
 * water & bobber unobstructed while anchoring a giant thumb Cast/Reel orb and quick tools to the edges.
 */
@Composable
fun BoxScope.LandscapeOverlayFishingDeck(
    config: TouchDeckConfig,
    controller: TouchX11Controller,
    directTouchMode: Boolean,
    displayZoom: Float,
    lastInputFeedback: String?,
    onCycleZoom: () -> Unit,
    onToggleTouchMode: () -> Unit,
    onToggleVerticalFishing: () -> Unit,
    onExitFishingMode: () -> Unit,
    onShowKeyboard: () -> Unit,
    onOpenDeckSettings: () -> Unit,
    onHideOverlay: () -> Unit,
    onOpenQuickMenu: () -> Unit,
) {
    val alpha = config.overlayOpacity.coerceIn(0.35f, 0.95f)
    var lineOut by remember { mutableStateOf(false) }
    var castStartedMs by remember { mutableLongStateOf(0L) }
    var castRemainingFraction by remember { mutableFloatStateOf(0f) }
    var castRemainingSeconds by remember { mutableIntStateOf(0) }
    var sessionReels by remember { mutableIntStateOf(0) }
    var audioBoostOn by remember { mutableStateOf(false) }

    LaunchedEffect(lineOut, castStartedMs) {
        if (!lineOut) {
            castRemainingFraction = 0f
            castRemainingSeconds = 0
            return@LaunchedEffect
        }
        while (lineOut) {
            val elapsedAfterStart =
                (System.currentTimeMillis() - castStartedMs - WOW_FISHING_CAST_START_DELAY_MS).coerceAtLeast(0L)
            val remaining = (WOW_FISHING_CHANNEL_MS - elapsedAfterStart).coerceAtLeast(0L)
            castRemainingFraction = remaining.toFloat() / WOW_FISHING_CHANNEL_MS.toFloat()
            castRemainingSeconds = ((remaining + 999L) / 1000L).toInt()
            if (remaining <= 0L) {
                lineOut = false
                break
            }
            delay(100L)
        }
    }

    // TopCenter floating Fishing Utility Bar
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = FishBgTop.copy(alpha = (alpha * 0.9f).coerceAtMost(0.92f)),
        border = BorderStroke(1.dp, FishAqua.copy(alpha = 0.65f)),
        modifier = Modifier
            .align(Alignment.TopCenter)
            .displayCutoutPadding()
            .padding(top = 6.dp, start = 12.dp, end = 12.dp),
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Surface(
                shape = RoundedCornerShape(7.dp),
                color = FishAqua.copy(alpha = 0.22f),
                border = BorderStroke(1.dp, FishAqua),
            ) {
                Text(
                    text = "FISHING",
                    color = FishAqua,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                )
            }
            DeckChip(
                label = "VERT",
                active = config.verticalFishingMode,
                activeColor = FishAqua,
                onClick = onToggleVerticalFishing,
            )
            DeckChip(
                label = when {
                    displayZoom >= 3.0f -> "3.5x"
                    displayZoom > 1.05f -> "2.5x"
                    else -> "ZOOM"
                },
                active = displayZoom > 1.05f,
                activeColor = FishAmber,
                onClick = onCycleZoom,
            )
            DeckChip(
                label = if (directTouchMode) "TAP" else "PAD",
                active = directTouchMode,
                activeColor = Color(0xFF34D399),
                onClick = onToggleTouchMode,
            )
            FishingMiniTriggerChip("LURE", FishEmerald, false, config.hapticFeedback, FishingDeckActions.APPLY_LURE, controller)
            FishingMiniTriggerChip("POLE", WowGold, false, config.hapticFeedback, FishingDeckActions.SWAP_POLE, controller)
            FishingMiniTriggerChip(
                label = if (audioBoostOn) "SFX+" else "SFX",
                accent = FishAmber,
                active = audioBoostOn,
                hapticEnabled = config.hapticFeedback,
                slot = FishingDeckActions.SPLASH_AUDIO,
                controller = controller,
                onAfterTap = { audioBoostOn = !audioBoostOn },
            )
            FishingMiniTriggerChip("BAGS", WowGold, false, config.hapticFeedback, FishingDeckActions.OPEN_BAGS, controller)
            DeckChip("COMBAT", active = true, activeColor = FishCrimson, onClick = onExitFishingMode)
            if (!lastInputFeedback.isNullOrBlank()) {
                Text(
                    text = lastInputFeedback,
                    color = WowGold,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                )
            }
            BarIconButton(Icons.Default.Keyboard, "Keyboard", false, onShowKeyboard)
            BarIconButton(Icons.Default.Tune, "Deck Settings", false, onOpenDeckSettings)
            BarIconButton(Icons.Default.Fullscreen, "Hide Overlay", false, onHideOverlay)
            BarIconButton(Icons.Default.Menu, "Quick Menu", false, onOpenQuickMenu)
        }
    }

    val moveAlign = if (config.swapHands) Alignment.BottomEnd else Alignment.BottomStart
    val castAlign = if (config.swapHands) Alignment.BottomStart else Alignment.BottomEnd

    // Bottom corner: compact step/camera helpers
    Row(
        modifier = Modifier
            .align(moveAlign)
            .displayCutoutPadding()
            .padding(10.dp)
            .alpha(alpha),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(FishCardSurface.copy(alpha = 0.84f))
                .border(BorderStroke(1.dp, FishBorderSubtle), RoundedCornerShape(14.dp))
                .padding(4.dp),
        ) {
            VirtualMoveJoystick(
                strafeMode = config.strafeMode,
                controller = controller,
                modifier = Modifier.fillMaxSize(),
                onMoveStarted = { lineOut = false },
            )
        }
        CameraAndMouseCluster(
            sensitivity = config.cameraSensitivity,
            hapticEnabled = config.hapticFeedback,
            controller = controller,
            modifier = Modifier.width(74.dp).height(112.dp),
        )
    }

    // Dominant thumb corner: Giant floating Cast / Reel orb + quick Recast / Reel pills
    Column(
        modifier = Modifier
            .align(castAlign)
            .displayCutoutPadding()
            .padding(10.dp)
            .alpha(alpha),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FishingMiniTriggerChip(
                label = "RECAST",
                accent = FishAqua,
                active = false,
                hapticEnabled = config.hapticFeedback,
                slot = FishingDeckActions.CAST_ONLY,
                controller = controller,
                onAfterTap = {
                    lineOut = true
                    castStartedMs = System.currentTimeMillis()
                },
            )
            FishingMiniTriggerChip(
                label = "REEL",
                accent = FishEmerald,
                active = lineOut,
                hapticEnabled = config.hapticFeedback,
                slot = FishingDeckActions.REEL_ONLY,
                controller = controller,
                onAfterTap = {
                    if (lineOut) sessionReels++
                    lineOut = false
                },
            )
        }
        GiantCastReelOrb(
            lineOut = lineOut,
            remainingFraction = castRemainingFraction,
            remainingSeconds = castRemainingSeconds,
            sessionReels = sessionReels,
            hapticEnabled = config.hapticFeedback,
            controller = controller,
            onTapCompleted = {
                if (!lineOut) {
                    lineOut = true
                    castStartedMs = System.currentTimeMillis()
                } else {
                    lineOut = false
                    sessionReels++
                }
            },
            onResetCount = { sessionReels = 0 },
            compactOrbSize = 136.dp,
            modifier = Modifier.size(144.dp),
        )
    }
}

@Composable
private fun GiantCastReelOrb(
    lineOut: Boolean,
    remainingFraction: Float,
    remainingSeconds: Int,
    sessionReels: Int,
    hapticEnabled: Boolean,
    controller: TouchX11Controller,
    onTapCompleted: () -> Unit,
    onResetCount: () -> Unit,
    modifier: Modifier = Modifier,
    compactOrbSize: Dp? = null,
    oneHandHero: Boolean = false,
    portraitLocked: Boolean = false,
) {
    val haptic = LocalHapticFeedback.current
    val latestOnTapCompleted by rememberUpdatedState(onTapCompleted)
    val latestHapticEnabled by rememberUpdatedState(hapticEnabled)
    var pressed by remember { mutableStateOf(false) }
    val primaryAccent = if (lineOut) FishEmerald else FishAqua
    val ringColor = if (lineOut && remainingSeconds <= 5) FishAmber else primaryAccent
    val ringStrokeWidth = if (oneHandHero) 6.dp else 5.dp

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    if (lineOut) {
                        listOf(Color(0xFF0A2E2B), Color(0xFF051518))
                    } else {
                        listOf(Color(0xFF0C223A), Color(0xFF06111E))
                    },
                ),
            )
            .border(
                BorderStroke(
                    width = if (pressed || lineOut) 2.dp else 1.5.dp,
                    color = if (pressed) Color.White else if (lineOut) FishEmerald else WowGold.copy(alpha = 0.78f),
                ),
                RoundedCornerShape(16.dp),
            )
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = true)
                    pressed = true
                    if (latestHapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    controller.pressSpellSlot(FishingDeckActions.CAST_OR_REEL)
                    try {
                        waitForUpOrCancellation()
                    } finally {
                        pressed = false
                        controller.releaseSpellSlot(FishingDeckActions.CAST_OR_REEL.id)
                        latestOnTapCompleted()
                    }
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        // Countdown / readiness circular ring
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (compactOrbSize != null) 8.dp else if (oneHandHero) 14.dp else 12.dp),
        ) {
            val d = minOf(size.width, size.height)
            val topLeft = Offset((size.width - d) / 2f, (size.height - d) / 2f)
            val ringSize = Size(d, d)
            drawArc(
                color = Color.White.copy(alpha = 0.12f),
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = ringSize,
                style = Stroke(width = ringStrokeWidth.toPx(), cap = StrokeCap.Round),
            )
            val sweep = if (lineOut) 360f * remainingFraction.coerceIn(0f, 1f) else 360f
            drawArc(
                color = ringColor.copy(alpha = if (lineOut) 0.95f else 0.45f),
                startAngle = -90f,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = topLeft,
                size = ringSize,
                style = Stroke(width = ringStrokeWidth.toPx(), cap = StrokeCap.Round),
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(10.dp),
        ) {
            SpellGlyphIcon(
                glyph = SpellGlyph.FISH,
                accent = primaryAccent,
                modifier = Modifier.size(
                    when {
                        compactOrbSize != null -> 34.dp
                        oneHandHero -> 52.dp
                        else -> 44.dp
                    },
                ),
            )
            Spacer(modifier = Modifier.height(if (oneHandHero) 6.dp else 4.dp))
            Text(
                text = if (lineOut) "REEL IN!" else "CAST LINE",
                color = Color.White,
                fontSize = when {
                    compactOrbSize != null -> 13.sp
                    oneHandHero -> 19.sp
                    else -> 16.sp
                },
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.9.sp,
                textAlign = TextAlign.Center,
            )
            Text(
                text = when {
                    lineOut && oneHandHero -> "Tap Anywhere on Splash (${remainingSeconds}s)"
                    lineOut -> "Tap on Splash (${remainingSeconds}s)"
                    oneHandHero -> "One-Handed Tap Anywhere (F9)"
                    else -> "One-Tap Fish (F9)"
                },
                color = primaryAccent,
                fontSize = when {
                    compactOrbSize != null -> 9.sp
                    oneHandHero -> 11.sp
                    else -> 10.sp
                },
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        // Top-left status badge in dedicated one-handed vertical mode
        if (oneHandHero) {
            Surface(
                shape = CircleShape,
                color = Color(0xAA0A1624),
                border = BorderStroke(
                    1.dp,
                    if (portraitLocked) FishAqua.copy(alpha = 0.75f) else FishBorderSubtle,
                ),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp),
            ) {
                Text(
                    text = if (portraitLocked) "PORTRAIT LOCK" else "1-HAND VERTICAL",
                    color = if (portraitLocked) FishAqua else WowMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.6.sp,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
            }
        }

        // Session catch badge in top-right (tap to reset)
        if (sessionReels > 0 && compactOrbSize == null) {
            Surface(
                shape = CircleShape,
                color = Color(0xAA0A1624),
                border = BorderStroke(1.dp, WowGold.copy(alpha = 0.65f)),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(7.dp)
                    .clickable(onClick = onResetCount),
            ) {
                Text(
                    text = "🐟 $sessionReels",
                    color = WowGold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                )
            }
        }
    }
}

@Composable
private fun FishingActionTile(
    title: String,
    subLabel: String,
    keyBadge: String,
    accent: Color,
    highlighted: Boolean,
    hapticEnabled: Boolean,
    slot: SpellSlot,
    controller: TouchX11Controller,
    modifier: Modifier = Modifier,
    onAfterTap: (() -> Unit)? = null,
) {
    val haptic = LocalHapticFeedback.current
    val latestOnAfterTap by rememberUpdatedState(onAfterTap)
    var pressed by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (pressed || highlighted) {
                    accent.copy(alpha = if (pressed) 0.36f else 0.22f)
                } else {
                    FishCardSurface.copy(alpha = 0.94f)
                },
            )
            .border(
                BorderStroke(
                    width = if (pressed || highlighted) 1.5.dp else 1.dp,
                    color = if (pressed) Color.White else if (highlighted) accent else accent.copy(alpha = 0.5f),
                ),
                RoundedCornerShape(10.dp),
            )
            .pointerInput(slot.id) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    pressed = true
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.pressSpellSlot(slot)
                    try {
                        waitForUpOrCancellation()
                    } finally {
                        pressed = false
                        controller.releaseSpellSlot(slot.id)
                        latestOnAfterTap?.invoke()
                    }
                }
            }
            .padding(horizontal = 4.dp, vertical = 4.dp),
    ) {
        Text(
            text = keyBadge,
            color = accent.copy(alpha = 0.8f),
            fontSize = 7.5.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.TopEnd),
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subLabel,
                color = accent.copy(alpha = 0.9f),
                fontSize = 8.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun FishingMiniTriggerChip(
    label: String,
    accent: Color,
    active: Boolean,
    hapticEnabled: Boolean,
    slot: SpellSlot,
    controller: TouchX11Controller,
    onAfterTap: (() -> Unit)? = null,
) {
    val haptic = LocalHapticFeedback.current
    val latestOnAfterTap by rememberUpdatedState(onAfterTap)
    var pressed by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(7.dp))
            .background(
                if (pressed || active) accent.copy(alpha = if (pressed) 0.4f else 0.25f) else Color(0xFF121F30),
            )
            .border(
                BorderStroke(1.dp, if (pressed || active) accent else accent.copy(alpha = 0.55f)),
                RoundedCornerShape(7.dp),
            )
            .pointerInput(slot.id) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    pressed = true
                    if (hapticEnabled) haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    controller.pressSpellSlot(slot)
                    try {
                        waitForUpOrCancellation()
                    } finally {
                        pressed = false
                        controller.releaseSpellSlot(slot.id)
                        latestOnAfterTap?.invoke()
                    }
                }
            }
            .padding(horizontal = 7.dp, vertical = 4.dp),
    ) {
        Text(
            text = label,
            color = if (pressed || active) Color.White else accent,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
        )
    }
}
