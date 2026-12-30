package app.gamenative.ui.screen.wow.touch

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import kotlinx.serialization.Serializable
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * User-selectable layout mode for universal Android phones, tablets, and foldables.
 */
@Serializable
enum class TouchLayoutMode(val label: String, val shortLabel: String) {
    AUTO("Auto (Smart Phone + Fold)", "AUTO"),
    SPLIT_TOP_BOTTOM("Split (Top Display / Bottom Spells)", "SPLIT"),
    LANDSCAPE_OVERLAY("Overlay (Fullscreen + Floating Spells)", "OVERLAY"),
    FULLSCREEN_CLEAN("Clean Fullscreen (Controller / KB)", "CLEAN"),
}

/**
 * Resolved runtime presentation layout after inspecting screen aspect ratio and hardware hinges.
 */
enum class ResolvedTouchPresentation {
    SPLIT_TOP_BOTTOM,
    LANDSCAPE_OVERLAY,
    FULLSCREEN_CLEAN,
}

/**
 * Hardware hinge / fold state reported by Jetpack WindowManager on foldables
 * (Samsung Galaxy Z Fold, Pixel Fold, OnePlus Open, etc.). On standard slab phones
 * [hasHorizontalHinge] is always false.
 */
data class DevicePostureState(
    val hasHorizontalHinge: Boolean = false,
    val isHalfOpened: Boolean = false,
    val hingeTopPx: Int = 0,
    val hingeBottomPx: Int = 0,
) {
    val hingeHeightPx: Int
        get() = (hingeBottomPx - hingeTopPx).coerceAtLeast(0)

    val isTabletopFlexMode: Boolean
        get() = hasHorizontalHinge && isHalfOpened
}

/**
 * Resolved vertical pixel split when [ResolvedTouchPresentation.SPLIT_TOP_BOTTOM] is active.
 */
data class SplitDisplayLayout(
    val topCutoutSpacerPx: Int,
    val topDisplayHeightPx: Int,
    val dividerHeightPx: Int,
    val bottomDeckHeightPx: Int,
    val alignedToHardwareHinge: Boolean,
)

/**
 * Resolves the best universal presentation mode for any Android device:
 * - Horizontal hardware hinge (Fold Flex Mode) -> SPLIT_TOP_BOTTOM snapped to crease
 * - Tall bar phone in landscape (width > height * 1.35 and no horizontal hinge) -> LANDSCAPE_OVERLAY
 * - Portrait bar phone or near-square unfolded foldable/tablet -> SPLIT_TOP_BOTTOM
 */
fun resolveTouchPresentation(
    mode: TouchLayoutMode,
    windowWidthPx: Int,
    windowHeightPx: Int,
    posture: DevicePostureState,
    forceVerticalSplit: Boolean = false,
): ResolvedTouchPresentation = when {
    forceVerticalSplit && mode != TouchLayoutMode.FULLSCREEN_CLEAN ->
        ResolvedTouchPresentation.SPLIT_TOP_BOTTOM
    mode == TouchLayoutMode.SPLIT_TOP_BOTTOM -> ResolvedTouchPresentation.SPLIT_TOP_BOTTOM
    mode == TouchLayoutMode.LANDSCAPE_OVERLAY -> ResolvedTouchPresentation.LANDSCAPE_OVERLAY
    mode == TouchLayoutMode.FULLSCREEN_CLEAN -> ResolvedTouchPresentation.FULLSCREEN_CLEAN
    else -> when {
        posture.hasHorizontalHinge -> ResolvedTouchPresentation.SPLIT_TOP_BOTTOM
        windowWidthPx > 0 && windowHeightPx > 0 && windowWidthPx > windowHeightPx * 1.35f ->
            ResolvedTouchPresentation.LANDSCAPE_OVERLAY
        else -> ResolvedTouchPresentation.SPLIT_TOP_BOTTOM
    }
}

/**
 * Computes exact vertical bounds for the top WoW display, control divider bar, and bottom spell deck.
 *
 * - On foldables in horizontal Flex Mode, snaps cleanly above and below the physical hinge.
 * - On tall portrait bar phones (20:9 / 21:9, e.g. Galaxy S24/S25, OnePlus, RedMagic, Poco),
 *   respects [topCutoutInsetPx] (camera punch-hole) and optionally fits the top display cleanly
 *   to 16:9 widescreen so there are no wasted black bands above/below the game and maximum room
 *   for thumb controls underneath.
 * - On near-square foldables/tablets, honors [preferredTopRatio] (default 50/50).
 */
