package app.gamenative.ui.screen.wow.touch

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Draws crisp, Warcraft-inspired fantasy spell emblems inside each touch spell tile.
 */
@Composable
fun SpellGlyphIcon(
    glyph: SpellGlyph,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val s = minOf(w, h)
        val cx = w / 2f
        val cy = h / 2f
        val stroke = Stroke(width = (s * 0.085f).coerceAtLeast(2f), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val thinStroke = Stroke(width = (s * 0.055f).coerceAtLeast(1.5f), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val highlight = Color.White.copy(alpha = 0.92f)

        // Subtle aura glow behind every spell emblem
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.42f), Color.Transparent),
                center = Offset(cx, cy),
                radius = s * 0.48f,
            ),
            radius = s * 0.48f,
            center = Offset(cx, cy),
        )

        when (glyph) {
            SpellGlyph.SWORD -> drawSword(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.AXE -> drawAxe(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.SHIELD -> drawShield(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.BOW -> drawBow(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.DAGGER -> drawDagger(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.FIST -> drawFist(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.FIREBALL -> drawFireball(cx, cy, s, highlight, accent)
            SpellGlyph.FLAME -> drawFlame(cx, cy, s, highlight, accent)
            SpellGlyph.FROSTBOLT -> drawFrostbolt(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.ICE_BARRIER -> drawIceBarrier(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.LIGHTNING -> drawLightning(cx, cy, s, highlight, accent)
            SpellGlyph.ARCANE -> drawArcane(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.STAR -> drawStar(cx, cy, s * 0.36f, s * 0.15f, 5, highlight, accent)
            SpellGlyph.SHADOW_BOLT -> drawShadowBolt(cx, cy, s, highlight, accent)
            SpellGlyph.SKULL -> drawSkull(cx, cy, s, highlight, accent)
            SpellGlyph.DEMON_EYE -> drawEye(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.VENOM -> drawVenom(cx, cy, s, highlight, accent)
            SpellGlyph.HOLY_LIGHT -> drawHolyLight(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.HOLY_SHIELD -> {
                drawShield(cx, cy, s, highlight, accent, stroke)
                drawLine(highlight, Offset(cx, cy - s * 0.16f), Offset(cx, cy + s * 0.16f), s * 0.08f, StrokeCap.Round)
                drawLine(highlight, Offset(cx - s * 0.12f, cy - s * 0.02f), Offset(cx + s * 0.12f, cy - s * 0.02f), s * 0.08f, StrokeCap.Round)
            }
            SpellGlyph.HEAL_CROSS -> drawHealCross(cx, cy, s, highlight, accent)
            SpellGlyph.HEART -> drawHeart(cx, cy, s, highlight, accent)
            SpellGlyph.LEAF -> drawLeaf(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.MOON -> drawMoon(cx, cy, s, highlight, accent)
            SpellGlyph.PAW -> drawPaw(cx, cy, s, highlight, accent)
            SpellGlyph.TOTEM -> drawTotem(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.BOOT_SPRINT -> drawBoot(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.WING_BLINK -> drawWing(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.STEALTH -> drawStealth(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.TARGET -> drawTarget(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.POTION -> drawPotion(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.MOUNT -> drawMount(cx, cy, s, highlight, accent, stroke)
            SpellGlyph.SCROLL -> drawScroll(cx, cy, s, highlight, accent, thinStroke)
            SpellGlyph.FISH -> drawFishHook(cx, cy, s, highlight, accent, stroke, thinStroke)
        }
    }
}

private fun DrawScope.drawSword(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val blade = Path().apply {
        moveTo(cx + s * 0.34f, cy - s * 0.34f)
        lineTo(cx + s * 0.14f, cy - s * 0.24f)
        lineTo(cx - s * 0.16f, cy + s * 0.06f)
        lineTo(cx - s * 0.06f, cy + s * 0.16f)
        lineTo(cx + s * 0.24f, cy - s * 0.14f)
        close()
    }
    drawPath(blade, brush = Brush.linearGradient(listOf(hi, ac)))
    drawLine(hi, Offset(cx - s * 0.22f, cy - s * 0.02f), Offset(cx + s * 0.02f, cy + s * 0.22f), stroke.width, StrokeCap.Round)
    drawLine(ac, Offset(cx - s * 0.12f, cy + s * 0.12f), Offset(cx - s * 0.30f, cy + s * 0.30f), stroke.width, StrokeCap.Round)
    drawCircle(hi, s * 0.055f, Offset(cx - s * 0.32f, cy + s * 0.32f))
}

private fun DrawScope.drawAxe(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawLine(ac, Offset(cx - s * 0.28f, cy + s * 0.32f), Offset(cx + s * 0.24f, cy - s * 0.28f), stroke.width, StrokeCap.Round)
    val head = Path().apply {
        moveTo(cx + s * 0.04f, cy - s * 0.20f)
        quadraticTo(cx + s * 0.36f, cy - s * 0.34f, cx + s * 0.34f, cy + s * 0.04f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.02f, cx + s * 0.04f, cy - s * 0.06f)
        close()
    }
    drawPath(head, brush = Brush.linearGradient(listOf(hi, ac)))
}

private fun DrawScope.drawShield(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val shield = Path().apply {
        moveTo(cx, cy - s * 0.34f)
        lineTo(cx + s * 0.28f, cy - s * 0.22f)
        lineTo(cx + s * 0.24f, cy + s * 0.08f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.26f, cx, cy + s * 0.36f)
        quadraticTo(cx - s * 0.16f, cy + s * 0.26f, cx - s * 0.24f, cy + s * 0.08f)
        lineTo(cx - s * 0.28f, cy - s * 0.22f)
        close()
    }
    drawPath(shield, color = ac.copy(alpha = 0.45f))
    drawPath(shield, color = hi, style = stroke)
}

private fun DrawScope.drawBow(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val bow = Path().apply {
        moveTo(cx - s * 0.22f, cy - s * 0.30f)
        quadraticTo(cx + s * 0.26f, cy - s * 0.20f, cx + s * 0.24f, cy + s * 0.24f)
    }
    drawPath(bow, color = ac, style = stroke)
    drawLine(hi.copy(alpha = 0.7f), Offset(cx - s * 0.22f, cy - s * 0.30f), Offset(cx + s * 0.24f, cy + s * 0.24f), s * 0.04f)
    drawLine(hi, Offset(cx - s * 0.28f, cy + s * 0.28f), Offset(cx + s * 0.30f, cy - s * 0.30f), stroke.width * 0.85f, StrokeCap.Round)
    drawLine(hi, Offset(cx + s * 0.30f, cy - s * 0.30f), Offset(cx + s * 0.16f, cy - s * 0.28f), stroke.width * 0.75f, StrokeCap.Round)
    drawLine(hi, Offset(cx + s * 0.30f, cy - s * 0.30f), Offset(cx + s * 0.28f, cy - s * 0.16f), stroke.width * 0.75f, StrokeCap.Round)
}

private fun DrawScope.drawDagger(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val blade1 = Path().apply {
        moveTo(cx - s * 0.30f, cy - s * 0.30f)
        lineTo(cx + s * 0.14f, cy + s * 0.06f)
        lineTo(cx + s * 0.04f, cy + s * 0.16f)
        close()
    }
    val blade2 = Path().apply {
        moveTo(cx + s * 0.30f, cy - s * 0.30f)
        lineTo(cx - s * 0.04f, cy + s * 0.16f)
        lineTo(cx - s * 0.14f, cy + s * 0.06f)
        close()
    }
    drawPath(blade1, color = ac)
    drawPath(blade2, color = hi)
    drawLine(hi, Offset(cx + s * 0.10f, cy + s * 0.10f), Offset(cx + s * 0.26f, cy + s * 0.26f), stroke.width, StrokeCap.Round)
    drawLine(ac, Offset(cx - s * 0.10f, cy + s * 0.10f), Offset(cx - s * 0.26f, cy + s * 0.26f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawFist(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(
        color = ac.copy(alpha = 0.65f),
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.20f),
        size = Size(s * 0.48f, s * 0.42f),
        cornerRadius = CornerRadius(s * 0.12f, s * 0.12f),
    )
    drawRoundRect(
        color = hi,
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.20f),
        size = Size(s * 0.48f, s * 0.42f),
        cornerRadius = CornerRadius(s * 0.12f, s * 0.12f),
        style = stroke,
    )
    for (i in -1..1) {
        val x = cx + i * s * 0.12f
        drawLine(hi, Offset(x, cy - s * 0.20f), Offset(x, cy), stroke.width * 0.7f, StrokeCap.Round)
    }
}

private fun DrawScope.drawFireball(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val tail = Path().apply {
        moveTo(cx - s * 0.34f, cy + s * 0.32f)
        quadraticTo(cx - s * 0.24f, cy - s * 0.18f, cx + s * 0.16f, cy - s * 0.28f)
        quadraticTo(cx + s * 0.32f, cy - s * 0.04f, cx + s * 0.10f, cy + s * 0.20f)
        quadraticTo(cx - s * 0.12f, cy + s * 0.34f, cx - s * 0.34f, cy + s * 0.32f)
        close()
    }
    drawPath(tail, brush = Brush.radialGradient(listOf(hi, ac, Color(0xFFB81D00)), Offset(cx + s * 0.06f, cy - s * 0.06f), s * 0.45f))
    drawCircle(hi, s * 0.15f, Offset(cx + s * 0.08f, cy - s * 0.06f))
}

private fun DrawScope.drawFlame(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val outer = Path().apply {
        moveTo(cx, cy - s * 0.36f)
        quadraticTo(cx + s * 0.32f, cy - s * 0.06f, cx + s * 0.22f, cy + s * 0.24f)
        quadraticTo(cx, cy + s * 0.40f, cx - s * 0.22f, cy + s * 0.24f)
        quadraticTo(cx - s * 0.32f, cy - s * 0.06f, cx, cy - s * 0.36f)
        close()
    }
    val inner = Path().apply {
        moveTo(cx, cy - s * 0.10f)
        quadraticTo(cx + s * 0.14f, cy + s * 0.10f, cx + s * 0.10f, cy + s * 0.24f)
        quadraticTo(cx, cy + s * 0.32f, cx - s * 0.10f, cy + s * 0.24f)
        quadraticTo(cx - s * 0.14f, cy + s * 0.10f, cx, cy - s * 0.10f)
        close()
    }
    drawPath(outer, brush = Brush.verticalGradient(listOf(ac, Color(0xFFD93800))))
    drawPath(inner, color = hi)
}

private fun DrawScope.drawFrostbolt(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val r = s * 0.32f
    for (i in 0 until 3) {
        val angle = (i * 60.0) * PI / 180.0
        val dx = (cos(angle) * r).toFloat()
        val dy = (sin(angle) * r).toFloat()
        drawLine(ac, Offset(cx - dx, cy - dy), Offset(cx + dx, cy + dy), stroke.width, StrokeCap.Round)
    }
    drawCircle(hi, s * 0.11f, Offset(cx, cy))
}

private fun DrawScope.drawIceBarrier(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val hex = Path().apply {
        for (i in 0 until 6) {
            val angle = (i * 60.0 - 90.0) * PI / 180.0
            val x = cx + (cos(angle) * s * 0.32f).toFloat()
            val y = cy + (sin(angle) * s * 0.32f).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
    drawPath(hex, color = ac.copy(alpha = 0.35f))
    drawPath(hex, color = hi, style = stroke)
    drawCircle(ac, s * 0.12f, Offset(cx, cy))
}

private fun DrawScope.drawLightning(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val bolt = Path().apply {
        moveTo(cx + s * 0.08f, cy - s * 0.36f)
        lineTo(cx - s * 0.20f, cy + s * 0.02f)
        lineTo(cx - s * 0.02f, cy + s * 0.02f)
        lineTo(cx - s * 0.12f, cy + s * 0.36f)
        lineTo(cx + s * 0.22f, cy - s * 0.04f)
        lineTo(cx + s * 0.02f, cy - s * 0.04f)
        close()
    }
    drawPath(bolt, brush = Brush.verticalGradient(listOf(hi, ac)))
}

private fun DrawScope.drawArcane(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawCircle(ac, s * 0.30f, Offset(cx, cy), style = stroke)
    drawStar(cx, cy, s * 0.28f, s * 0.10f, 4, hi, ac)
}

private fun DrawScope.drawStar(
    cx: Float,
    cy: Float,
    outerR: Float,
    innerR: Float,
    points: Int,
    hi: Color,
    ac: Color,
) {
    val path = Path().apply {
        for (i in 0 until points * 2) {
            val r = if (i % 2 == 0) outerR else innerR
            val angle = (i * PI / points) - PI / 2.0
            val x = cx + (cos(angle) * r).toFloat()
            val y = cy + (sin(angle) * r).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
    drawPath(path, brush = Brush.radialGradient(listOf(hi, ac), Offset(cx, cy), outerR))
}

private fun DrawScope.drawShadowBolt(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawCircle(ac.copy(alpha = 0.7f), s * 0.24f, Offset(cx, cy))
    drawCircle(Color(0xFF1A0529), s * 0.14f, Offset(cx, cy))
    drawCircle(hi, s * 0.06f, Offset(cx - s * 0.05f, cy - s * 0.05f))
    val swirl = Path().apply {
        moveTo(cx - s * 0.32f, cy + s * 0.16f)
        quadraticTo(cx, cy - s * 0.38f, cx + s * 0.32f, cy - s * 0.12f)
    }
    drawPath(swirl, color = hi.copy(alpha = 0.85f), style = Stroke(s * 0.06f, cap = StrokeCap.Round))
}

private fun DrawScope.drawSkull(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawCircle(hi, s * 0.24f, Offset(cx, cy - s * 0.06f))
    drawRoundRect(
        color = hi,
        topLeft = Offset(cx - s * 0.14f, cy + s * 0.10f),
        size = Size(s * 0.28f, s * 0.18f),
        cornerRadius = CornerRadius(s * 0.06f, s * 0.06f),
    )
    val dark = Color(0xFF110D16)
    drawCircle(dark, s * 0.065f, Offset(cx - s * 0.09f, cy - s * 0.06f))
    drawCircle(dark, s * 0.065f, Offset(cx + s * 0.09f, cy - s * 0.06f))
    drawCircle(ac, s * 0.03f, Offset(cx - s * 0.09f, cy - s * 0.06f))
    drawCircle(ac, s * 0.03f, Offset(cx + s * 0.09f, cy - s * 0.06f))
    drawCircle(dark, s * 0.035f, Offset(cx, cy + s * 0.05f))
}

private fun DrawScope.drawEye(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val lid = Path().apply {
        moveTo(cx - s * 0.34f, cy)
        quadraticTo(cx, cy - s * 0.30f, cx + s * 0.34f, cy)
        quadraticTo(cx, cy + s * 0.30f, cx - s * 0.34f, cy)
        close()
    }
    drawPath(lid, color = ac.copy(alpha = 0.35f))
    drawPath(lid, color = hi, style = stroke)
    drawCircle(ac, s * 0.12f, Offset(cx, cy))
    drawCircle(Color(0xFF0A0A10), s * 0.055f, Offset(cx, cy))
}

private fun DrawScope.drawVenom(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val drop = Path().apply {
        moveTo(cx, cy - s * 0.34f)
        quadraticTo(cx + s * 0.28f, cy + s * 0.04f, cx + s * 0.20f, cy + s * 0.22f)
        quadraticTo(cx, cy + s * 0.38f, cx - s * 0.20f, cy + s * 0.22f)
        quadraticTo(cx - s * 0.28f, cy + s * 0.04f, cx, cy - s * 0.34f)
        close()
    }
    drawPath(drop, brush = Brush.verticalGradient(listOf(hi, ac)))
}

private fun DrawScope.drawHolyLight(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    for (i in 0 until 8) {
        val angle = (i * 45.0) * PI / 180.0
        val inner = s * 0.16f
        val outer = if (i % 2 == 0) s * 0.36f else s * 0.26f
        drawLine(
            color = ac,
            start = Offset(cx + (cos(angle) * inner).toFloat(), cy + (sin(angle) * inner).toFloat()),
            end = Offset(cx + (cos(angle) * outer).toFloat(), cy + (sin(angle) * outer).toFloat()),
            strokeWidth = stroke.width,
            cap = StrokeCap.Round,
        )
    }
    drawCircle(hi, s * 0.13f, Offset(cx, cy))
}

private fun DrawScope.drawHealCross(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val barW = s * 0.20f
    val barL = s * 0.62f
    drawRoundRect(ac, Offset(cx - barW / 2, cy - barL / 2), Size(barW, barL), CornerRadius(s * 0.06f, s * 0.06f))
    drawRoundRect(ac, Offset(cx - barL / 2, cy - barW / 2), Size(barL, barW), CornerRadius(s * 0.06f, s * 0.06f))
    drawCircle(hi, s * 0.08f, Offset(cx, cy))
}

private fun DrawScope.drawHeart(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val heart = Path().apply {
        moveTo(cx, cy + s * 0.30f)
        cubicTo(cx - s * 0.38f, cy + s * 0.04f, cx - s * 0.34f, cy - s * 0.30f, cx, cy - s * 0.10f)
        cubicTo(cx + s * 0.34f, cy - s * 0.30f, cx + s * 0.38f, cy + s * 0.04f, cx, cy + s * 0.30f)
        close()
    }
    drawPath(heart, brush = Brush.verticalGradient(listOf(hi, ac)))
}

private fun DrawScope.drawLeaf(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val leaf = Path().apply {
        moveTo(cx + s * 0.30f, cy - s * 0.30f)
        quadraticTo(cx + s * 0.24f, cy + s * 0.26f, cx - s * 0.26f, cy + s * 0.26f)
        quadraticTo(cx - s * 0.24f, cy - s * 0.26f, cx + s * 0.30f, cy - s * 0.30f)
        close()
    }
    drawPath(leaf, brush = Brush.linearGradient(listOf(hi, ac)))
    drawLine(Color(0xFF0A2412), Offset(cx - s * 0.22f, cy + s * 0.22f), Offset(cx + s * 0.18f, cy - s * 0.18f), stroke.width)
}

private fun DrawScope.drawMoon(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val moon = Path().apply {
        moveTo(cx + s * 0.14f, cy - s * 0.30f)
        cubicTo(cx - s * 0.30f, cy - s * 0.26f, cx - s * 0.30f, cy + s * 0.26f, cx + s * 0.14f, cy + s * 0.30f)
        cubicTo(cx - s * 0.08f, cy + s * 0.18f, cx - s * 0.08f, cy - s * 0.18f, cx + s * 0.14f, cy - s * 0.30f)
        close()
    }
    drawPath(moon, brush = Brush.verticalGradient(listOf(hi, ac)))
}

private fun DrawScope.drawPaw(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawCircle(ac, s * 0.16f, Offset(cx, cy + s * 0.10f))
    drawCircle(hi, s * 0.075f, Offset(cx - s * 0.20f, cy - s * 0.06f))
    drawCircle(hi, s * 0.075f, Offset(cx - s * 0.07f, cy - s * 0.20f))
    drawCircle(hi, s * 0.075f, Offset(cx + s * 0.07f, cy - s * 0.20f))
    drawCircle(hi, s * 0.075f, Offset(cx + s * 0.20f, cy - s * 0.06f))
}

private fun DrawScope.drawTotem(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(ac, Offset(cx - s * 0.12f, cy - s * 0.30f), Size(s * 0.24f, s * 0.62f), CornerRadius(s * 0.06f, s * 0.06f))
    drawLine(hi, Offset(cx - s * 0.28f, cy - s * 0.12f), Offset(cx + s * 0.28f, cy - s * 0.12f), stroke.width * 1.4f, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.22f, cy + s * 0.08f), Offset(cx + s * 0.22f, cy + s * 0.08f), stroke.width * 1.2f, StrokeCap.Round)
}

private fun DrawScope.drawBoot(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val boot = Path().apply {
        moveTo(cx - s * 0.14f, cy - s * 0.28f)
        lineTo(cx + s * 0.06f, cy - s * 0.28f)
        lineTo(cx + s * 0.06f, cy + s * 0.08f)
        lineTo(cx + s * 0.30f, cy + s * 0.14f)
        lineTo(cx + s * 0.30f, cy + s * 0.28f)
        lineTo(cx - s * 0.18f, cy + s * 0.28f)
        close()
    }
    drawPath(boot, color = ac)
    drawLine(hi, Offset(cx - s * 0.34f, cy - s * 0.08f), Offset(cx - s * 0.18f, cy - s * 0.08f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.30f, cy + s * 0.06f), Offset(cx - s * 0.18f, cy + s * 0.06f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawWing(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val wing = Path().apply {
        moveTo(cx - s * 0.30f, cy + s * 0.20f)
        quadraticTo(cx - s * 0.14f, cy - s * 0.34f, cx + s * 0.32f, cy - s * 0.24f)
        quadraticTo(cx + s * 0.10f, cy + s * 0.18f, cx - s * 0.30f, cy + s * 0.20f)
        close()
    }
    drawPath(wing, brush = Brush.linearGradient(listOf(hi, ac)))
    drawLine(hi, Offset(cx - s * 0.20f, cy + s * 0.10f), Offset(cx + s * 0.16f, cy - s * 0.14f), stroke.width * 0.6f, StrokeCap.Round)
}

private fun DrawScope.drawStealth(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val hood = Path().apply {
        moveTo(cx, cy - s * 0.32f)
        quadraticTo(cx + s * 0.30f, cy - s * 0.06f, cx + s * 0.24f, cy + s * 0.30f)
        lineTo(cx - s * 0.24f, cy + s * 0.30f)
        quadraticTo(cx - s * 0.30f, cy - s * 0.06f, cx, cy - s * 0.32f)
        close()
    }
    drawPath(hood, color = ac.copy(alpha = 0.45f))
    drawPath(hood, color = hi, style = stroke)
    drawCircle(hi, s * 0.045f, Offset(cx - s * 0.08f, cy + s * 0.02f))
    drawCircle(hi, s * 0.045f, Offset(cx + s * 0.08f, cy + s * 0.02f))
}

private fun DrawScope.drawTarget(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawCircle(ac, s * 0.26f, Offset(cx, cy), style = stroke)
    drawCircle(hi, s * 0.08f, Offset(cx, cy))
    drawLine(hi, Offset(cx, cy - s * 0.36f), Offset(cx, cy - s * 0.16f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx, cy + s * 0.16f), Offset(cx, cy + s * 0.36f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.36f, cy), Offset(cx - s * 0.16f, cy), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx + s * 0.16f, cy), Offset(cx + s * 0.36f, cy), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawPotion(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(hi, Offset(cx - s * 0.08f, cy - s * 0.32f), Size(s * 0.16f, s * 0.14f), CornerRadius(s * 0.04f, s * 0.04f))
    drawCircle(ac, s * 0.22f, Offset(cx, cy + s * 0.08f))
    drawCircle(hi, s * 0.22f, Offset(cx, cy + s * 0.08f), style = stroke)
    drawCircle(hi.copy(alpha = 0.8f), s * 0.055f, Offset(cx - s * 0.07f, cy + s * 0.02f))
}

private fun DrawScope.drawMount(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val horse = Path().apply {
        moveTo(cx - s * 0.22f, cy + s * 0.28f)
        lineTo(cx - s * 0.18f, cy - s * 0.06f)
        lineTo(cx + s * 0.04f, cy - s * 0.30f)
        lineTo(cx + s * 0.26f, cy - s * 0.14f)
        lineTo(cx + s * 0.18f, cy - s * 0.02f)
        lineTo(cx + s * 0.06f, cy - s * 0.04f)
        lineTo(cx + s * 0.14f, cy + s * 0.28f)
        close()
    }
    drawPath(horse, color = ac.copy(alpha = 0.6f))
    drawPath(horse, color = hi, style = stroke)
}

private fun DrawScope.drawScroll(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(ac.copy(alpha = 0.45f), Offset(cx - s * 0.24f, cy - s * 0.26f), Size(s * 0.48f, s * 0.52f), CornerRadius(s * 0.08f, s * 0.08f))
    drawRoundRect(hi, Offset(cx - s * 0.24f, cy - s * 0.26f), Size(s * 0.48f, s * 0.52f), CornerRadius(s * 0.08f, s * 0.08f), style = stroke)
    drawLine(hi, Offset(cx - s * 0.12f, cy - s * 0.10f), Offset(cx + s * 0.12f, cy - s * 0.10f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.12f, cy + s * 0.02f), Offset(cx + s * 0.12f, cy + s * 0.02f), stroke.width, StrokeCap.Round)
    drawLine(ac, Offset(cx - s * 0.12f, cy + s * 0.14f), Offset(cx + s * 0.06f, cy + s * 0.14f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawFishHook(
    cx: Float,
    cy: Float,
    s: Float,
    hi: Color,
    ac: Color,
    stroke: Stroke,
    thinStroke: Stroke,
) {
    // Fishing line eyelet at top + curved J-hook + barb + glowing water ripple
    drawCircle(hi, s * 0.06f, Offset(cx + s * 0.08f, cy - s * 0.30f), style = thinStroke)
    val hook = Path().apply {
        moveTo(cx + s * 0.08f, cy - s * 0.24f)
        lineTo(cx + s * 0.08f, cy + s * 0.12f)
        cubicTo(
            cx + s * 0.08f, cy + s * 0.34f,
            cx - s * 0.24f, cy + s * 0.34f,
            cx - s * 0.24f, cy + s * 0.10f,
        )
        lineTo(cx - s * 0.15f, cy + s * 0.18f)
    }
    drawPath(hook, color = hi, style = stroke)
    // Bobber accent orb
    drawCircle(ac, s * 0.09f, Offset(cx + s * 0.08f, cy - s * 0.08f))
    drawCircle(Color.White.copy(alpha = 0.85f), s * 0.04f, Offset(cx + s * 0.05f, cy - s * 0.11f))
    // Gentle wave arc underneath
    val wave = Path().apply {
        moveTo(cx - s * 0.34f, cy + s * 0.34f)
        quadraticTo(cx - s * 0.16f, cy + s * 0.26f, cx, cy + s * 0.34f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.42f, cx + s * 0.34f, cy + s * 0.34f)
    }
    drawPath(wave, color = ac.copy(alpha = 0.8f), style = thinStroke)
}
