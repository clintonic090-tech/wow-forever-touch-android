package app.gamenative.ui.screen.wow.touch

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
 * Hand-crafted 10/10 multi-layered custom spell icons for Mage, Paladin, and Hunter in WoW Forever.
 */
internal fun DrawScope.drawCasterOrRangerGlyph(
    glyph: SpellGlyph,
    cx: Float,
    cy: Float,
    s: Float,
    hi: Color,
    ac: Color,
    stroke: Stroke,
    thin: Stroke,
) {
    when (glyph) {
        // =========================================================================
        // MAGE (18 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.ARCANE_BLAST -> {
            drawCircle(ArtArcaneMid.copy(alpha = 0.7f), s * 0.34f, Offset(cx, cy), style = thin)
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtArcaneBright, ArtArcaneDeep), Offset(cx, cy), s * 0.24f), s * 0.23f, Offset(cx, cy))
            drawStar(cx, cy, s * 0.36f, s * 0.08f, 4, Color.White, ArtArcaneBright)
        }
        SpellGlyph.ARCANE_WRATH -> {
            // WoW Forever custom Arcane capstone: twin arcane lightning pillars erupting from a rune star
            drawLine(ArtArcaneBright, Offset(cx - s * 0.14f, cy - s * 0.36f), Offset(cx - s * 0.14f, cy + s * 0.36f), stroke.width, StrokeCap.Round)
            drawLine(ArtArcaneBright, Offset(cx + s * 0.14f, cy - s * 0.36f), Offset(cx + s * 0.14f, cy + s * 0.36f), stroke.width, StrokeCap.Round)
            drawStar(cx, cy, s * 0.30f, s * 0.12f, 6, Color.White, ArtGoldBright)
        }
        SpellGlyph.ARCANE_MISSILES -> {
            listOf(
                Offset(cx - s * 0.22f, cy + s * 0.10f) to Offset(cx + s * 0.14f, cy - s * 0.26f),
                Offset(cx - s * 0.08f, cy + s * 0.26f) to Offset(cx + s * 0.28f, cy - s * 0.10f),
                Offset(cx - s * 0.28f, cy + s * 0.28f) to Offset(cx + s * 0.30f, cy - s * 0.30f),
            ).forEach { (start, end) ->
                drawLine(Brush.linearGradient(listOf(ArtArcaneDeep.copy(alpha = 0.2f), ArtArcaneMid, Color.White), start, end), start, end, stroke.width * 0.85f, StrokeCap.Round)
                drawCircle(Color.White, s * 0.06f, end)
            }
        }
        SpellGlyph.ARCANE_POWER -> {
            // Radiant violet crystal prism emitting pure arcane rays
            val crystal = Path().apply {
                moveTo(cx, cy - s * 0.36f)
                lineTo(cx + s * 0.22f, cy)
                lineTo(cx, cy + s * 0.36f)
                lineTo(cx - s * 0.22f, cy)
                close()
            }
            drawPath(crystal, brush = Brush.linearGradient(listOf(Color.White, ArtArcaneMid, ArtArcaneDeep)))
            drawPath(crystal, color = ArtArcaneBright, style = thin)
            drawSparkle(cx - s * 0.26f, cy - s * 0.22f, s * 0.09f, ArtArcaneBright)
            drawSparkle(cx + s * 0.26f, cy + s * 0.22f, s * 0.09f, ArtGoldBright)
        }
        SpellGlyph.FROSTFIRE_BOLT -> {
            // WoW Forever level 40 signature: intertwined solar fire & glacier frost dual comet!
            val fireHalf = Path().apply {
                moveTo(cx - s * 0.34f, cy + s * 0.30f)
                quadraticTo(cx - s * 0.26f, cy - s * 0.22f, cx + s * 0.28f, cy - s * 0.28f)
                quadraticTo(cx + s * 0.04f, cy - s * 0.02f, cx - s * 0.34f, cy + s * 0.30f)
                close()
            }
            val frostHalf = Path().apply {
                moveTo(cx - s * 0.34f, cy + s * 0.30f)
                quadraticTo(cx + s * 0.24f, cy + s * 0.26f, cx + s * 0.28f, cy - s * 0.28f)
                quadraticTo(cx + s * 0.04f, cy - s * 0.02f, cx - s * 0.34f, cy + s * 0.30f)
                close()
            }
            drawPath(fireHalf, brush = Brush.linearGradient(listOf(ArtFireDeep, ArtFireMid, ArtFireCore)))
            drawPath(frostHalf, brush = Brush.linearGradient(listOf(ArtFrostDeep, ArtFrostMid, ArtFrostBright)))
            drawCircle(Color.White, s * 0.11f, Offset(cx + s * 0.12f, cy - s * 0.12f))
        }
        SpellGlyph.ICE_LANCE -> {
            val spear = Path().apply {
                moveTo(cx + s * 0.36f, cy - s * 0.36f)
                lineTo(cx + s * 0.06f, cy - s * 0.14f)
                lineTo(cx - s * 0.34f, cy + s * 0.34f)
                lineTo(cx + s * 0.14f, cy - s * 0.04f)
                close()
            }
            drawPath(spear, brush = Brush.linearGradient(listOf(Color.White, ArtFrostMid, ArtFrostDeep)))
            drawSparkle(cx + s * 0.24f, cy - s * 0.24f, s * 0.11f, ArtFrostBright)
        }
        SpellGlyph.BLIZZARD -> {
            // Storm cloud unleashing diagonal falling icicles & hail
            drawCircle(ArtFrostMid.copy(alpha = 0.7f), s * 0.15f, Offset(cx - s * 0.14f, cy - s * 0.20f))
            drawCircle(ArtFrostBright, s * 0.17f, Offset(cx, cy - s * 0.24f))
            drawCircle(ArtFrostMid.copy(alpha = 0.7f), s * 0.14f, Offset(cx + s * 0.16f, cy - s * 0.18f))
            for (i in -1..1) {
                val bx = cx + i * s * 0.18f
                drawLine(Color.White, Offset(bx + s * 0.04f, cy - s * 0.02f), Offset(bx - s * 0.08f, cy + s * 0.30f), stroke.width * 0.85f, StrokeCap.Round)
            }
        }
        SpellGlyph.CONE_OF_COLD -> {
            val cone = Path().apply {
                moveTo(cx - s * 0.34f, cy)
                lineTo(cx + s * 0.34f, cy - s * 0.32f)
                quadraticTo(cx + s * 0.40f, cy, cx + s * 0.34f, cy + s * 0.32f)
                close()
            }
            drawPath(cone, brush = Brush.horizontalGradient(listOf(Color.White, ArtFrostMid, ArtFrostDeep.copy(alpha = 0.4f))))
            drawSparkle(cx + s * 0.16f, cy - s * 0.12f, s * 0.08f, ArtFrostBright)
            drawSparkle(cx + s * 0.20f, cy + s * 0.12f, s * 0.08f, Color.White)
        }
        SpellGlyph.FROST_NOVA -> {
            drawStar(cx, cy, s * 0.38f, s * 0.12f, 8, Color.White, ArtFrostMid)
            drawCircle(ArtFrostDeep, s * 0.10f, Offset(cx, cy))
            drawCircle(Color.White, s * 0.05f, Offset(cx, cy))
        }
        SpellGlyph.ICE_BLOCK -> {
            drawRoundRect(
                brush = Brush.linearGradient(listOf(ArtFrostBright, ArtFrostMid.copy(alpha = 0.7f), ArtFrostDeep)),
                topLeft = Offset(cx - s * 0.28f, cy - s * 0.28f),
                size = Size(s * 0.56f, s * 0.56f),
                cornerRadius = CornerRadius(s * 0.08f, s * 0.08f),
            )
            drawRoundRect(Color.White, Offset(cx - s * 0.28f, cy - s * 0.28f), Size(s * 0.56f, s * 0.56f), CornerRadius(s * 0.08f, s * 0.08f), style = stroke)
            drawLine(Color.White.copy(alpha = 0.7f), Offset(cx - s * 0.18f, cy - s * 0.18f), Offset(cx + s * 0.06f, cy - s * 0.18f), thin.width, StrokeCap.Round)
            drawCircle(ArtArcaneBright, s * 0.09f, Offset(cx, cy + s * 0.04f))
        }
        SpellGlyph.PYROBLAST -> {
            // Colossal molten volcanic boulder wreathed in solar flames
            drawStar(cx, cy, s * 0.39f, s * 0.24f, 10, ArtFireCore, ArtFireDeep)
            drawCircle(Brush.radialGradient(listOf(ArtFireCore, ArtFireMid, Color(0xFF6B0B00)), Offset(cx - s * 0.06f, cy - s * 0.06f), s * 0.26f), s * 0.24f, Offset(cx, cy))
        }
        SpellGlyph.FIRE_BLAST -> {
            drawStar(cx, cy, s * 0.38f, s * 0.12f, 7, ArtFireCore, ArtFireMid)
            drawCircle(Color.White, s * 0.09f, Offset(cx, cy))
        }
        SpellGlyph.SCORCH -> {
            drawFlame(cx - s * 0.12f, cy + s * 0.04f, s * 0.72f, ArtFireCore, ArtFireMid)
            drawFlame(cx + s * 0.12f, cy - s * 0.02f, s * 0.80f, ArtFireCore, ArtFireMid)
        }
        SpellGlyph.COMBUSTION -> {
            drawCircle(ArtFireMid, s * 0.34f, Offset(cx, cy), style = thin)
            drawFlame(cx, cy, s * 0.85f, ArtFireCore, ArtGoldBright)
            drawSparkle(cx, cy - s * 0.34f, s * 0.09f, ArtFireCore)
        }
        SpellGlyph.BLAST_WAVE -> {
            drawCircle(ArtFireDeep, s * 0.35f, Offset(cx, cy), style = stroke)
            drawCircle(ArtFireMid, s * 0.24f, Offset(cx, cy), style = stroke)
            drawCircle(ArtFireCore, s * 0.11f, Offset(cx, cy))
        }
        SpellGlyph.COUNTERSPELL -> {
            drawArcane(cx, cy, s * 0.85f, ArtArcaneBright, ArtArcaneMid, thin)
            drawLine(ArtCrimsonBright, Offset(cx - s * 0.32f, cy + s * 0.32f), Offset(cx + s * 0.32f, cy - s * 0.32f), stroke.width * 1.15f, StrokeCap.Round)
        }
        SpellGlyph.POLYMORPH -> {
            // Iconic woolly white Warcraft sheep with dark face & arcane sparkles!
            drawCircle(Color.White, s * 0.15f, Offset(cx - s * 0.12f, cy - s * 0.04f))
            drawCircle(Color.White, s * 0.16f, Offset(cx + s * 0.06f, cy - s * 0.08f))
            drawCircle(Color.White, s * 0.14f, Offset(cx + s * 0.16f, cy + s * 0.04f))
            drawCircle(Color.White, s * 0.15f, Offset(cx - s * 0.02f, cy + s * 0.08f))
            drawCircle(Color(0xFF1F2937), s * 0.11f, Offset(cx - s * 0.20f, cy + s * 0.02f))
            drawCircle(ArtGoldBright, s * 0.03f, Offset(cx - s * 0.23f, cy))
            drawLine(Color(0xFF1F2937), Offset(cx - s * 0.08f, cy + s * 0.18f), Offset(cx - s * 0.08f, cy + s * 0.32f), thin.width, StrokeCap.Round)
            drawLine(Color(0xFF1F2937), Offset(cx + s * 0.10f, cy + s * 0.18f), Offset(cx + s * 0.10f, cy + s * 0.32f), thin.width, StrokeCap.Round)
            drawSparkle(cx + s * 0.24f, cy - s * 0.26f, s * 0.10f, ArtArcaneBright)
        }
        SpellGlyph.EVOCATION -> {
            drawArc(ArtFrostMid, 0f, 220f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
            drawArc(ArtArcaneBright, 140f, 200f, false, Offset(cx - s * 0.22f, cy - s * 0.22f), Size(s * 0.44f, s * 0.44f), style = thin)
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtFrostMid, ArtArcaneDeep), Offset(cx, cy), s * 0.15f), s * 0.14f, Offset(cx, cy))
        }

        // =========================================================================
        // PALADIN (16 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.HOLY_STRIKE -> {
            // WoW Forever signature Paladin melee strike: descending radiant golden blade + sunbeam
            drawLine(ArtHolyBright.copy(alpha = 0.45f), Offset(cx, cy - s * 0.38f), Offset(cx, cy + s * 0.38f), s * 0.24f, StrokeCap.Round)
            val blade = Path().apply {
                moveTo(cx, cy + s * 0.34f)
                lineTo(cx - s * 0.12f, cy - s * 0.14f)
                lineTo(cx + s * 0.12f, cy - s * 0.14f)
                close()
            }
            drawPath(blade, brush = Brush.verticalGradient(listOf(Color.White, ArtHolyMid, ArtGoldDeep)))
            drawLine(ArtGoldBright, Offset(cx - s * 0.24f, cy - s * 0.14f), Offset(cx + s * 0.24f, cy - s * 0.14f), stroke.width, StrokeCap.Round)
            drawLine(ArtGoldMid, Offset(cx, cy - s * 0.14f), Offset(cx, cy - s * 0.34f), stroke.width, StrokeCap.Round)
        }
        SpellGlyph.JUDGEMENT -> {
            // Celestial descending hammer + radiant scales beam
            drawRoundRect(Brush.horizontalGradient(listOf(ArtGoldDeep, ArtHolyBright, ArtGoldDeep)), Offset(cx - s * 0.28f, cy - s * 0.32f), Size(s * 0.56f, s * 0.22f), CornerRadius(s * 0.06f, s * 0.06f))
            drawLine(ArtGoldMid, Offset(cx, cy - s * 0.10f), Offset(cx, cy + s * 0.34f), stroke.width * 1.1f, StrokeCap.Round)
            drawSparkle(cx, cy - s * 0.21f, s * 0.13f, Color.White)
        }
        SpellGlyph.UNSEALED_WRATH -> {
            // WoW Forever Retribution capstone: shattering golden seal unleashing solar wings!
            drawStar(cx, cy, s * 0.38f, s * 0.15f, 8, ArtHolyBright, ArtFireMid)
            val wingL = Path().apply { moveTo(cx - s * 0.06f, cy); quadraticTo(cx - s * 0.36f, cy - s * 0.34f, cx - s * 0.34f, cy + s * 0.14f); close() }
            val wingR = Path().apply { moveTo(cx + s * 0.06f, cy); quadraticTo(cx + s * 0.36f, cy - s * 0.34f, cx + s * 0.34f, cy + s * 0.14f); close() }
            drawPath(wingL, color = ArtHolyBright)
            drawPath(wingR, color = ArtHolyBright)
            drawCircle(Color.White, s * 0.10f, Offset(cx, cy))
        }
        SpellGlyph.CONSECRATION -> {
            // Hallowed golden rune ring with rising sacred flames
            drawOval(ArtHolyMid.copy(alpha = 0.35f), Offset(cx - s * 0.36f, cy + s * 0.08f), Size(s * 0.72f, s * 0.26f))
            drawOval(ArtHolyBright, Offset(cx - s * 0.36f, cy + s * 0.08f), Size(s * 0.72f, s * 0.26f), style = thin)
            drawFlame(cx - s * 0.14f, cy - s * 0.06f, s * 0.52f, ArtHolyBright, ArtHolyMid)
            drawFlame(cx + s * 0.14f, cy - s * 0.04f, s * 0.50f, ArtHolyBright, ArtHolyMid)
            drawFlame(cx, cy - s * 0.14f, s * 0.62f, Color.White, ArtHolyMid)
        }
        SpellGlyph.HAMMER_OF_WRATH -> {
            // Flying blazing golden thrown warhammer trailing comet fire
            drawLine(ArtFireMid, Offset(cx - s * 0.36f, cy + s * 0.32f), Offset(cx + s * 0.14f, cy - s * 0.14f), stroke.width * 1.1f, StrokeCap.Round)
            drawRoundRect(Brush.linearGradient(listOf(Color.White, ArtGoldBright, ArtFireMid)), Offset(cx - s * 0.04f, cy - s * 0.34f), Size(s * 0.34f, s * 0.22f), CornerRadius(s * 0.06f, s * 0.06f))
            drawSparkle(cx + s * 0.18f, cy - s * 0.24f, s * 0.12f, Color.White)
        }
        SpellGlyph.HAMMER_OF_JUSTICE -> {
            drawRoundRect(Brush.verticalGradient(listOf(ArtHolyBright, ArtGoldDeep)), Offset(cx - s * 0.26f, cy - s * 0.30f), Size(s * 0.52f, s * 0.24f), CornerRadius(s * 0.06f, s * 0.06f))
            drawLine(ArtGoldMid, Offset(cx, cy - s * 0.06f), Offset(cx, cy + s * 0.32f), stroke.width * 1.1f, StrokeCap.Round)
            drawStar(cx - s * 0.24f, cy + s * 0.18f, s * 0.09f, s * 0.04f, 5, Color.White, ArtHolyMid)
            drawStar(cx + s * 0.24f, cy + s * 0.18f, s * 0.09f, s * 0.04f, 5, Color.White, ArtHolyMid)
        }
        SpellGlyph.HOLY_SHOCK -> {
            drawStar(cx, cy, s * 0.36f, s * 0.10f, 6, Color.White, ArtHolyMid)
            drawLightning(cx, cy, s * 0.62f, Color.White, ArtHolyBright)
        }
        SpellGlyph.EXORCISM -> {
            drawLine(ArtHolyBright, Offset(cx, cy - s * 0.36f), Offset(cx, cy + s * 0.36f), stroke.width * 1.2f, StrokeCap.Round)
            drawLine(ArtHolyBright, Offset(cx - s * 0.26f, cy - s * 0.10f), Offset(cx + s * 0.26f, cy - s * 0.10f), stroke.width * 1.2f, StrokeCap.Round)
            drawCircle(ArtGoldMid, s * 0.22f, Offset(cx, cy - s * 0.04f), style = thin)
        }
        SpellGlyph.SEAL_OF_COMMAND -> {
            drawCircle(Brush.radialGradient(listOf(ArtHolyMid.copy(alpha = 0.5f), ArtGoldDeep.copy(alpha = 0.8f)), Offset(cx, cy), s * 0.34f), s * 0.33f, Offset(cx, cy))
            drawCircle(ArtHolyBright, s * 0.33f, Offset(cx, cy), style = thin)
            drawLine(Color.White, Offset(cx, cy - s * 0.24f), Offset(cx, cy + s * 0.24f), stroke.width, StrokeCap.Round)
            drawLine(ArtGoldBright, Offset(cx - s * 0.16f, cy + s * 0.08f), Offset(cx + s * 0.16f, cy + s * 0.08f), stroke.width * 0.85f, StrokeCap.Round)
        }
        SpellGlyph.SEAL_OF_FURY -> {
            // WoW Forever Prot Taunt Seal: blazing crimson-gold righteous shield seal
            drawShieldBase(cx, cy, s * 0.90f, ArtCrimsonBright, ArtGoldDeep, ArtHolyBright, stroke)
            drawFlame(cx, cy, s * 0.52f, ArtHolyBright, ArtFireMid)
        }
        SpellGlyph.FLASH_OF_LIGHT -> {
            drawStar(cx, cy, s * 0.38f, s * 0.09f, 4, Color.White, ArtHolyMid)
            drawCircle(Color.White, s * 0.12f, Offset(cx, cy))
        }
        SpellGlyph.LIGHTS_VIGIL -> {
            // WoW Forever Holy beacon lantern radiating warm guardian arcs
            drawArc(ArtHolyBright, 200f, 140f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
            drawRoundRect(Brush.verticalGradient(listOf(Color.White, ArtHolyMid, ArtGoldDeep)), Offset(cx - s * 0.15f, cy - s * 0.14f), Size(s * 0.30f, s * 0.38f), CornerRadius(s * 0.08f, s * 0.08f))
            drawSparkle(cx, cy + s * 0.04f, s * 0.13f, Color.White)
        }
        SpellGlyph.DIVINE_SHIELD -> {
            drawCircle(Brush.radialGradient(listOf(ArtHolyBright.copy(alpha = 0.65f), ArtHolyMid.copy(alpha = 0.25f), ArtGoldDeep.copy(alpha = 0.7f)), Offset(cx, cy), s * 0.35f), s * 0.34f, Offset(cx, cy))
            drawCircle(ArtHolyBright, s * 0.34f, Offset(cx, cy), style = stroke)
            drawLine(Color.White, Offset(cx, cy - s * 0.18f), Offset(cx, cy + s * 0.18f), stroke.width * 0.9f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - s * 0.16f, cy), Offset(cx + s * 0.16f, cy), stroke.width * 0.9f, StrokeCap.Round)
        }
        SpellGlyph.LAY_ON_HANDS -> {
            // Radiant outstretched golden palm emitting healing beams
            drawRoundRect(Brush.verticalGradient(listOf(ArtHolyBright, ArtGoldMid)), Offset(cx - s * 0.16f, cy - s * 0.04f), Size(s * 0.32f, s * 0.32f), CornerRadius(s * 0.10f, s * 0.10f))
            for (i in -1..2) {
                val fx = cx + (i - 0.5f) * s * 0.095f
                drawLine(ArtHolyBright, Offset(fx, cy - s * 0.02f), Offset(fx, cy - s * 0.28f), s * 0.065f, StrokeCap.Round)
            }
            drawSparkle(cx, cy + s * 0.08f, s * 0.12f, Color.White)
        }
        SpellGlyph.BLESSING_FREEDOM -> {
            // Breaking golden shackles with glowing wings
            drawCircle(ArtGoldBright, s * 0.14f, Offset(cx - s * 0.18f, cy + s * 0.10f), style = thin)
            drawCircle(ArtGoldBright, s * 0.14f, Offset(cx + s * 0.18f, cy - s * 0.10f), style = thin)
            drawSparkle(cx, cy, s * 0.16f, Color.White)
        }
        SpellGlyph.CLEANSE -> {
            drawDroplet(cx, cy, s * 0.24f, Color.White, ArtFrostMid)
            drawSparkle(cx - s * 0.20f, cy - s * 0.18f, s * 0.09f, ArtHolyBright)
            drawSparkle(cx + s * 0.22f, cy + s * 0.12f, s * 0.08f, ArtHolyBright)
        }

        // =========================================================================
        // HUNTER (18 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.SUMMON_HAWK -> {
            // WoW Forever level 25 BM signature: majestic soaring golden hawk!
            val hawk = Path().apply {
                moveTo(cx, cy - s * 0.12f)
                quadraticTo(cx - s * 0.18f, cy - s * 0.36f, cx - s * 0.38f, cy - s * 0.14f)
                quadraticTo(cx - s * 0.20f, cy + s * 0.06f, cx - s * 0.06f, cy + s * 0.08f)
                lineTo(cx, cy + s * 0.32f)
                lineTo(cx + s * 0.06f, cy + s * 0.08f)
                quadraticTo(cx + s * 0.20f, cy + s * 0.06f, cx + s * 0.38f, cy - s * 0.14f)
                quadraticTo(cx + s * 0.18f, cy - s * 0.36f, cx, cy - s * 0.12f)
                close()
            }
            drawPath(hawk, brush = Brush.verticalGradient(listOf(ArtGoldBright, ArtGoldMid, ArtGoldDeep)))
            drawPath(hawk, color = Color.White.copy(alpha = 0.75f), style = Stroke(s * 0.025f))
            drawCircle(ArtFireCore, s * 0.045f, Offset(cx, cy - s * 0.06f))
        }
        SpellGlyph.AIMED_SHOT -> {
            drawCircle(ArtCrimsonBright, s * 0.30f, Offset(cx, cy), style = thin)
            drawLine(ArtGoldBright, Offset(cx, cy - s * 0.38f), Offset(cx, cy + s * 0.38f), thin.width, StrokeCap.Round)
            drawLine(ArtGoldBright, Offset(cx - s * 0.38f, cy), Offset(cx + s * 0.38f, cy), thin.width, StrokeCap.Round)
            drawCircle(ArtFireMid, s * 0.11f, Offset(cx, cy))
            drawCircle(Color.White, s * 0.05f, Offset(cx, cy))
        }
        SpellGlyph.SNIPER_SHOT -> {
            // Long-range diamond-tipped arrow streaking through telescopic rings
            drawCircle(ArtNatureBright, s * 0.32f, Offset(cx, cy), style = thin)
            drawLine(Color.White, Offset(cx - s * 0.34f, cy + s * 0.34f), Offset(cx + s * 0.34f, cy - s * 0.34f), stroke.width, StrokeCap.Round)
            val tip = Path().apply {
                moveTo(cx + s * 0.36f, cy - s * 0.36f); lineTo(cx + s * 0.14f, cy - s * 0.28f); lineTo(cx + s * 0.28f, cy - s * 0.14f); close()
            }
            drawPath(tip, color = ArtGoldBright)
        }
        SpellGlyph.MULTI_SHOT -> {
            // Fan of 3 emerald-and-gold streaking arrows
            listOf(-0.22f, 0f, 0.22f).forEach { spread ->
                val endX = cx + s * (0.28f + spread * 0.3f)
                val endY = cy - s * (0.26f - spread * 0.6f)
                drawLine(Brush.linearGradient(listOf(ArtNatureDeep, ArtNatureBright, Color.White), Offset(cx - s * 0.30f, cy + s * 0.24f), Offset(endX, endY)), Offset(cx - s * 0.30f, cy + s * 0.24f), Offset(endX, endY), stroke.width * 0.78f, StrokeCap.Round)
                drawCircle(ArtGoldBright, s * 0.045f, Offset(endX, endY))
            }
        }
        SpellGlyph.ARCANE_SHOT -> {
            drawLine(Brush.linearGradient(listOf(ArtArcaneDeep, ArtArcaneMid, Color.White)), Offset(cx - s * 0.32f, cy + s * 0.32f), Offset(cx + s * 0.32f, cy - s * 0.32f), stroke.width, StrokeCap.Round)
            drawCircle(ArtArcaneBright, s * 0.16f, Offset(cx + s * 0.08f, cy - s * 0.08f), style = thin)
            drawSparkle(cx + s * 0.28f, cy - s * 0.28f, s * 0.11f, ArtArcaneBright)
        }
        SpellGlyph.SERPENT_STING -> {
            // S-curving emerald viper silhouette + glowing fangs
            val snake = Path().apply {
                moveTo(cx - s * 0.26f, cy + s * 0.30f)
                cubicTo(cx - s * 0.34f, cy, cx + s * 0.30f, cy + s * 0.12f, cx + s * 0.14f, cy - s * 0.26f)
            }
            drawPath(snake, brush = Brush.verticalGradient(listOf(ArtFelBright, ArtNatureDeep)), style = Stroke(s * 0.11f, cap = StrokeCap.Round))
            drawCircle(ArtGoldBright, s * 0.04f, Offset(cx + s * 0.16f, cy - s * 0.26f))
            drawDroplet(cx + s * 0.28f, cy - s * 0.10f, s * 0.07f, ArtFelBright, ArtFelDeep)
        }
        SpellGlyph.WYVERN_STING -> {
            // Curved barbed scorpion/wyvern tail dripping violet sleep toxin
            val tail = Path().apply {
                moveTo(cx - s * 0.26f, cy + s * 0.30f)
                cubicTo(cx + s * 0.34f, cy + s * 0.26f, cx + s * 0.30f, cy - s * 0.34f, cx - s * 0.06f, cy - s * 0.24f)
            }
            drawPath(tail, brush = Brush.verticalGradient(listOf(ArtArcaneBright, ArtNatureMid)), style = Stroke(s * 0.10f, cap = StrokeCap.Round))
            drawDroplet(cx - s * 0.16f, cy - s * 0.10f, s * 0.08f, ArtFelBright, ArtArcaneDeep)
        }
        SpellGlyph.BESTIAL_WRATH -> {
            // Ferocious glowing crimson beast paw wreathed in fiery rage
            drawCircle(Brush.radialGradient(listOf(ArtFireMid.copy(alpha = 0.7f), Color.Transparent), Offset(cx, cy), s * 0.42f), s * 0.42f, Offset(cx, cy))
            drawCircle(ArtCrimsonBright, s * 0.16f, Offset(cx, cy + s * 0.10f))
            listOf(
                Offset(cx - s * 0.21f, cy - s * 0.06f),
                Offset(cx - s * 0.07f, cy - s * 0.21f),
                Offset(cx + s * 0.07f, cy - s * 0.21f),
                Offset(cx + s * 0.21f, cy - s * 0.06f),
            ).forEach { drawCircle(ArtFireCore, s * 0.075f, it) }
        }
        SpellGlyph.KILL_COMMAND -> {
            // Predatory crimson claw marks over beast target ring
            drawCircle(ArtCrimsonBright, s * 0.32f, Offset(cx, cy), style = thin)
            for (i in -1..1) {
                val d = i * s * 0.13f
                drawLine(ArtFireCore, Offset(cx - s * 0.20f + d, cy - s * 0.22f), Offset(cx + s * 0.12f + d, cy + s * 0.22f), stroke.width * 0.75f, StrokeCap.Round)
            }
        }
        SpellGlyph.RAPID_FIRE -> {
            // Triple horizontal blazing golden speed arrows
            for (i in -1..1) {
                val y = cy + i * s * 0.18f
                drawLine(Brush.horizontalGradient(listOf(ArtFireMid, Color.White)), Offset(cx - s * 0.32f, y), Offset(cx + s * 0.32f, y), stroke.width * 0.75f, StrokeCap.Round)
                drawLine(ArtGoldBright, Offset(cx + s * 0.32f, y), Offset(cx + s * 0.20f, y - s * 0.08f), thin.width, StrokeCap.Round)
                drawLine(ArtGoldBright, Offset(cx + s * 0.32f, y), Offset(cx + s * 0.20f, y + s * 0.08f), thin.width, StrokeCap.Round)
            }
        }
        SpellGlyph.HUNTERS_MARK -> {
            // Iconic crimson Hunter's Mark downward chevron over target ring
            val mark = Path().apply {
                moveTo(cx, cy + s * 0.24f)
                lineTo(cx - s * 0.26f, cy - s * 0.26f)
                lineTo(cx, cy - s * 0.10f)
                lineTo(cx + s * 0.26f, cy - s * 0.26f)
                close()
            }
            drawPath(mark, brush = Brush.verticalGradient(listOf(ArtFireCore, ArtCrimsonBright, ArtCrimsonDeep)))
            drawOval(ArtCrimsonBright, Offset(cx - s * 0.24f, cy + s * 0.18f), Size(s * 0.48f, s * 0.16f), style = thin)
        }
        SpellGlyph.RAPTOR_STRIKE -> {
            // Savage hooked emerald-steel raptor claw cleave
            val claw = Path().apply {
                moveTo(cx - s * 0.30f, cy - s * 0.30f)
                quadraticTo(cx + s * 0.28f, cy - s * 0.24f, cx + s * 0.30f, cy + s * 0.30f)
                quadraticTo(cx + s * 0.04f, cy - s * 0.04f, cx - s * 0.30f, cy - s * 0.30f)
                close()
            }
            drawPath(claw, brush = Brush.linearGradient(listOf(Color.White, ArtNatureBright, ArtNatureDeep)))
            drawSparkle(cx + s * 0.16f, cy + s * 0.14f, s * 0.10f, ArtGoldBright)
        }
        SpellGlyph.MONGOOSE_BITE -> {
            // Twin snapping gleaming silver-amber fangs
            val f1 = Path().apply { moveTo(cx - s * 0.24f, cy - s * 0.28f); lineTo(cx - s * 0.06f, cy + s * 0.18f); lineTo(cx - s * 0.02f, cy - s * 0.24f); close() }
            val f2 = Path().apply { moveTo(cx + s * 0.24f, cy - s * 0.28f); lineTo(cx + s * 0.06f, cy + s * 0.18f); lineTo(cx + s * 0.02f, cy - s * 0.24f); close() }
            drawPath(f1, brush = Brush.verticalGradient(listOf(Color.White, ArtGoldBright)))
            drawPath(f2, brush = Brush.verticalGradient(listOf(Color.White, ArtGoldMid)))
            drawSparkle(cx, cy + s * 0.22f, s * 0.10f, ArtCrimsonBright)
        }
        SpellGlyph.FREEZING_TRAP -> {
            // Steel bear-trap jaws glowing with frost crystal core
            drawOval(ArtSteelBright, Offset(cx - s * 0.34f, cy - s * 0.16f), Size(s * 0.68f, s * 0.36f), style = stroke)
            drawStar(cx, cy + s * 0.02f, s * 0.22f, s * 0.07f, 6, Color.White, ArtFrostMid)
        }
        SpellGlyph.EXPLOSIVE_TRAP -> {
            drawOval(ArtSteelMid, Offset(cx - s * 0.34f, cy + s * 0.06f), Size(s * 0.68f, s * 0.26f), style = stroke)
            drawFlame(cx, cy - s * 0.08f, s * 0.72f, ArtFireCore, ArtFireMid)
        }
        SpellGlyph.CONCUSSIVE_SHOT -> {
            drawLine(ArtGoldBright, Offset(cx - s * 0.30f, cy + s * 0.28f), Offset(cx + s * 0.22f, cy - s * 0.18f), stroke.width * 0.9f, StrokeCap.Round)
            drawArc(ArtFrostBright, 0f, 260f, false, Offset(cx - s * 0.18f, cy - s * 0.34f), Size(s * 0.44f, s * 0.44f), style = thin)
        }
        SpellGlyph.FEIGN_DEATH -> {
            // Ghostly silver tilted skull with calm fade rings
            drawSkullBase(cx, cy, s * 0.80f, ArtSteelMid.copy(alpha = 0.75f), ArtFrostBright.copy(alpha = 0.5f))
            drawLine(ArtSteelBright, Offset(cx - s * 0.24f, cy + s * 0.32f), Offset(cx + s * 0.24f, cy + s * 0.32f), thin.width, StrokeCap.Round)
        }
        SpellGlyph.MEND_PET -> {
            // Emerald healing cross wrapped over beast paw
            drawCircle(ArtNatureDeep, s * 0.28f, Offset(cx, cy))
            drawCircle(ArtNatureBright, s * 0.28f, Offset(cx, cy), style = thin)
            drawLine(Color.White, Offset(cx, cy - s * 0.18f), Offset(cx, cy + s * 0.18f), stroke.width * 1.15f, StrokeCap.Round)
            drawLine(Color.White, Offset(cx - s * 0.18f, cy), Offset(cx + s * 0.18f, cy), stroke.width * 1.15f, StrokeCap.Round)
            drawCircle(ArtGoldBright, s * 0.055f, Offset(cx - s * 0.22f, cy - s * 0.24f))
            drawCircle(ArtGoldBright, s * 0.055f, Offset(cx, cy - s * 0.32f))
            drawCircle(ArtGoldBright, s * 0.055f, Offset(cx + s * 0.22f, cy - s * 0.24f))
        }
        SpellGlyph.SEAL_OF_RIGHTEOUSNESS -> {
            // Radiant golden holy seal disc with righteous sunburst cross
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtHolyBright, ArtGoldDeep), Offset(cx, cy), s * 0.34f), s * 0.32f, Offset(cx, cy))
            drawCircle(Color.White, s * 0.32f, Offset(cx, cy), style = thin)
            drawLine(ArtInk.copy(alpha = 0.7f), Offset(cx, cy - s * 0.20f), Offset(cx, cy + s * 0.20f), stroke.width, StrokeCap.Round)
            drawLine(ArtInk.copy(alpha = 0.7f), Offset(cx - s * 0.16f, cy - s * 0.04f), Offset(cx + s * 0.16f, cy - s * 0.04f), stroke.width, StrokeCap.Round)
        }
        SpellGlyph.RIGHTEOUS_FURY -> {
            // Blazing golden-crimson righteous flame crown over tank shield
            drawFlame(cx, cy - s * 0.04f, s * 0.94f, ArtHolyBright, ArtFireMid)
            drawShieldBase(cx, cy + s * 0.10f, s * 0.56f, ArtGoldBright, ArtGoldDeep, Color.White, thin)
        }
        SpellGlyph.INTIMIDATION -> {
            // Ferocious glowing beast eyes with red shock-stun bolt
            drawCircle(Brush.radialGradient(listOf(ArtCrimsonBright.copy(alpha = 0.55f), Color.Transparent), Offset(cx, cy), s * 0.40f), s * 0.40f, Offset(cx, cy))
            drawOval(ArtGoldBright, Offset(cx - s * 0.28f, cy - s * 0.14f), Size(s * 0.22f, s * 0.12f))
            drawOval(ArtGoldBright, Offset(cx + s * 0.06f, cy - s * 0.14f), Size(s * 0.22f, s * 0.12f))
            drawCircle(ArtCrimsonDeep, s * 0.045f, Offset(cx - s * 0.16f, cy - s * 0.08f))
            drawCircle(ArtCrimsonDeep, s * 0.045f, Offset(cx + s * 0.16f, cy - s * 0.08f))
            drawStar(cx, cy + s * 0.20f, s * 0.14f, s * 0.06f, 5, Color.White, ArtFireMid)
        }
        SpellGlyph.TRUESHOT_AURA -> {
            // Golden precision bullseye rings pierced by an arrow shaft
            drawCircle(ArtGoldBright, s * 0.34f, Offset(cx, cy), style = thin)
            drawCircle(ArtNatureBright, s * 0.20f, Offset(cx, cy), style = thin)
            drawCircle(Color.White, s * 0.07f, Offset(cx, cy))
            drawLine(ArtGoldBright, Offset(cx - s * 0.32f, cy + s * 0.32f), Offset(cx + s * 0.28f, cy - s * 0.28f), stroke.width * 0.85f, StrokeCap.Round)
        }
        else -> Unit
    }
}
