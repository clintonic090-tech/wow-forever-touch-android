package app.gamenative.ui.screen.wow.touch

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Hand-crafted 10/10 multi-layered custom spell icons for Priest, Shaman, Warlock, and Druid in WoW Forever.
 */
internal fun DrawScope.drawHybridOrDarkGlyph(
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
        // PRIEST (16 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.PENANCE -> {
            // WoW Forever Disc signature: 3 radiant golden heavenly bolts converging
            listOf(-0.22f, 0f, 0.22f).forEach { off ->
                val start = Offset(cx - s * 0.32f, cy + s * (0.20f + off * 0.8f))
                val end = Offset(cx + s * 0.30f, cy - s * (0.14f - off * 0.5f))
                drawLine(Brush.linearGradient(listOf(ArtGoldDeep, ArtHolyMid, Color.White), start, end), start, end, stroke.width * 0.85f, StrokeCap.Round)
                drawCircle(Color.White, s * 0.055f, end)
            }
        }
        SpellGlyph.PRAYER_OF_MENDING -> {
            // WoW Forever Holy signature: luminous bouncing golden winged halo
            drawOval(ArtHolyBright, Offset(cx - s * 0.26f, cy - s * 0.28f), Size(s * 0.52f, s * 0.20f), style = stroke)
            val arc = Path().apply {
                moveTo(cx - s * 0.30f, cy + s * 0.26f)
                quadraticTo(cx, cy - s * 0.08f, cx + s * 0.30f, cy + s * 0.26f)
            }
            drawPath(arc, color = ArtHolyMid, style = thin)
            drawSparkle(cx, cy - s * 0.18f, s * 0.11f, Color.White)
        }
        SpellGlyph.PW_SHIELD -> {
            drawCircle(Brush.radialGradient(listOf(Color.White.copy(alpha = 0.65f), ArtHolyMid.copy(alpha = 0.25f), ArtFrostMid.copy(alpha = 0.45f)), Offset(cx, cy), s * 0.36f), s * 0.35f, Offset(cx, cy))
            drawCircle(ArtHolyBright, s * 0.35f, Offset(cx, cy), style = stroke)
            drawArc(Color.White, 210f, 70f, false, Offset(cx - s * 0.26f, cy - s * 0.26f), Size(s * 0.52f, s * 0.52f), style = thin)
        }
        SpellGlyph.POWER_INFUSION -> {
            // Blazing golden ascension wings + radiant core
            val wL = Path().apply { moveTo(cx, cy + s * 0.10f); quadraticTo(cx - s * 0.38f, cy - s * 0.34f, cx - s * 0.32f, cy + s * 0.22f); close() }
            val wR = Path().apply { moveTo(cx, cy + s * 0.10f); quadraticTo(cx + s * 0.38f, cy - s * 0.34f, cx + s * 0.32f, cy + s * 0.22f); close() }
            drawPath(wL, brush = Brush.verticalGradient(listOf(Color.White, ArtHolyMid)))
            drawPath(wR, brush = Brush.verticalGradient(listOf(Color.White, ArtHolyMid)))
            drawStar(cx, cy - s * 0.08f, s * 0.18f, s * 0.06f, 4, Color.White, ArtGoldBright)
        }
        SpellGlyph.RENEW -> {
            // Gentle glowing emerald-gold healing spiral ribbon
            drawArc(ArtNatureBright, 30f, 250f, false, Offset(cx - s * 0.30f, cy - s * 0.30f), Size(s * 0.60f, s * 0.60f), style = stroke)
            drawArc(ArtHolyBright, 180f, 200f, false, Offset(cx - s * 0.16f, cy - s * 0.16f), Size(s * 0.32f, s * 0.32f), style = thin)
            drawSparkle(cx + s * 0.22f, cy - s * 0.18f, s * 0.09f, ArtHolyBright)
        }
        SpellGlyph.FLASH_HEAL -> {
            drawStar(cx, cy, s * 0.36f, s * 0.12f, 4, Color.White, ArtHolyBright)
            drawLine(ArtHolyMid, Offset(cx, cy - s * 0.24f), Offset(cx, cy + s * 0.24f), stroke.width * 1.1f, StrokeCap.Round)
            drawLine(ArtHolyMid, Offset(cx - s * 0.24f, cy), Offset(cx + s * 0.24f, cy), stroke.width * 1.1f, StrokeCap.Round)
        }
        SpellGlyph.GREATER_HEAL -> {
            // Cathedral golden sunbeam + warm heart core
            drawLine(ArtHolyBright.copy(alpha = 0.45f), Offset(cx, cy - s * 0.38f), Offset(cx, cy + s * 0.38f), s * 0.28f, StrokeCap.Round)
            val heart = Path().apply {
                moveTo(cx, cy + s * 0.26f)
                cubicTo(cx - s * 0.34f, cy, cx - s * 0.30f, cy - s * 0.26f, cx, cy - s * 0.08f)
                cubicTo(cx + s * 0.30f, cy - s * 0.26f, cx + s * 0.34f, cy, cx, cy + s * 0.26f)
                close()
            }
            drawPath(heart, brush = Brush.verticalGradient(listOf(Color.White, ArtHolyMid)))
        }
        SpellGlyph.SMITE -> {
            val lance = Path().apply {
                moveTo(cx, cy + s * 0.36f); lineTo(cx - s * 0.14f, cy - s * 0.28f); lineTo(cx, cy - s * 0.38f); lineTo(cx + s * 0.14f, cy - s * 0.28f); close()
            }
            drawPath(lance, brush = Brush.verticalGradient(listOf(Color.White, ArtHolyBright, ArtGoldDeep)))
            drawSparkle(cx, cy + s * 0.22f, s * 0.12f, ArtHolyBright)
        }
        SpellGlyph.SHADOWFORM -> {
            // Shrouded dark-violet void silhouette wreathed in purple flames
            drawCircle(ArtShadowDeep, s * 0.14f, Offset(cx, cy - s * 0.18f))
            drawCircle(ArtShadowBright, s * 0.14f, Offset(cx, cy - s * 0.18f), style = thin)
            val cloak = Path().apply {
                moveTo(cx - s * 0.20f, cy - s * 0.02f)
                lineTo(cx + s * 0.20f, cy - s * 0.02f)
                lineTo(cx + s * 0.30f, cy + s * 0.34f)
                lineTo(cx - s * 0.30f, cy + s * 0.34f)
                close()
            }
            drawPath(cloak, brush = Brush.verticalGradient(listOf(ArtShadowMid, ArtInk)))
            drawCircle(Color.White, s * 0.035f, Offset(cx - s * 0.05f, cy - s * 0.18f))
            drawCircle(Color.White, s * 0.035f, Offset(cx + s * 0.05f, cy - s * 0.18f))
        }
        SpellGlyph.MIND_FLAY -> {
            // Triple crackling amethyst psychic tendrils lashing forward
            listOf(-0.20f, 0f, 0.20f).forEach { yOff ->
                val wave = Path().apply {
                    moveTo(cx - s * 0.34f, cy + s * yOff)
                    cubicTo(cx - s * 0.10f, cy + s * (yOff - 0.16f), cx + s * 0.10f, cy + s * (yOff + 0.16f), cx + s * 0.34f, cy + s * yOff * 0.6f)
                }
                drawPath(wave, color = if (yOff == 0f) Color.White else ArtShadowBright, style = thin)
            }
        }
        SpellGlyph.MIND_BLAST -> {
            // Shattering violet-crimson psychic starburst
            drawStar(cx, cy, s * 0.38f, s * 0.14f, 7, ArtArcaneBright, ArtShadowDeep)
            drawCircle(ArtCrimsonBright, s * 0.13f, Offset(cx, cy))
            drawCircle(Color.White, s * 0.05f, Offset(cx, cy))
        }
        SpellGlyph.SW_PAIN -> {
            // Twisting dark-purple agony rune dripping crimson
            val rune = Path().apply {
                moveTo(cx - s * 0.22f, cy - s * 0.32f)
                lineTo(cx + s * 0.22f, cy - s * 0.12f)
                lineTo(cx - s * 0.18f, cy + s * 0.10f)
                lineTo(cx + s * 0.20f, cy + s * 0.30f)
            }
            drawPath(rune, brush = Brush.verticalGradient(listOf(ArtShadowBright, ArtCrimsonBright)), style = stroke)
            drawDroplet(cx + s * 0.20f, cy + s * 0.28f, s * 0.07f, ArtCrimsonBright, ArtShadowDeep)
        }
        SpellGlyph.SW_DEATH -> {
            // Lethal void scythe/skull blade crackling with dark energy
            val scythe = Path().apply {
                moveTo(cx - s * 0.28f, cy - s * 0.22f)
                quadraticTo(cx + s * 0.12f, cy - s * 0.42f, cx + s * 0.34f, cy - s * 0.04f)
                quadraticTo(cx + s * 0.06f, cy - s * 0.16f, cx - s * 0.28f, cy - s * 0.22f)
                close()
            }
            drawLine(ArtShadowMid, Offset(cx - s * 0.22f, cy - s * 0.22f), Offset(cx - s * 0.06f, cy + s * 0.36f), stroke.width, StrokeCap.Round)
            drawPath(scythe, brush = Brush.linearGradient(listOf(Color.White, ArtShadowBright, ArtCrimsonDeep)))
        }
        SpellGlyph.VAMPIRIC_TOUCH -> {
            // Shadow hand draining vivid crimson life orbs
            drawCircle(Brush.radialGradient(listOf(ArtCrimsonBright, ArtShadowDeep), Offset(cx, cy - s * 0.08f), s * 0.22f), s * 0.18f, Offset(cx, cy - s * 0.08f))
            for (i in -1..1) {
                val x = cx + i * s * 0.14f
                drawLine(ArtShadowBright, Offset(x, cy + s * 0.34f), Offset(x * 0.96f + cx * 0.04f, cy + s * 0.04f), stroke.width * 0.85f, StrokeCap.Round)
            }
        }
        SpellGlyph.PSYCHIC_SCREAM -> {
            drawSkullBase(cx, cy, s * 0.72f, ArtArcaneBright, ArtShadowMid)
            drawArc(ArtShadowBright, -50f, 100f, false, Offset(cx + s * 0.06f, cy - s * 0.28f), Size(s * 0.30f, s * 0.56f), style = thin)
            drawArc(ArtShadowBright, 130f, 100f, false, Offset(cx - s * 0.36f, cy - s * 0.28f), Size(s * 0.30f, s * 0.56f), style = thin)
        }
        SpellGlyph.FADE -> {
            drawCircle(ArtFrostBright.copy(alpha = 0.85f), s * 0.12f, Offset(cx, cy - s * 0.18f))
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(ArtFrostBright.copy(alpha = 0.75f), Color.Transparent)),
                topLeft = Offset(cx - s * 0.18f, cy - s * 0.02f),
                size = Size(s * 0.36f, s * 0.38f),
                cornerRadius = CornerRadius(s * 0.14f, s * 0.14f),
            )
        }

        // =========================================================================
        // SHAMAN (17 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.CHAIN_LIGHTNING -> {
            // Triple forked electric sapphire lightning web
            val main = Path().apply {
                moveTo(cx, cy - s * 0.36f); lineTo(cx - s * 0.08f, cy - s * 0.02f); lineTo(cx + s * 0.08f, cy + s * 0.04f); lineTo(cx, cy + s * 0.36f)
            }
            val left = Path().apply { moveTo(cx - s * 0.08f, cy - s * 0.02f); lineTo(cx - s * 0.32f, cy + s * 0.24f) }
            val right = Path().apply { moveTo(cx + s * 0.08f, cy + s * 0.04f); lineTo(cx + s * 0.32f, cy + s * 0.28f) }
            drawPath(main, color = Color.White, style = stroke)
            drawPath(left, color = ArtFrostMid, style = thin)
            drawPath(right, color = ArtFrostMid, style = thin)
        }
        SpellGlyph.LAVA_BURST -> {
            // Molten volcanic sphere cracked with glowing incandescent lava
            drawCircle(Brush.radialGradient(listOf(ArtFireCore, ArtFireMid, Color(0xFF4A0D02)), Offset(cx, cy), s * 0.30f), s * 0.28f, Offset(cx, cy))
            drawLine(ArtFireCore, Offset(cx - s * 0.18f, cy - s * 0.14f), Offset(cx + s * 0.16f, cy + s * 0.16f), thin.width, StrokeCap.Round)
            drawLine(ArtFireCore, Offset(cx + s * 0.14f, cy - s * 0.16f), Offset(cx - s * 0.10f, cy + s * 0.18f), thin.width, StrokeCap.Round)
        }
        SpellGlyph.EARTH_SHOCK -> {
            // Shattered amber-brown boulder with kinetic shock ring
            val rock = Path().apply {
                moveTo(cx, cy - s * 0.28f); lineTo(cx + s * 0.26f, cy - s * 0.06f); lineTo(cx + s * 0.18f, cy + s * 0.26f); lineTo(cx - s * 0.22f, cy + s * 0.22f); lineTo(cx - s * 0.26f, cy - s * 0.10f); close()
            }
            drawPath(rock, brush = Brush.verticalGradient(listOf(ArtGoldMid, Color(0xFF4E3317))))
            drawCircle(ArtGoldBright, s * 0.36f, Offset(cx, cy), style = thin)
        }
        SpellGlyph.FLAME_SHOCK -> {
            drawCircle(ArtFireMid, s * 0.33f, Offset(cx, cy), style = thin)
            drawFlame(cx, cy, s * 0.72f, ArtFireCore, ArtCrimsonBright)
        }
        SpellGlyph.FROST_SHOCK -> {
            drawCircle(ArtFrostBright, s * 0.33f, Offset(cx, cy), style = thin)
            drawStar(cx, cy, s * 0.28f, s * 0.09f, 6, Color.White, ArtFrostMid)
        }
        SpellGlyph.STORMSTRIKE -> {
            // Twin crossed storm axes crackling with electric sapphire lightning!
            drawLine(ArtGoldDeep, Offset(cx - s * 0.28f, cy + s * 0.30f), Offset(cx + s * 0.26f, cy - s * 0.28f), stroke.width, StrokeCap.Round)
            drawLine(ArtGoldDeep, Offset(cx + s * 0.28f, cy + s * 0.30f), Offset(cx - s * 0.26f, cy - s * 0.28f), stroke.width, StrokeCap.Round)
            drawLightning(cx, cy, s * 0.72f, Color.White, ArtFrostMid)
        }
        SpellGlyph.LAVA_LASH -> {
            // Curving molten orange-red magma whip
            val whip = Path().apply {
                moveTo(cx - s * 0.32f, cy + s * 0.28f)
                cubicTo(cx - s * 0.30f, cy - s * 0.34f, cx + s * 0.34f, cy - s * 0.30f, cx + s * 0.24f, cy + s * 0.16f)
            }
            drawPath(whip, brush = Brush.linearGradient(listOf(ArtFireDeep, ArtFireMid, ArtFireCore)), style = Stroke(s * 0.11f, cap = StrokeCap.Round))
            drawSparkle(cx + s * 0.24f, cy + s * 0.18f, s * 0.11f, ArtFireCore)
        }
        SpellGlyph.WINDFURY -> {
            // Swirling emerald-white cyclone funnel
            drawArc(Color.White, 190f, 160f, false, Offset(cx - s * 0.34f, cy - s * 0.32f), Size(s * 0.68f, s * 0.24f), style = stroke)
            drawArc(ArtFrostBright, 190f, 160f, false, Offset(cx - s * 0.26f, cy - s * 0.10f), Size(s * 0.52f, s * 0.22f), style = stroke)
            drawArc(ArtNatureBright, 190f, 160f, false, Offset(cx - s * 0.16f, cy + s * 0.12f), Size(s * 0.32f, s * 0.20f), style = stroke)
        }
        SpellGlyph.CHAIN_HEAL -> {
            // Flowing golden-emerald liquid healing ribbon across 3 orbs
            val arc = Path().apply {
                moveTo(cx - s * 0.30f, cy + s * 0.16f)
                quadraticTo(cx, cy - s * 0.30f, cx + s * 0.30f, cy + s * 0.16f)
            }
            drawPath(arc, brush = Brush.horizontalGradient(listOf(ArtNatureBright, ArtHolyBright, ArtNatureBright)), style = stroke)
            drawCircle(Color.White, s * 0.08f, Offset(cx - s * 0.30f, cy + s * 0.16f))
            drawCircle(ArtHolyBright, s * 0.10f, Offset(cx, cy - s * 0.08f))
            drawCircle(Color.White, s * 0.08f, Offset(cx + s * 0.30f, cy + s * 0.16f))
        }
        SpellGlyph.HEALING_WAVE -> {
            // Cresting turquoise ocean healing wave
            val wave = Path().apply {
                moveTo(cx - s * 0.34f, cy + s * 0.22f)
                cubicTo(cx - s * 0.24f, cy - s * 0.36f, cx + s * 0.22f, cy - s * 0.32f, cx + s * 0.26f, cy - s * 0.04f)
                cubicTo(cx + s * 0.08f, cy - s * 0.12f, cx + s * 0.04f, cy + s * 0.12f, cx + s * 0.34f, cy + s * 0.24f)
                close()
            }
            drawPath(wave, brush = Brush.linearGradient(listOf(ArtFrostBright, ArtNatureMid, Color(0xFF065F46))))
        }
        SpellGlyph.RIPTIDE -> {
            drawDroplet(cx, cy, s * 0.22f, ArtFrostBright, ArtNatureMid)
            drawArc(ArtFrostBright, 20f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.12f), Size(s * 0.68f, s * 0.44f), style = thin)
        }
        SpellGlyph.TOTEM_FIRE -> {
            drawRoundRect(ArtGoldDeep, Offset(cx - s * 0.11f, cy - s * 0.08f), Size(s * 0.22f, s * 0.42f), CornerRadius(s * 0.05f, s * 0.05f))
            drawFlame(cx, cy - s * 0.16f, s * 0.56f, ArtFireCore, ArtFireMid)
        }
        SpellGlyph.TOTEM_AIR -> {
            drawRoundRect(ArtSteelDark, Offset(cx - s * 0.11f, cy - s * 0.08f), Size(s * 0.22f, s * 0.42f), CornerRadius(s * 0.05f, s * 0.05f))
            drawArc(ArtFrostBright, 180f, 200f, false, Offset(cx - s * 0.28f, cy - s * 0.34f), Size(s * 0.56f, s * 0.30f), style = stroke)
        }
        SpellGlyph.TOTEM_WATER -> {
            drawRoundRect(ArtFrostDeep, Offset(cx - s * 0.11f, cy - s * 0.08f), Size(s * 0.22f, s * 0.42f), CornerRadius(s * 0.05f, s * 0.05f))
            drawDroplet(cx, cy - s * 0.18f, s * 0.15f, ArtFrostBright, ArtFrostMid)
        }
        SpellGlyph.TOTEM_EARTH -> {
            drawRoundRect(Color(0xFF5C3A18), Offset(cx - s * 0.11f, cy - s * 0.14f), Size(s * 0.22f, s * 0.46f), CornerRadius(s * 0.05f, s * 0.05f))
            drawLine(ArtGoldBright, Offset(cx - s * 0.28f, cy - s * 0.06f), Offset(cx + s * 0.28f, cy - s * 0.06f), stroke.width, StrokeCap.Round)
            drawLine(ArtGoldMid, Offset(cx - s * 0.22f, cy + s * 0.12f), Offset(cx + s * 0.22f, cy + s * 0.12f), stroke.width, StrokeCap.Round)
        }
        SpellGlyph.GHOST_WOLF -> {
            // Ethereal glowing icy-blue spectral wolf head
            val wolf = Path().apply {
                moveTo(cx - s * 0.24f, cy - s * 0.32f)
                lineTo(cx - s * 0.06f, cy - s * 0.16f)
                lineTo(cx + s * 0.06f, cy - s * 0.16f)
                lineTo(cx + s * 0.24f, cy - s * 0.32f)
                lineTo(cx + s * 0.26f, cy + s * 0.06f)
                lineTo(cx, cy + s * 0.34f)
                lineTo(cx - s * 0.26f, cy + s * 0.06f)
                close()
            }
            drawPath(wolf, brush = Brush.verticalGradient(listOf(ArtFrostBright, ArtFrostMid.copy(alpha = 0.7f), ArtFrostDeep)))
            drawCircle(Color.White, s * 0.045f, Offset(cx - s * 0.09f, cy - s * 0.02f))
            drawCircle(Color.White, s * 0.045f, Offset(cx + s * 0.09f, cy - s * 0.02f))
        }
        SpellGlyph.LIGHTNING_SHIELD -> {
            drawCircle(ArtFrostMid.copy(alpha = 0.65f), s * 0.28f, Offset(cx, cy), style = thin)
            for (i in 0 until 3) {
                val a = (i * 120.0 - 90.0) * PI / 180.0
                val p = Offset(cx + (cos(a) * s * 0.28f).toFloat(), cy + (sin(a) * s * 0.28f).toFloat())
                drawCircle(Brush.radialGradient(listOf(Color.White, ArtFrostMid), p, s * 0.11f), s * 0.095f, p)
            }
        }

        // =========================================================================
        // WARLOCK (17 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.WRACK -> {
            // WoW Forever Affliction capstone: twisting purple-fel agony chains accelerating DoTs!
            drawArc(ArtShadowBright, 20f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = stroke)
            drawArc(ArtFelBright, 200f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = stroke)
            drawStar(cx, cy, s * 0.24f, s * 0.08f, 6, Color.White, ArtShadowMid)
        }
        SpellGlyph.CORRUPTION -> {
            drawSkullBase(cx, cy - s * 0.04f, s * 0.78f, ArtShadowBright, ArtFelBright)
            drawDroplet(cx - s * 0.18f, cy + s * 0.24f, s * 0.07f, ArtShadowBright, ArtShadowDeep)
            drawDroplet(cx + s * 0.16f, cy + s * 0.26f, s * 0.065f, ArtFelBright, ArtShadowDeep)
        }
        SpellGlyph.BANE_OF_AGONY -> {
            // Jagged crimson-violet torment pentagram rune
            drawStar(cx, cy, s * 0.36f, s * 0.13f, 5, ArtCrimsonBright, ArtShadowDeep)
            drawCircle(ArtShadowBright, s * 0.34f, Offset(cx, cy), style = thin)
        }
        SpellGlyph.SIPHON_LIFE -> {
            // Vivid fel-emerald orb draining life wisps inward
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtFelBright, ArtFelDeep), Offset(cx, cy), s * 0.22f), s * 0.20f, Offset(cx, cy))
            drawArc(ArtFelBright, 0f, 120f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
            drawArc(ArtNatureBright, 180f, 120f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
        }
        SpellGlyph.IMMOLATE -> {
            drawFlame(cx, cy, s * 0.96f, ArtFireCore, ArtFireMid)
            drawArc(ArtFelBright, 20f, 140f, false, Offset(cx - s * 0.34f, cy + s * 0.02f), Size(s * 0.68f, s * 0.34f), style = thin)
        }
        SpellGlyph.INCINERATE -> {
            // Sweeping wave of blazing brimstone flames
            val wave = Path().apply {
                moveTo(cx - s * 0.36f, cy + s * 0.26f)
                quadraticTo(cx - s * 0.18f, cy - s * 0.38f, cx + s * 0.36f, cy - s * 0.18f)
                quadraticTo(cx + s * 0.10f, cy + s * 0.02f, cx + s * 0.26f, cy + s * 0.26f)
                close()
            }
            drawPath(wave, brush = Brush.linearGradient(listOf(ArtFireDeep, ArtFireMid, ArtFireCore)))
        }
        SpellGlyph.CONFLAGRATE -> {
            drawStar(cx, cy, s * 0.40f, s * 0.18f, 9, ArtFireCore, ArtCrimsonDeep)
            drawCircle(Color.White, s * 0.12f, Offset(cx, cy))
        }
        SpellGlyph.SHADOWBURN -> {
            drawFlame(cx, cy, s * 0.94f, ArtArcaneBright, ArtShadowDeep)
            drawSparkle(cx, cy + s * 0.06f, s * 0.12f, Color.White)
        }
        SpellGlyph.CHAOS_BOLT -> {
            // Snarling neon-fel green dragon bolt crackling with dark energy!
            val bolt = Path().apply {
                moveTo(cx - s * 0.36f, cy + s * 0.30f)
                quadraticTo(cx - s * 0.18f, cy - s * 0.24f, cx + s * 0.34f, cy - s * 0.28f)
                lineTo(cx + s * 0.16f, cy)
                lineTo(cx + s * 0.30f, cy + s * 0.12f)
                quadraticTo(cx - s * 0.06f, cy + s * 0.28f, cx - s * 0.36f, cy + s * 0.30f)
                close()
            }
            drawPath(bolt, brush = Brush.linearGradient(listOf(ArtFelDeep, ArtFelMid, ArtFelBright)))
            drawCircle(ArtInk, s * 0.055f, Offset(cx + s * 0.10f, cy - s * 0.12f))
            drawCircle(ArtFireCore, s * 0.03f, Offset(cx + s * 0.10f, cy - s * 0.12f))
        }
        SpellGlyph.DRAIN_LIFE -> {
            val beam = Path().apply {
                moveTo(cx - s * 0.34f, cy - s * 0.20f)
                quadraticTo(cx, cy + s * 0.12f, cx + s * 0.34f, cy - s * 0.16f)
                lineTo(cx + s * 0.34f, cy + s * 0.16f)
                quadraticTo(cx, cy - s * 0.04f, cx - s * 0.34f, cy + s * 0.22f)
                close()
            }
            drawPath(beam, brush = Brush.horizontalGradient(listOf(ArtFelBright, ArtNatureMid, ArtCrimsonBright)))
        }
        SpellGlyph.DRAIN_SOUL -> {
            // Glowing amethyst soul shard drawing ghostly wisps
            val shard = Path().apply {
                moveTo(cx, cy - s * 0.34f); lineTo(cx + s * 0.20f, cy); lineTo(cx, cy + s * 0.34f); lineTo(cx - s * 0.20f, cy); close()
            }
            drawPath(shard, brush = Brush.verticalGradient(listOf(Color.White, ArtShadowBright, ArtShadowDeep)))
            drawArc(ArtFrostBright, 150f, 120f, false, Offset(cx - s * 0.36f, cy - s * 0.26f), Size(s * 0.72f, s * 0.52f), style = thin)
        }
        SpellGlyph.LIFE_TAP -> {
            // Crimson blood drop turning into sapphire mana spark
            drawDroplet(cx - s * 0.14f, cy + s * 0.06f, s * 0.16f, ArtCrimsonBright, ArtCrimsonDeep)
            drawStar(cx + s * 0.16f, cy - s * 0.10f, s * 0.19f, s * 0.07f, 4, Color.White, ArtFrostMid)
        }
        SpellGlyph.FEAR -> {
            // Screaming ghostly violet visage
            drawCircle(Brush.radialGradient(listOf(ArtArcaneBright, ArtShadowMid, ArtInk), Offset(cx, cy), s * 0.32f), s * 0.28f, Offset(cx, cy))
            drawCircle(ArtInk, s * 0.065f, Offset(cx - s * 0.10f, cy - s * 0.06f))
            drawCircle(ArtInk, s * 0.065f, Offset(cx + s * 0.10f, cy - s * 0.06f))
            drawOval(ArtInk, Offset(cx - s * 0.08f, cy + s * 0.06f), Size(s * 0.16f, s * 0.18f))
        }
        SpellGlyph.DEATH_COIL -> {
            drawSkullBase(cx + s * 0.06f, cy - s * 0.06f, s * 0.72f, ArtFelBright, ArtInk)
            drawArc(ArtFelMid, 100f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.26f), Size(s * 0.64f, s * 0.60f), style = stroke)
        }
        SpellGlyph.DEMONIC_SACRIFICE -> {
            drawCircle(ArtCrimsonBright, s * 0.34f, Offset(cx, cy), style = thin)
            drawFlame(cx, cy, s * 0.68f, ArtFelBright, ArtCrimsonDeep)
        }
        SpellGlyph.SOUL_LINK -> {
            drawCircle(ArtShadowBright, s * 0.18f, Offset(cx - s * 0.14f, cy), style = stroke)
            drawCircle(ArtGoldBright, s * 0.18f, Offset(cx + s * 0.14f, cy), style = stroke)
        }
        SpellGlyph.HELLFIRE -> {
            drawCircle(ArtFireMid, s * 0.34f, Offset(cx, cy), style = stroke)
            drawStar(cx, cy, s * 0.30f, s * 0.12f, 6, ArtFireCore, ArtCrimsonDeep)
        }

        // =========================================================================
        // DRUID (22 UNIQUE WOW FOREVER ICONS)
        // =========================================================================
        SpellGlyph.WRATH -> {
            // Radiant solar-emerald nature bolt
            drawStar(cx + s * 0.08f, cy - s * 0.08f, s * 0.28f, s * 0.10f, 6, ArtHolyBright, ArtNatureMid)
            drawLine(Brush.linearGradient(listOf(ArtNatureDeep, ArtNatureBright, Color.White)), Offset(cx - s * 0.34f, cy + s * 0.32f), Offset(cx + s * 0.10f, cy - s * 0.10f), stroke.width, StrokeCap.Round)
        }
        SpellGlyph.STARFIRE -> {
            // Blazing silver-violet celestial moonbeam pillar!
            drawLine(Brush.verticalGradient(listOf(Color.White, ArtArcaneBright, ArtFrostMid.copy(alpha = 0.3f))), Offset(cx, cy - s * 0.38f), Offset(cx, cy + s * 0.38f), s * 0.22f, StrokeCap.Round)
            drawStar(cx, cy, s * 0.32f, s * 0.10f, 4, Color.White, ArtArcaneBright)
        }
        SpellGlyph.MOONFIRE -> {
            val moon = Path().apply {
                moveTo(cx + s * 0.12f, cy - s * 0.34f)
                cubicTo(cx - s * 0.32f, cy - s * 0.30f, cx - s * 0.32f, cy + s * 0.16f, cx + s * 0.12f, cy + s * 0.20f)
                cubicTo(cx - s * 0.10f, cy + s * 0.08f, cx - s * 0.10f, cy - s * 0.22f, cx + s * 0.12f, cy - s * 0.34f)
                close()
            }
            drawPath(moon, brush = Brush.verticalGradient(listOf(Color.White, ArtFrostMid)))
            drawSparkle(cx + s * 0.16f, cy + s * 0.14f, s * 0.13f, ArtArcaneBright)
            drawSparkle(cx + s * 0.26f, cy - s * 0.08f, s * 0.08f, Color.White)
        }
        SpellGlyph.INSECT_SWARM -> {
            listOf(
                Offset(cx - s * 0.20f, cy - s * 0.16f),
                Offset(cx + s * 0.18f, cy - s * 0.18f),
                Offset(cx, cy),
                Offset(cx - s * 0.18f, cy + s * 0.20f),
                Offset(cx + s * 0.20f, cy + s * 0.16f),
            ).forEach { p ->
                drawCircle(ArtFelBright, s * 0.055f, p)
                drawCircle(ArtNatureDeep, s * 0.025f, p)
            }
        }
        SpellGlyph.MOONKIN_FORM -> {
            // Horned owl-moon silhouette
            drawCircle(Brush.radialGradient(listOf(ArtGoldBright, Color(0xFF6B4423)), Offset(cx, cy + s * 0.04f), s * 0.26f), s * 0.24f, Offset(cx, cy + s * 0.04f))
            drawArc(ArtFrostBright, 200f, 140f, false, Offset(cx - s * 0.32f, cy - s * 0.36f), Size(s * 0.64f, s * 0.32f), style = stroke)
            drawCircle(ArtHolyBright, s * 0.055f, Offset(cx - s * 0.09f, cy))
            drawCircle(ArtHolyBright, s * 0.055f, Offset(cx + s * 0.09f, cy))
        }
        SpellGlyph.SHRED -> {
            // Three blazing orange-gold feral cat claw gashes tearing diagonally
            for (i in -1..1) {
                val off = i * s * 0.15f
                drawLine(Brush.linearGradient(listOf(ArtFireCore, ArtFireMid, ArtCrimsonDeep)), Offset(cx - s * 0.26f + off, cy - s * 0.26f), Offset(cx + s * 0.16f + off, cy + s * 0.28f), stroke.width * 1.05f, StrokeCap.Round)
            }
        }
        SpellGlyph.RIP -> {
            for (i in -1..1) {
                val off = i * s * 0.14f
                drawLine(ArtCrimsonBright, Offset(cx + s * 0.22f + off * 0.5f, cy - s * 0.28f), Offset(cx - s * 0.22f + off * 0.5f, cy + s * 0.24f), stroke.width, StrokeCap.Round)
            }
            drawDroplet(cx + s * 0.18f, cy + s * 0.26f, s * 0.08f, ArtCrimsonBright, ArtCrimsonDeep)
        }
        SpellGlyph.PRIMAL_BITE -> {
            // Savage snapping golden-crimson feral jaws
            val upper = Path().apply { moveTo(cx - s * 0.28f, cy - s * 0.22f); lineTo(cx - s * 0.14f, cy + s * 0.04f); lineTo(cx, cy - s * 0.18f); lineTo(cx + s * 0.14f, cy + s * 0.04f); lineTo(cx + s * 0.28f, cy - s * 0.22f); close() }
            val lower = Path().apply { moveTo(cx - s * 0.24f, cy + s * 0.28f); lineTo(cx - s * 0.10f, cy + s * 0.06f); lineTo(cx, cy + s * 0.24f); lineTo(cx + s * 0.10f, cy + s * 0.06f); lineTo(cx + s * 0.24f, cy + s * 0.28f); close() }
            drawPath(upper, color = Color.White)
            drawPath(lower, color = ArtGoldBright)
        }
        SpellGlyph.PROWL -> {
            // Glowing amber panther eyes in midnight shadow
            drawCircle(ArtInk.copy(alpha = 0.8f), s * 0.32f, Offset(cx, cy))
            val eyeL = Path().apply { moveTo(cx - s * 0.26f, cy - s * 0.04f); quadraticTo(cx - s * 0.14f, cy - s * 0.14f, cx - s * 0.04f, cy + s * 0.02f); quadraticTo(cx - s * 0.16f, cy + s * 0.10f, cx - s * 0.26f, cy - s * 0.04f); close() }
            val eyeR = Path().apply { moveTo(cx + s * 0.26f, cy - s * 0.04f); quadraticTo(cx + s * 0.14f, cy - s * 0.14f, cx + s * 0.04f, cy + s * 0.02f); quadraticTo(cx + s * 0.16f, cy + s * 0.10f, cx + s * 0.26f, cy - s * 0.04f); close() }
            drawPath(eyeL, color = ArtGoldBright)
            drawPath(eyeR, color = ArtGoldBright)
        }
        SpellGlyph.LACERATE -> {
            // Heavy bear gouges bleeding across armor
            for (i in -1..1) {
                val y = cy + i * s * 0.15f
                drawLine(ArtCrimsonBright, Offset(cx - s * 0.32f, y - s * 0.08f), Offset(cx + s * 0.32f, y + s * 0.08f), stroke.width, StrokeCap.Round)
            }
        }
        SpellGlyph.MAUL -> {
            // Crushing russet-amber bear paw slamming down
            drawCircle(Brush.radialGradient(listOf(ArtGoldMid, Color(0xFF5C2E14)), Offset(cx, cy + s * 0.10f), s * 0.20f), s * 0.18f, Offset(cx, cy + s * 0.10f))
            listOf(-0.22f to -0.06f, -0.08f to -0.22f, 0.08f to -0.22f, 0.22f to -0.06f).forEach { (dx, dy) ->
                drawCircle(ArtGoldBright, s * 0.08f, Offset(cx + s * dx, cy + s * dy))
            }
        }
        SpellGlyph.BARKSKIN -> {
            drawShieldBase(cx, cy, s * 0.92f, Color(0xFF6B4423), Color(0xFF2D190A), ArtNatureBright, stroke)
            drawLine(ArtNatureBright, Offset(cx, cy - s * 0.24f), Offset(cx, cy + s * 0.24f), thin.width, StrokeCap.Round)
            drawLine(ArtNatureMid, Offset(cx, cy), Offset(cx + s * 0.14f, cy - s * 0.12f), thin.width, StrokeCap.Round)
            drawLine(ArtNatureMid, Offset(cx, cy + s * 0.06f), Offset(cx - s * 0.14f, cy - s * 0.06f), thin.width, StrokeCap.Round)
        }
        SpellGlyph.BLOOM -> {
            // WoW Forever Restoration signature: luminous unfolding lotus blossom with golden pollen!
            for (i in 0 until 6) {
                val a = (i * 60.0 - 90.0) * PI / 180.0
                val px = cx + (cos(a) * s * 0.18f).toFloat()
                val py = cy + (sin(a) * s * 0.18f).toFloat()
                drawCircle(Brush.radialGradient(listOf(Color(0xFFFFD6EC), ArtNatureBright, ArtNatureDeep), Offset(px, py), s * 0.16f), s * 0.14f, Offset(px, py))
            }
            drawCircle(ArtHolyBright, s * 0.11f, Offset(cx, cy))
        }
        SpellGlyph.WILD_GROWTH -> {
            // Branching emerald vines with 3 blooming golden buds
            drawLine(ArtNatureMid, Offset(cx, cy + s * 0.34f), Offset(cx, cy - s * 0.14f), stroke.width, StrokeCap.Round)
            drawLine(ArtNatureMid, Offset(cx, cy + s * 0.10f), Offset(cx - s * 0.24f, cy - s * 0.12f), thin.width, StrokeCap.Round)
            drawLine(ArtNatureMid, Offset(cx, cy + s * 0.10f), Offset(cx + s * 0.24f, cy - s * 0.12f), thin.width, StrokeCap.Round)
            drawCircle(ArtHolyBright, s * 0.09f, Offset(cx, cy - s * 0.22f))
            drawCircle(ArtNatureBright, s * 0.08f, Offset(cx - s * 0.24f, cy - s * 0.14f))
            drawCircle(ArtNatureBright, s * 0.08f, Offset(cx + s * 0.24f, cy - s * 0.14f))
        }
        SpellGlyph.SWIFTMEND -> {
            drawStar(cx, cy, s * 0.36f, s * 0.14f, 4, Color.White, ArtNatureBright)
            drawCircle(ArtHolyBright, s * 0.11f, Offset(cx, cy))
        }
        SpellGlyph.REJUVENATION -> {
            val leaf = Path().apply {
                moveTo(cx + s * 0.30f, cy - s * 0.30f)
                quadraticTo(cx + s * 0.26f, cy + s * 0.26f, cx - s * 0.26f, cy + s * 0.26f)
                quadraticTo(cx - s * 0.26f, cy - s * 0.26f, cx + s * 0.30f, cy - s * 0.30f)
                close()
            }
            drawPath(leaf, brush = Brush.linearGradient(listOf(ArtNatureBright, ArtNatureDeep)))
            drawDroplet(cx, cy, s * 0.12f, Color.White, ArtFrostMid)
        }
        SpellGlyph.REGROWTH -> {
            drawLine(ArtNatureBright, Offset(cx, cy + s * 0.32f), Offset(cx, cy - s * 0.10f), stroke.width, StrokeCap.Round)
            drawCircle(ArtNatureBright, s * 0.13f, Offset(cx - s * 0.14f, cy - s * 0.10f))
            drawCircle(ArtNatureMid, s * 0.13f, Offset(cx + s * 0.14f, cy - s * 0.16f))
            drawSparkle(cx, cy + s * 0.24f, s * 0.10f, ArtHolyBright)
        }
        SpellGlyph.HEALING_TOUCH -> {
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtNatureBright, ArtNatureDeep), Offset(cx, cy), s * 0.28f), s * 0.26f, Offset(cx, cy))
            drawArc(ArtHolyBright, 20f, 140f, false, Offset(cx - s * 0.34f, cy - s * 0.08f), Size(s * 0.68f, s * 0.44f), style = stroke)
        }
        SpellGlyph.INNERVATE -> {
            // Cascading cyan-emerald mana starlight
            drawLine(ArtFrostBright, Offset(cx - s * 0.14f, cy - s * 0.32f), Offset(cx - s * 0.14f, cy + s * 0.32f), thin.width, StrokeCap.Round)
            drawLine(Color.White, Offset(cx, cy - s * 0.36f), Offset(cx, cy + s * 0.36f), stroke.width, StrokeCap.Round)
            drawLine(ArtNatureBright, Offset(cx + s * 0.14f, cy - s * 0.32f), Offset(cx + s * 0.14f, cy + s * 0.32f), thin.width, StrokeCap.Round)
            drawSparkle(cx, cy, s * 0.16f, Color.White)
        }
        SpellGlyph.ENTANGLING_ROOTS -> {
            for (i in -1..1) {
                val root = Path().apply {
                    moveTo(cx + i * s * 0.16f, cy + s * 0.34f)
                    cubicTo(cx + (i - 0.8f) * s * 0.18f, cy + s * 0.06f, cx + (i + 0.8f) * s * 0.18f, cy - s * 0.12f, cx + i * s * 0.12f, cy - s * 0.34f)
                }
                drawPath(root, color = if (i == 0) ArtNatureBright else Color(0xFF7C4D25), style = stroke)
            }
        }
        SpellGlyph.CAT_FORM -> {
            // Sleek amber panther head silhouette
            val cat = Path().apply {
                moveTo(cx - s * 0.24f, cy - s * 0.32f)
                lineTo(cx - s * 0.08f, cy - s * 0.18f)
                lineTo(cx + s * 0.08f, cy - s * 0.18f)
                lineTo(cx + s * 0.24f, cy - s * 0.32f)
                lineTo(cx + s * 0.26f, cy + s * 0.08f)
                lineTo(cx, cy + s * 0.30f)
                lineTo(cx - s * 0.26f, cy + s * 0.08f)
                close()
            }
            drawPath(cat, brush = Brush.verticalGradient(listOf(ArtFireMid, ArtGoldDeep)))
            drawCircle(ArtNatureBright, s * 0.045f, Offset(cx - s * 0.09f, cy - s * 0.02f))
            drawCircle(ArtNatureBright, s * 0.045f, Offset(cx + s * 0.09f, cy - s * 0.02f))
        }
        SpellGlyph.BEAR_FORM -> {
            // Powerful grizzly bear head with round ears
            drawCircle(Color(0xFF6B3D1B), s * 0.10f, Offset(cx - s * 0.22f, cy - s * 0.22f))
            drawCircle(Color(0xFF6B3D1B), s * 0.10f, Offset(cx + s * 0.22f, cy - s * 0.22f))
            drawCircle(Brush.radialGradient(listOf(ArtGoldMid, Color(0xFF4A250C)), Offset(cx, cy), s * 0.28f), s * 0.26f, Offset(cx, cy + s * 0.02f))
            drawCircle(ArtGoldBright, s * 0.04f, Offset(cx - s * 0.09f, cy - s * 0.04f))
            drawCircle(ArtGoldBright, s * 0.04f, Offset(cx + s * 0.09f, cy - s * 0.04f))
            drawCircle(ArtInk, s * 0.06f, Offset(cx, cy + s * 0.10f))
        }
        SpellGlyph.DEVOURING_PLAGUE -> {
            // Virulent violet-emerald plague skull oozing toxic miasma rings
            drawCircle(Brush.radialGradient(listOf(ArtFelBright.copy(alpha = 0.50f), Color.Transparent), Offset(cx, cy), s * 0.40f), s * 0.40f, Offset(cx, cy))
            drawSkullBase(cx, cy - s * 0.02f, s * 0.72f, ArtShadowBright, ArtFelBright)
            drawDroplet(cx - s * 0.22f, cy + s * 0.24f, s * 0.09f, ArtFelBright, ArtFelDeep)
            drawDroplet(cx + s * 0.22f, cy + s * 0.22f, s * 0.08f, ArtShadowBright, ArtShadowDeep)
        }
        SpellGlyph.VAMPIRIC_EMBRACE -> {
            // Crimson-violet shadow wings embracing a glowing heart orb
            drawArc(ArtShadowBright, 110f, 140f, false, Offset(cx - s * 0.36f, cy - s * 0.26f), Size(s * 0.40f, s * 0.52f), style = stroke)
            drawArc(ArtShadowBright, -70f, 140f, false, Offset(cx - s * 0.04f, cy - s * 0.26f), Size(s * 0.40f, s * 0.52f), style = stroke)
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtCrimsonBright, ArtShadowDeep), Offset(cx, cy), s * 0.18f), s * 0.16f, Offset(cx, cy))
        }
        SpellGlyph.HOLY_FIRE -> {
            // Searing pillar of golden-white celestial flame descending from above
            drawLine(ArtHolyBright, Offset(cx, cy - s * 0.36f), Offset(cx, cy + s * 0.08f), stroke.width * 1.4f, StrokeCap.Round)
            drawFlame(cx, cy + s * 0.04f, s * 0.84f, Color.White, ArtGoldBright)
        }
        SpellGlyph.RAGE_OF_FARSEER -> {
            // Electrified storm-spirit wolf totem blazing with golden lightning
            drawCircle(Brush.radialGradient(listOf(ArtFrostBright.copy(alpha = 0.55f), Color.Transparent), Offset(cx, cy), s * 0.42f), s * 0.42f, Offset(cx, cy))
            drawLightning(cx - s * 0.14f, cy, s * 0.72f, Color.White, ArtGoldBright)
            drawLightning(cx + s * 0.14f, cy, s * 0.72f, ArtFrostBright, ArtFrostMid)
            drawStar(cx, cy, s * 0.18f, s * 0.07f, 4, Color.White, ArtGoldBright)
        }
        SpellGlyph.WATER_SHIELD -> {
            // Three orbiting luminous aqua water droplets around a frost shield orb
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtFrostBright, ArtFrostDeep), Offset(cx, cy), s * 0.22f), s * 0.20f, Offset(cx, cy))
            drawCircle(ArtFrostBright.copy(alpha = 0.7f), s * 0.34f, Offset(cx, cy), style = thin)
            drawDroplet(cx, cy - s * 0.30f, s * 0.09f, Color.White, ArtFrostMid)
            drawDroplet(cx - s * 0.26f, cy + s * 0.20f, s * 0.09f, ArtFrostBright, ArtFrostDeep)
            drawDroplet(cx + s * 0.26f, cy + s * 0.20f, s * 0.09f, ArtFrostBright, ArtFrostDeep)
        }
        SpellGlyph.CALL_OF_ELEMENTS -> {
            // Four-element shaman ring (Fire top, Water right, Earth bottom, Air left)
            drawCircle(ArtGoldBright.copy(alpha = 0.65f), s * 0.28f, Offset(cx, cy), style = thin)
            drawCircle(ArtFireMid, s * 0.10f, Offset(cx, cy - s * 0.26f))
            drawCircle(ArtFrostBright, s * 0.10f, Offset(cx + s * 0.26f, cy))
            drawCircle(ArtNatureBright, s * 0.10f, Offset(cx, cy + s * 0.26f))
            drawCircle(Color.White, s * 0.10f, Offset(cx - s * 0.26f, cy))
            drawSparkle(cx, cy, s * 0.13f, ArtGoldBright)
        }
        SpellGlyph.FIRE_NOVA -> {
            // Explosive molten starburst radiating flame tongues outward
            drawStar(cx, cy, s * 0.38f, s * 0.16f, 8, ArtFireCore, ArtFireMid)
            drawCircle(Color.White, s * 0.12f, Offset(cx, cy))
        }
        SpellGlyph.ELEMENTAL_MASTERY -> {
            // Radiant storm-and-fire elemental cyclone crest
            drawArc(ArtFrostBright, -30f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = stroke)
            drawArc(ArtFireMid, 150f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = stroke)
            drawLightning(cx, cy, s * 0.64f, Color.White, ArtGoldBright)
        }
        SpellGlyph.SOUL_FIRE -> {
            // Blazing violet-edged inferno meteor fueled by a soul shard
            drawFlame(cx, cy, s * 0.96f, ArtFireCore, ArtFireMid)
            val shard = Path().apply {
                moveTo(cx, cy - s * 0.14f); lineTo(cx + s * 0.12f, cy + s * 0.06f); lineTo(cx, cy + s * 0.24f); lineTo(cx - s * 0.12f, cy + s * 0.06f); close()
            }
            drawPath(shard, brush = Brush.verticalGradient(listOf(Color.White, ArtShadowBright, ArtShadowDeep)))
        }
        SpellGlyph.RAIN_OF_FIRE -> {
            // Three falling blazing green-orange fire meteors streaking diagonally
            for (i in -1..1) {
                val ox = cx + i * s * 0.20f
                val oy = cy + (if (i == 0) s * 0.08f else -s * 0.04f)
                drawLine(ArtFireCore, Offset(ox + s * 0.12f, oy - s * 0.22f), Offset(ox - s * 0.06f, oy + s * 0.12f), stroke.width * 0.85f, StrokeCap.Round)
                drawCircle(ArtFireMid, s * 0.075f, Offset(ox - s * 0.06f, oy + s * 0.14f))
            }
        }
        SpellGlyph.BANE_OF_HAVOC -> {
            // Twin linked crimson-purple chaos runes echoing across two targets
            drawLine(ArtShadowBright, Offset(cx - s * 0.22f, cy), Offset(cx + s * 0.22f, cy), stroke.width, StrokeCap.Round)
            drawCircle(ArtCrimsonBright, s * 0.14f, Offset(cx - s * 0.22f, cy))
            drawCircle(ArtShadowBright, s * 0.14f, Offset(cx + s * 0.22f, cy))
            drawSparkle(cx, cy, s * 0.12f, ArtGoldBright)
        }
        SpellGlyph.RAKE -> {
            // Three sharp parallel crimson cat-claw bleed slashes
            for (i in -1..1) {
                val shift = i * s * 0.16f
                drawLine(ArtCrimsonBright, Offset(cx - s * 0.24f + shift, cy - s * 0.26f), Offset(cx + s * 0.14f + shift, cy + s * 0.26f), stroke.width * 0.9f, StrokeCap.Round)
            }
            drawDroplet(cx + s * 0.20f, cy + s * 0.24f, s * 0.08f, ArtCrimsonBright, ArtCrimsonDeep)
        }
        SpellGlyph.FEROCIOUS_BITE -> {
            // Savage golden-crimson sabertooth jaws clamping shut
            val topJaw = Path().apply {
                moveTo(cx - s * 0.30f, cy - s * 0.24f); lineTo(cx - s * 0.14f, cy - s * 0.02f); lineTo(cx, cy - s * 0.22f)
                lineTo(cx + s * 0.14f, cy - s * 0.02f); lineTo(cx + s * 0.30f, cy - s * 0.24f); close()
            }
            val botJaw = Path().apply {
                moveTo(cx - s * 0.26f, cy + s * 0.26f); lineTo(cx - s * 0.10f, cy + s * 0.04f); lineTo(cx, cy + s * 0.24f)
                lineTo(cx + s * 0.10f, cy + s * 0.04f); lineTo(cx + s * 0.26f, cy + s * 0.26f); close()
            }
            drawPath(topJaw, brush = Brush.verticalGradient(listOf(Color.White, ArtGoldBright)))
            drawPath(botJaw, brush = Brush.verticalGradient(listOf(ArtFireMid, ArtCrimsonBright)))
        }
        SpellGlyph.SHIFTING_POWER -> {
            // Swirling emerald-gold feral energy refill spiral
            drawArc(ArtNatureBright, 0f, 240f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = stroke)
            drawArc(ArtGoldBright, 160f, 210f, false, Offset(cx - s * 0.20f, cy - s * 0.20f), Size(s * 0.40f, s * 0.40f), style = thin)
            drawSparkle(cx, cy, s * 0.15f, Color.White)
        }
        SpellGlyph.SWIPE -> {
            // Wide sweeping 3-claw golden-amber bear cleave arc
            drawArc(ArtFireCore, 190f, 150f, false, Offset(cx - s * 0.34f, cy - s * 0.28f), Size(s * 0.68f, s * 0.56f), style = stroke)
            drawArc(ArtGoldBright, 200f, 130f, false, Offset(cx - s * 0.24f, cy - s * 0.16f), Size(s * 0.48f, s * 0.42f), style = thin)
            drawArc(ArtCrimsonBright, 210f, 110f, false, Offset(cx - s * 0.14f, cy - s * 0.04f), Size(s * 0.28f, s * 0.28f), style = thin)
        }
        SpellGlyph.FAERIE_FIRE -> {
            // Ethereal lavender-violet starlight glow wisp
            drawCircle(Brush.radialGradient(listOf(Color.White, ArtArcaneBright, Color.Transparent), Offset(cx, cy), s * 0.38f), s * 0.38f, Offset(cx, cy))
            drawStar(cx, cy, s * 0.28f, s * 0.10f, 4, Color.White, ArtArcaneMid)
            drawCircle(ArtArcaneBright, s * 0.05f, Offset(cx - s * 0.24f, cy - s * 0.18f))
            drawCircle(ArtArcaneBright, s * 0.05f, Offset(cx + s * 0.24f, cy + s * 0.18f))
        }
        SpellGlyph.TRANQUILITY -> {
            // Serene emerald-gold rain of healing blossoms
            drawArc(ArtNatureBright, 190f, 160f, false, Offset(cx - s * 0.34f, cy - s * 0.30f), Size(s * 0.68f, s * 0.36f), style = stroke)
            drawDroplet(cx - s * 0.20f, cy + s * 0.10f, s * 0.10f, ArtNatureBright, ArtNatureDeep)
            drawDroplet(cx, cy + s * 0.20f, s * 0.12f, Color.White, ArtNatureBright)
            drawDroplet(cx + s * 0.20f, cy + s * 0.10f, s * 0.10f, ArtHolyBright, ArtGoldMid)
        }
        else -> Unit
    }
}