fun computeSplitDisplayLayout(
    totalWidthPx: Int,
    totalHeightPx: Int,
    topCutoutInsetPx: Int,
    minDividerHeightPx: Int,
    preferredTopRatio: Float,
    fitPortraitTo16By9: Boolean,
    posture: DevicePostureState,
): SplitDisplayLayout {
    if (totalHeightPx <= 0) {
        return SplitDisplayLayout(0, 0, 0, 0, alignedToHardwareHinge = false)
    }

    val safeMinDivider = minDividerHeightPx.coerceIn(0, totalHeightPx / 4)
    val safeCutout = topCutoutInsetPx.coerceIn(0, totalHeightPx / 8)
    val clampedRatio = preferredTopRatio.coerceIn(0.36f, 0.62f)

    if (posture.hasHorizontalHinge && posture.hingeTopPx > 0 && posture.hingeBottomPx < totalHeightPx) {
        val hingeCenter = (posture.hingeTopPx + posture.hingeBottomPx) / 2
        val dividerHeight = maxOf(posture.hingeHeightPx, safeMinDivider)
        val topHeight = (hingeCenter - dividerHeight / 2)
            .coerceIn(totalHeightPx / 4, totalHeightPx - dividerHeight - totalHeightPx / 4)
        val bottomHeight = (totalHeightPx - topHeight - dividerHeight).coerceAtLeast(0)
        return SplitDisplayLayout(
            topCutoutSpacerPx = 0,
            topDisplayHeightPx = topHeight,
            dividerHeightPx = dividerHeight,
            bottomDeckHeightPx = bottomHeight,
            alignedToHardwareHinge = true,
        )
    }

    val usableHeight = (totalHeightPx - safeCutout - safeMinDivider).coerceAtLeast(0)
    val isTallPortraitPhone = totalWidthPx > 0 && totalHeightPx > totalWidthPx * 1.35f

    val topHeight = if (isTallPortraitPhone && fitPortraitTo16By9) {
        // Exact 16:9 display width-to-height on tall portrait phones (e.g. 1080x608 on 1080x2400)
        val sixteenByNineHeight = (totalWidthPx * 9f / 16f).roundToInt()
        sixteenByNineHeight.coerceIn((usableHeight * 0.30f).roundToInt(), (usableHeight * 0.56f).roundToInt())
    } else {
        (usableHeight * clampedRatio).roundToInt().coerceIn(0, usableHeight)
    }

    val bottomHeight = (usableHeight - topHeight).coerceAtLeast(0)
    return SplitDisplayLayout(
        topCutoutSpacerPx = if (isTallPortraitPhone) safeCutout else 0,
        topDisplayHeightPx = topHeight,
        dividerHeightPx = safeMinDivider,
        bottomDeckHeightPx = bottomHeight,
        alignedToHardwareHinge = false,
    )
}

/**
 * Reshapes the GPU's 16:9 pixel budget (e.g. 1280x720 on Adreno 8xx, 1600x900 on Adreno 750,
 * 1920x1080 on Adreno 740) to match the active presentation surface on any Android phone:
 *
 * - Tall portrait bar phone in Split Mode (1080x2400): exact 16:9 (1280x720) -> zero bars!
 * - Bar phone in Landscape Overlay Mode (2400x1080): exact 20:9 (1430x644 at 720p) -> edge-to-edge!
 * - Foldable inner portrait (1968x2184): ~1.80:1 (1290x716) -> edge-to-edge top half!
 * - Foldable Flex Mode (2184x1968 or preferFlexWide): ~2.22:1 (1430x644) -> edge-to-edge lid!
 */
fun fitUniversalScreenSize(
    baseSize: String,
    windowWidth: Int,
    windowHeight: Int,
    mode: TouchLayoutMode = TouchLayoutMode.AUTO,
    topRatio: Float = 0.50f,
    fitPortraitTo16By9: Boolean = true,
    forceFlexWide: Boolean = false,
    forceVerticalSplit: Boolean = false,
): String {
    if (windowWidth <= 0 || windowHeight <= 0) return baseSize
    val parts = baseSize.lowercase().split("x")
    if (parts.size != 2) return baseSize
    val baseWidth = parts[0].trim().toIntOrNull() ?: return baseSize
    val baseHeight = parts[1].trim().toIntOrNull() ?: return baseSize
    if (baseWidth <= 0 || baseHeight <= 0) return baseSize

    val effectiveWidth = if (forceVerticalSplit) minOf(windowWidth, windowHeight) else windowWidth
    val effectiveHeight = if (forceVerticalSplit) maxOf(windowWidth, windowHeight) else windowHeight
    val isTallPortraitPhone = effectiveHeight > effectiveWidth * 1.35f
    val isWideLandscapePhone = effectiveWidth > effectiveHeight * 1.35f

    val targetAspect = when {
        forceVerticalSplit && isTallPortraitPhone && fitPortraitTo16By9 -> 16f / 9f
        forceVerticalSplit -> {
            val topHeight = (effectiveHeight * topRatio.coerceIn(0.36f, 0.62f)).coerceAtLeast(1f)
            (effectiveWidth.toFloat() / topHeight).coerceIn(1.50f, 2.35f)
        }
        forceFlexWide -> 2.22f
        mode == TouchLayoutMode.LANDSCAPE_OVERLAY ||
            mode == TouchLayoutMode.FULLSCREEN_CLEAN ||
            (mode == TouchLayoutMode.AUTO && isWideLandscapePhone) -> {
            (maxOf(windowWidth, windowHeight).toFloat() / minOf(windowWidth, windowHeight).toFloat())
                .coerceIn(1.33f, 2.35f)
        }
        isTallPortraitPhone && fitPortraitTo16By9 -> 16f / 9f
        else -> {
            val topHeight = (effectiveHeight * topRatio.coerceIn(0.36f, 0.62f)).coerceAtLeast(1f)
            (effectiveWidth.toFloat() / topHeight).coerceIn(1.50f, 2.35f)
        }
    }

    val pixelBudget = baseWidth.toFloat() * baseHeight.toFloat()
    val renderHeight = sqrt(pixelBudget / targetAspect)
    val renderWidth = renderHeight * targetAspect

    val evenWidth = ((renderWidth / 2f).roundToInt() * 2).coerceAtLeast(640)
    val evenHeight = ((renderHeight / 2f).roundToInt() * 2).coerceAtLeast(360)
    return "${evenWidth}x$evenHeight"
}

@Composable
fun rememberDevicePostureState(activity: Activity?): DevicePostureState {
    var posture by remember { mutableStateOf(DevicePostureState()) }

    LaunchedEffect(activity) {
        if (activity == null) return@LaunchedEffect
        WindowInfoTracker.getOrCreate(activity)
            .windowLayoutInfo(activity)
            .collect { layoutInfo ->
                val horizontalFold = layoutInfo.displayFeatures
                    .filterIsInstance<FoldingFeature>()
                    .firstOrNull { it.orientation == FoldingFeature.Orientation.HORIZONTAL }

                posture = if (horizontalFold != null) {
                    DevicePostureState(
                        hasHorizontalHinge = true,
                        isHalfOpened = horizontalFold.state == FoldingFeature.State.HALF_OPENED,
                        hingeTopPx = horizontalFold.bounds.top,
                        hingeBottomPx = horizontalFold.bounds.bottom,
                    )
                } else {
                    DevicePostureState()
                }
            }
    }

    return posture
}

/**
 * Pure dp placement for a single circular medallion inside the slabphone Mobile Thumb-Arc deck.
 * [tier] 0 = Hero primary attack (Slot 1), 1 = Inner core rotation (Slots 2-5), 2 = Outer arc (Slots 6-=).
 */
data class MobileArcSlotPlacement(
    val slotIndex: Int,
    val centerXDp: Float,
    val centerYDp: Float,
    val diameterDp: Float,
    val tier: Int,
)

const val MOBILE_ARC_BASE_WIDTH_DP = 240f
const val MOBILE_ARC_BASE_HEIGHT_DP = 232f

/**
 * Computes mathematically non-overlapping concentric circular placements for up to 12 spell slots
 * arranged in a right-thumb (or mirrored left-thumb) MOBA / ARPG radial arc.
 */
fun computeMobileArcSlotPlacements(
    slotCount: Int = 12,
    uiScale: Float = 1f,
    mirrorHorizontal: Boolean = false,
): List<MobileArcSlotPlacement> {
    if (slotCount <= 0) return emptyList()
    val scale = uiScale.coerceIn(0.60f, 1.25f)
    val heroX = 178f
    val heroY = 166f
    val innerAnglesDeg = floatArrayOf(196f, 158.7f, 121.3f, 84f)
    val outerAnglesDeg = floatArrayOf(196f, 176f, 156f, 136f, 116f, 96f, 76f)

    fun polar(radius: Float, angleDeg: Float): Pair<Float, Float> {
        val rad = angleDeg.toDouble() * PI / 180.0
        return (heroX + radius * cos(rad).toFloat()) to (heroY - radius * sin(rad).toFloat())
    }

    val raw = ArrayList<MobileArcSlotPlacement>(slotCount)
    for (idx in 0 until slotCount.coerceAtMost(12)) {
        val (bx, by, bd, tier) = when {
            idx == 0 -> Quad(heroX, heroY, 74f, 0)
            idx in 1..4 -> {
                val (x, y) = polar(80f, innerAnglesDeg[idx - 1])
                Quad(x, y, 46f, 1)
            }
            else -> {
                val (x, y) = polar(136f, outerAnglesDeg[idx - 5])
                Quad(x, y, 40f, 2)
            }
        }
        val finalX = if (mirrorHorizontal) MOBILE_ARC_BASE_WIDTH_DP - bx else bx
        raw.add(
            MobileArcSlotPlacement(
                slotIndex = idx,
                centerXDp = finalX * scale,
                centerYDp = by * scale,
                diameterDp = bd * scale,
                tier = tier,
            ),
        )
    }
    return raw
}

private data class Quad(val x: Float, val y: Float, val d: Float, val tier: Int)
