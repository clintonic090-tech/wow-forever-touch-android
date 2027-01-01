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

// Rich painterly Warcraft color tokens shared across all custom spell icon art files
internal val ArtGoldBright = Color(0xFFFFF0A8)
internal val ArtGoldMid = Color(0xFFE8B54A)
internal val ArtGoldDeep = Color(0xFF8C5A1A)
internal val ArtSteelBright = Color(0xFFF3F7FC)
internal val ArtSteelMid = Color(0xFFB5C4D8)
internal val ArtSteelDark = Color(0xFF475569)
internal val ArtCrimsonBright = Color(0xFFFF6B7A)
internal val ArtCrimsonDeep = Color(0xFF8F0D1D)
internal val ArtFireCore = Color(0xFFFFF6BF)
internal val ArtFireMid = Color(0xFFFF8C1A)
internal val ArtFireDeep = Color(0xFFC42500)
internal val ArtFrostBright = Color(0xFFE0FAFF)
internal val ArtFrostMid = Color(0xFF4CD6FF)
internal val ArtFrostDeep = Color(0xFF0B5D9E)
internal val ArtArcaneBright = Color(0xFFF4D4FF)
internal val ArtArcaneMid = Color(0xFFC86BFF)
internal val ArtArcaneDeep = Color(0xFF5D1CA6)
internal val ArtShadowBright = Color(0xFFD896FF)
internal val ArtShadowMid = Color(0xFF8B36D9)
internal val ArtShadowDeep = Color(0xFF28084A)
internal val ArtFelBright = Color(0xFFC4FF66)
internal val ArtFelMid = Color(0xFF56E024)
internal val ArtFelDeep = Color(0xFF145E08)
internal val ArtNatureBright = Color(0xFFA8FFBE)
internal val ArtNatureMid = Color(0xFF34D378)
internal val ArtNatureDeep = Color(0xFF0D5930)
internal val ArtHolyBright = Color(0xFFFFFBE0)
internal val ArtHolyMid = Color(0xFFFFD866)
internal val ArtHolyDeep = Color(0xFFB87B14)
internal val ArtInk = Color(0xFF090C14)

/**
 * Renders 180+ unique, hand-crafted multi-layered Warcraft-inspired spell icons via Compose Canvas.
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
        val stroke = Stroke(width = (s * 0.075f).coerceAtLeast(1.8f), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val thinStroke = Stroke(width = (s * 0.048f).coerceAtLeast(1.3f), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val highlight = Color.White.copy(alpha = 0.94f)

        // Luminous atmospheric school halo behind every icon
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.48f), accent.copy(alpha = 0.14f), Color.Transparent),
                center = Offset(cx, cy),
                radius = s * 0.50f,
            ),
            radius = s * 0.50f,
            center = Offset(cx, cy),
        )

        when (glyph) {
            // Core Emblems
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
            SpellGlyph.HOLY_SHIELD -> drawHolyShieldCore(cx, cy, s, highlight, accent, stroke)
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

            // Rogue Unique WoW Forever Icons
            SpellGlyph.SINISTER_STRIKE -> drawSinisterStrike(cx, cy, s, stroke, thinStroke)
            SpellGlyph.EVISCERATE -> drawEviscerate(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SLICE_AND_DICE -> drawSliceAndDice(cx, cy, s, stroke, thinStroke)
            SpellGlyph.MUTILATE -> drawMutilate(cx, cy, s, stroke, thinStroke)
            SpellGlyph.DEATH_MARK -> drawDeathMark(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SHANK -> drawShank(cx, cy, s, stroke, thinStroke)
            SpellGlyph.ENVENOM -> drawEnvenom(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BACKSTAB -> drawBackstab(cx, cy, s, stroke, thinStroke)
            SpellGlyph.AMBUSH -> drawAmbush(cx, cy, s, stroke, thinStroke)
            SpellGlyph.HEMORRHAGE -> drawHemorrhage(cx, cy, s, stroke, thinStroke)
            SpellGlyph.GHOSTLY_STRIKE -> drawGhostlyStrike(cx, cy, s, stroke, thinStroke)
            SpellGlyph.RUPTURE -> drawRupture(cx, cy, s, stroke, thinStroke)
            SpellGlyph.GARROTE -> drawGarrote(cx, cy, s, stroke, thinStroke)
            SpellGlyph.GOUGE -> drawGouge(cx, cy, s, stroke, thinStroke)
            SpellGlyph.KICK -> drawKick(cx, cy, s, stroke, thinStroke)
            SpellGlyph.KIDNEY_SHOT -> drawKidneyShot(cx, cy, s, stroke, thinStroke)
            SpellGlyph.CHEAP_SHOT -> drawCheapShot(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BLADE_FLURRY -> drawBladeFlurry(cx, cy, s, stroke, thinStroke)
            SpellGlyph.ADRENALINE_RUSH -> drawAdrenalineRush(cx, cy, s, stroke, thinStroke)
            SpellGlyph.RIPOSTE -> drawRiposte(cx, cy, s, stroke, thinStroke)
            SpellGlyph.EVASION -> drawEvasion(cx, cy, s, stroke, thinStroke)
            SpellGlyph.VANISH -> drawVanish(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BLIND -> drawBlind(cx, cy, s, stroke, thinStroke)
            SpellGlyph.PREMEDITATION -> drawPremeditation(cx, cy, s, stroke, thinStroke)
            SpellGlyph.COLD_BLOOD -> drawColdBlood(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SAP -> drawSap(cx, cy, s, stroke, thinStroke)
            SpellGlyph.FEINT -> drawFeint(cx, cy, s, stroke, thinStroke)
            SpellGlyph.EXPOSE_ARMOR -> drawExposeArmor(cx, cy, s, stroke, thinStroke)

            // Warrior Unique WoW Forever Icons
            SpellGlyph.MORTAL_STRIKE -> drawMortalStrike(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BLOODTHIRST -> drawBloodthirst(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SHIELD_SLAM -> drawShieldSlam(cx, cy, s, stroke, thinStroke)
            SpellGlyph.VICTORY_RUSH -> drawVictoryRush(cx, cy, s, stroke, thinStroke)
            SpellGlyph.OVERPOWER -> drawOverpower(cx, cy, s, stroke, thinStroke)
            SpellGlyph.WHIRLWIND -> drawWhirlwind(cx, cy, s, stroke, thinStroke)
            SpellGlyph.EXECUTE -> drawExecute(cx, cy, s, stroke, thinStroke)
            SpellGlyph.CHARGE -> drawCharge(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SWEEPING_STRIKES -> drawSweepingStrikes(cx, cy, s, stroke, thinStroke)
            SpellGlyph.CLEAVE -> drawCleave(cx, cy, s, stroke, thinStroke)
            SpellGlyph.REND -> drawRend(cx, cy, s, stroke, thinStroke)
            SpellGlyph.REVENGE -> drawRevenge(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SUNDER_ARMOR -> drawSunderArmor(cx, cy, s, stroke, thinStroke)
            SpellGlyph.THUNDER_CLAP -> drawThunderClap(cx, cy, s, stroke, thinStroke)
            SpellGlyph.HAMSTRING -> drawHamstring(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BATTLE_SHOUT -> drawBattleShout(cx, cy, s, stroke, thinStroke)
            SpellGlyph.TAUNT -> drawTaunt(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SHIELD_WALL -> drawShieldWall(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BERSERKER_RAGE -> drawBerserkerRage(cx, cy, s, stroke, thinStroke)
            SpellGlyph.SLAM -> drawSlam(cx, cy, s, stroke, thinStroke)
            SpellGlyph.BLOODRAGE -> drawBloodrage(cx, cy, s, stroke, thinStroke)
            SpellGlyph.DEATH_WISH -> drawDeathWish(cx, cy, s, stroke, thinStroke)
            SpellGlyph.CONCUSSION_BLOW -> drawConcussionBlow(cx, cy, s, stroke, thinStroke)

            // Mage, Paladin, Hunter (SpellGlyphArtCasters.kt)
            SpellGlyph.ARCANE_BLAST,
            SpellGlyph.ARCANE_WRATH,
            SpellGlyph.ARCANE_MISSILES,
            SpellGlyph.ARCANE_POWER,
            SpellGlyph.FROSTFIRE_BOLT,
            SpellGlyph.ICE_LANCE,
            SpellGlyph.BLIZZARD,
            SpellGlyph.CONE_OF_COLD,
            SpellGlyph.FROST_NOVA,
            SpellGlyph.ICE_BLOCK,
            SpellGlyph.PYROBLAST,
            SpellGlyph.FIRE_BLAST,
            SpellGlyph.SCORCH,
            SpellGlyph.COMBUSTION,
            SpellGlyph.BLAST_WAVE,
            SpellGlyph.COUNTERSPELL,
            SpellGlyph.POLYMORPH,
            SpellGlyph.EVOCATION,
            SpellGlyph.HOLY_STRIKE,
            SpellGlyph.JUDGEMENT,
            SpellGlyph.UNSEALED_WRATH,
            SpellGlyph.CONSECRATION,
            SpellGlyph.HAMMER_OF_WRATH,
            SpellGlyph.HAMMER_OF_JUSTICE,
            SpellGlyph.HOLY_SHOCK,
            SpellGlyph.EXORCISM,
            SpellGlyph.SEAL_OF_COMMAND,
            SpellGlyph.SEAL_OF_RIGHTEOUSNESS,
            SpellGlyph.SEAL_OF_FURY,
            SpellGlyph.RIGHTEOUS_FURY,
            SpellGlyph.FLASH_OF_LIGHT,
            SpellGlyph.LIGHTS_VIGIL,
            SpellGlyph.DIVINE_SHIELD,
            SpellGlyph.LAY_ON_HANDS,
            SpellGlyph.BLESSING_FREEDOM,
            SpellGlyph.CLEANSE,
            SpellGlyph.SUMMON_HAWK,
            SpellGlyph.AIMED_SHOT,
            SpellGlyph.SNIPER_SHOT,
            SpellGlyph.MULTI_SHOT,
            SpellGlyph.ARCANE_SHOT,
            SpellGlyph.SERPENT_STING,
            SpellGlyph.WYVERN_STING,
            SpellGlyph.BESTIAL_WRATH,
            SpellGlyph.KILL_COMMAND,
            SpellGlyph.INTIMIDATION,
            SpellGlyph.TRUESHOT_AURA,
            SpellGlyph.RAPID_FIRE,
            SpellGlyph.HUNTERS_MARK,
            SpellGlyph.RAPTOR_STRIKE,
            SpellGlyph.MONGOOSE_BITE,
            SpellGlyph.FREEZING_TRAP,
            SpellGlyph.EXPLOSIVE_TRAP,
            SpellGlyph.CONCUSSIVE_SHOT,
            SpellGlyph.FEIGN_DEATH,
            SpellGlyph.MEND_PET,
            -> drawCasterOrRangerGlyph(glyph, cx, cy, s, highlight, accent, stroke, thinStroke)

            // Priest, Shaman, Warlock, Druid (SpellGlyphArtHybrids.kt)
            SpellGlyph.PENANCE,
            SpellGlyph.PRAYER_OF_MENDING,
            SpellGlyph.PW_SHIELD,
            SpellGlyph.POWER_INFUSION,
            SpellGlyph.RENEW,
            SpellGlyph.FLASH_HEAL,
            SpellGlyph.GREATER_HEAL,
            SpellGlyph.SMITE,
            SpellGlyph.SHADOWFORM,
            SpellGlyph.MIND_FLAY,
            SpellGlyph.MIND_BLAST,
            SpellGlyph.SW_PAIN,
            SpellGlyph.SW_DEATH,
            SpellGlyph.VAMPIRIC_TOUCH,
            SpellGlyph.DEVOURING_PLAGUE,
            SpellGlyph.VAMPIRIC_EMBRACE,
            SpellGlyph.HOLY_FIRE,
            SpellGlyph.PSYCHIC_SCREAM,
            SpellGlyph.FADE,
            SpellGlyph.CHAIN_LIGHTNING,
            SpellGlyph.LAVA_BURST,
            SpellGlyph.EARTH_SHOCK,
            SpellGlyph.FLAME_SHOCK,
            SpellGlyph.FROST_SHOCK,
            SpellGlyph.STORMSTRIKE,
            SpellGlyph.LAVA_LASH,
            SpellGlyph.WINDFURY,
            SpellGlyph.CHAIN_HEAL,
            SpellGlyph.HEALING_WAVE,
            SpellGlyph.RIPTIDE,
            SpellGlyph.TOTEM_FIRE,
            SpellGlyph.TOTEM_AIR,
            SpellGlyph.TOTEM_WATER,
            SpellGlyph.TOTEM_EARTH,
            SpellGlyph.GHOST_WOLF,
            SpellGlyph.LIGHTNING_SHIELD,
            SpellGlyph.RAGE_OF_FARSEER,
            SpellGlyph.WATER_SHIELD,
            SpellGlyph.CALL_OF_ELEMENTS,
            SpellGlyph.FIRE_NOVA,
            SpellGlyph.ELEMENTAL_MASTERY,
            SpellGlyph.WRACK,
            SpellGlyph.CORRUPTION,
            SpellGlyph.BANE_OF_AGONY,
            SpellGlyph.SIPHON_LIFE,
            SpellGlyph.IMMOLATE,
            SpellGlyph.INCINERATE,
            SpellGlyph.CONFLAGRATE,
            SpellGlyph.SHADOWBURN,
            SpellGlyph.CHAOS_BOLT,
            SpellGlyph.DRAIN_LIFE,
            SpellGlyph.DRAIN_SOUL,
            SpellGlyph.LIFE_TAP,
            SpellGlyph.FEAR,
            SpellGlyph.DEATH_COIL,
            SpellGlyph.DEMONIC_SACRIFICE,
            SpellGlyph.SOUL_LINK,
            SpellGlyph.HELLFIRE,
            SpellGlyph.SOUL_FIRE,
            SpellGlyph.RAIN_OF_FIRE,
            SpellGlyph.BANE_OF_HAVOC,
            SpellGlyph.WRATH,
            SpellGlyph.STARFIRE,
            SpellGlyph.MOONFIRE,
            SpellGlyph.INSECT_SWARM,
            SpellGlyph.MOONKIN_FORM,
            SpellGlyph.SHRED,
            SpellGlyph.RIP,
            SpellGlyph.PRIMAL_BITE,
            SpellGlyph.PROWL,
            SpellGlyph.LACERATE,
            SpellGlyph.MAUL,
            SpellGlyph.BARKSKIN,
            SpellGlyph.BLOOM,
            SpellGlyph.WILD_GROWTH,
            SpellGlyph.SWIFTMEND,
            SpellGlyph.REJUVENATION,
            SpellGlyph.REGROWTH,
            SpellGlyph.HEALING_TOUCH,
            SpellGlyph.INNERVATE,
            SpellGlyph.ENTANGLING_ROOTS,
            SpellGlyph.CAT_FORM,
            SpellGlyph.BEAR_FORM,
            SpellGlyph.RAKE,
            SpellGlyph.FEROCIOUS_BITE,
            SpellGlyph.SHIFTING_POWER,
            SpellGlyph.SWIPE,
            SpellGlyph.FAERIE_FIRE,
            SpellGlyph.TRANQUILITY,
            -> drawHybridOrDarkGlyph(glyph, cx, cy, s, highlight, accent, stroke, thinStroke)
        }
    }
}

// =========================================================================
// SHARED ART HELPERS
// =========================================================================

internal fun DrawScope.drawStar(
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

internal fun DrawScope.drawSparkle(cx: Float, cy: Float, r: Float, color: Color) {
    drawStar(cx, cy, r, r * 0.25f, 4, Color.White, color)
}

internal fun DrawScope.drawDroplet(cx: Float, cy: Float, r: Float, top: Color, bottom: Color) {
    val drop = Path().apply {
        moveTo(cx, cy - r * 1.45f)
        quadraticTo(cx + r * 1.1f, cy + r * 0.1f, cx + r * 0.78f, cy + r * 0.85f)
        quadraticTo(cx, cy + r * 1.45f, cx - r * 0.78f, cy + r * 0.85f)
        quadraticTo(cx - r * 1.1f, cy + r * 0.1f, cx, cy - r * 1.45f)
        close()
    }
    drawPath(drop, brush = Brush.verticalGradient(listOf(top, bottom)))
    drawCircle(Color.White.copy(alpha = 0.75f), r * 0.22f, Offset(cx - r * 0.22f, cy + r * 0.25f))
}

internal fun DrawScope.drawShieldBase(cx: Float, cy: Float, s: Float, top: Color, bot: Color, rim: Color, stroke: Stroke) {
    val shield = Path().apply {
        moveTo(cx, cy - s * 0.36f)
        lineTo(cx + s * 0.30f, cy - s * 0.22f)
        lineTo(cx + s * 0.26f, cy + s * 0.08f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.28f, cx, cy + s * 0.38f)
        quadraticTo(cx - s * 0.16f, cy + s * 0.28f, cx - s * 0.26f, cy + s * 0.08f)
        lineTo(cx - s * 0.30f, cy - s * 0.22f)
        close()
    }
    drawPath(shield, brush = Brush.verticalGradient(listOf(top, bot)))
    drawPath(shield, color = rim, style = stroke)
}

internal fun DrawScope.drawSkullBase(cx: Float, cy: Float, s: Float, bone: Color, eyeGlow: Color) {
    drawCircle(
        brush = Brush.radialGradient(listOf(Color.White, bone, ArtSteelDark), Offset(cx - s * 0.06f, cy - s * 0.12f), s * 0.32f),
        radius = s * 0.24f,
        center = Offset(cx, cy - s * 0.06f),
    )
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(bone, ArtSteelDark)),
        topLeft = Offset(cx - s * 0.14f, cy + s * 0.09f),
        size = Size(s * 0.28f, s * 0.19f),
        cornerRadius = CornerRadius(s * 0.06f, s * 0.06f),
    )
    // Teeth notches
    for (i in -1..1) {
        val tx = cx + i * s * 0.065f
        drawLine(ArtInk, Offset(tx, cy + s * 0.18f), Offset(tx, cy + s * 0.28f), (s * 0.028f).coerceAtLeast(1f))
    }
    // Deep sockets + glowing irises
    drawCircle(ArtInk, s * 0.07f, Offset(cx - s * 0.09f, cy - s * 0.05f))
    drawCircle(ArtInk, s * 0.07f, Offset(cx + s * 0.09f, cy - s * 0.05f))
    drawCircle(eyeGlow, s * 0.038f, Offset(cx - s * 0.09f, cy - s * 0.05f))
    drawCircle(eyeGlow, s * 0.038f, Offset(cx + s * 0.09f, cy - s * 0.05f))
    drawCircle(ArtInk, s * 0.035f, Offset(cx, cy + s * 0.06f))
}

// =========================================================================
// ELEVATED CORE EMBLEMS
// =========================================================================

private fun DrawScope.drawSword(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val blade = Path().apply {
        moveTo(cx + s * 0.36f, cy - s * 0.36f)
        lineTo(cx + s * 0.14f, cy - s * 0.24f)
        lineTo(cx - s * 0.16f, cy + s * 0.06f)
        lineTo(cx - s * 0.06f, cy + s * 0.16f)
        lineTo(cx + s * 0.24f, cy - s * 0.14f)
        close()
    }
    drawPath(blade, brush = Brush.linearGradient(listOf(Color.White, ArtSteelMid, ac)))
    drawLine(Color.White, Offset(cx + s * 0.30f, cy - s * 0.30f), Offset(cx - s * 0.08f, cy + s * 0.08f), s * 0.03f, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx - s * 0.22f, cy - s * 0.02f), Offset(cx + s * 0.02f, cy + s * 0.22f), stroke.width * 1.1f, StrokeCap.Round)
    drawLine(ArtGoldDeep, Offset(cx - s * 0.12f, cy + s * 0.12f), Offset(cx - s * 0.30f, cy + s * 0.30f), stroke.width, StrokeCap.Round)
    drawCircle(ArtGoldBright, s * 0.06f, Offset(cx - s * 0.32f, cy + s * 0.32f))
    drawSparkle(cx + s * 0.22f, cy - s * 0.22f, s * 0.09f, hi)
}

private fun DrawScope.drawAxe(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawLine(ArtGoldDeep, Offset(cx - s * 0.30f, cy + s * 0.34f), Offset(cx + s * 0.26f, cy - s * 0.30f), stroke.width * 1.1f, StrokeCap.Round)
    val head = Path().apply {
        moveTo(cx + s * 0.02f, cy - s * 0.22f)
        quadraticTo(cx + s * 0.38f, cy - s * 0.36f, cx + s * 0.36f, cy + s * 0.08f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.04f, cx + s * 0.02f, cy - s * 0.04f)
        close()
    }
    drawPath(head, brush = Brush.linearGradient(listOf(hi, ArtSteelMid, ac)))
    drawPath(head, color = Color.White.copy(alpha = 0.7f), style = Stroke(s * 0.03f))
}

private fun DrawScope.drawShield(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawShieldBase(cx, cy, s, ac.copy(alpha = 0.65f), ArtSteelDark, hi, stroke)
    drawCircle(ArtGoldBright, s * 0.07f, Offset(cx, cy - s * 0.02f))
}

private fun DrawScope.drawHolyShieldCore(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawShieldBase(cx, cy, s, ArtHolyMid.copy(alpha = 0.8f), ArtGoldDeep, ArtHolyBright, stroke)
    drawLine(Color.White, Offset(cx, cy - s * 0.18f), Offset(cx, cy + s * 0.18f), s * 0.08f, StrokeCap.Round)
    drawLine(Color.White, Offset(cx - s * 0.13f, cy - s * 0.03f), Offset(cx + s * 0.13f, cy - s * 0.03f), s * 0.08f, StrokeCap.Round)
}

private fun DrawScope.drawBow(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val bow = Path().apply {
        moveTo(cx - s * 0.24f, cy - s * 0.32f)
        quadraticTo(cx + s * 0.28f, cy - s * 0.22f, cx + s * 0.26f, cy + s * 0.26f)
    }
    drawPath(bow, brush = Brush.linearGradient(listOf(ArtGoldBright, ac, ArtGoldDeep)), style = stroke)
    drawLine(hi.copy(alpha = 0.7f), Offset(cx - s * 0.24f, cy - s * 0.32f), Offset(cx + s * 0.26f, cy + s * 0.26f), s * 0.035f)
    drawLine(Color.White, Offset(cx - s * 0.30f, cy + s * 0.30f), Offset(cx + s * 0.32f, cy - s * 0.32f), stroke.width * 0.85f, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx + s * 0.32f, cy - s * 0.32f), Offset(cx + s * 0.16f, cy - s * 0.30f), stroke.width * 0.75f, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx + s * 0.32f, cy - s * 0.32f), Offset(cx + s * 0.30f, cy - s * 0.16f), stroke.width * 0.75f, StrokeCap.Round)
}

private fun DrawScope.drawDagger(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val blade1 = Path().apply {
        moveTo(cx - s * 0.32f, cy - s * 0.32f)
        lineTo(cx + s * 0.14f, cy + s * 0.06f)
        lineTo(cx + s * 0.04f, cy + s * 0.16f)
        close()
    }
    val blade2 = Path().apply {
        moveTo(cx + s * 0.32f, cy - s * 0.32f)
        lineTo(cx - s * 0.04f, cy + s * 0.16f)
        lineTo(cx - s * 0.14f, cy + s * 0.06f)
        close()
    }
    drawPath(blade1, brush = Brush.linearGradient(listOf(Color.White, ac)))
    drawPath(blade2, brush = Brush.linearGradient(listOf(Color.White, ArtSteelMid)))
    drawLine(ArtGoldBright, Offset(cx + s * 0.10f, cy + s * 0.10f), Offset(cx + s * 0.28f, cy + s * 0.28f), stroke.width, StrokeCap.Round)
    drawLine(ArtGoldMid, Offset(cx - s * 0.10f, cy + s * 0.10f), Offset(cx - s * 0.28f, cy + s * 0.28f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawFist(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(hi, ac, ArtCrimsonDeep)),
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.20f),
        size = Size(s * 0.48f, s * 0.42f),
        cornerRadius = CornerRadius(s * 0.13f, s * 0.13f),
    )
    drawRoundRect(
        color = Color.White.copy(alpha = 0.85f),
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.20f),
        size = Size(s * 0.48f, s * 0.42f),
        cornerRadius = CornerRadius(s * 0.13f, s * 0.13f),
        style = stroke,
    )
    for (i in -1..1) {
        val x = cx + i * s * 0.12f
        drawLine(ArtInk, Offset(x, cy - s * 0.20f), Offset(x, cy), stroke.width * 0.65f, StrokeCap.Round)
    }
}

internal fun DrawScope.drawFireball(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val tail = Path().apply {
        moveTo(cx - s * 0.36f, cy + s * 0.34f)
        quadraticTo(cx - s * 0.26f, cy - s * 0.20f, cx + s * 0.18f, cy - s * 0.30f)
        quadraticTo(cx + s * 0.34f, cy - s * 0.04f, cx + s * 0.12f, cy + s * 0.22f)
        quadraticTo(cx - s * 0.12f, cy + s * 0.36f, cx - s * 0.36f, cy + s * 0.34f)
        close()
    }
    drawPath(tail, brush = Brush.radialGradient(listOf(ArtFireCore, ArtFireMid, ArtFireDeep), Offset(cx + s * 0.08f, cy - s * 0.08f), s * 0.48f))
    drawCircle(ArtFireCore, s * 0.16f, Offset(cx + s * 0.08f, cy - s * 0.08f))
    drawCircle(ArtFireMid, s * 0.045f, Offset(cx - s * 0.24f, cy + s * 0.08f))
    drawCircle(ArtFireCore, s * 0.035f, Offset(cx - s * 0.08f, cy + s * 0.26f))
}

internal fun DrawScope.drawFlame(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val outer = Path().apply {
        moveTo(cx, cy - s * 0.38f)
        quadraticTo(cx + s * 0.34f, cy - s * 0.06f, cx + s * 0.24f, cy + s * 0.24f)
        quadraticTo(cx, cy + s * 0.40f, cx - s * 0.24f, cy + s * 0.24f)
        quadraticTo(cx - s * 0.34f, cy - s * 0.06f, cx, cy - s * 0.38f)
        close()
    }
    val inner = Path().apply {
        moveTo(cx, cy - s * 0.12f)
        quadraticTo(cx + s * 0.15f, cy + s * 0.10f, cx + s * 0.11f, cy + s * 0.24f)
        quadraticTo(cx, cy + s * 0.33f, cx - s * 0.11f, cy + s * 0.24f)
        quadraticTo(cx - s * 0.15f, cy + s * 0.10f, cx, cy - s * 0.12f)
        close()
    }
    drawPath(outer, brush = Brush.verticalGradient(listOf(ArtFireMid, ArtFireDeep)))
    drawPath(inner, brush = Brush.verticalGradient(listOf(ArtFireCore, ArtFireMid)))
}

internal fun DrawScope.drawFrostbolt(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    // Streaking glacier-blue ice comet + crystalline snowflake core
    val tail = Path().apply {
        moveTo(cx - s * 0.36f, cy + s * 0.34f)
        lineTo(cx + s * 0.06f, cy - s * 0.22f)
        lineTo(cx + s * 0.34f, cy - s * 0.34f)
        lineTo(cx + s * 0.22f, cy - s * 0.04f)
        close()
    }
    drawPath(tail, brush = Brush.linearGradient(listOf(ArtFrostBright, ArtFrostMid, ArtFrostDeep.copy(alpha = 0.2f))))
    val r = s * 0.18f
    for (i in 0 until 3) {
        val angle = (i * 60.0) * PI / 180.0
        val dx = (cos(angle) * r).toFloat()
        val dy = (sin(angle) * r).toFloat()
        drawLine(Color.White, Offset(cx + s * 0.10f - dx, cy - s * 0.10f - dy), Offset(cx + s * 0.10f + dx, cy - s * 0.10f + dy), stroke.width * 0.55f, StrokeCap.Round)
    }
    drawCircle(Color.White, s * 0.07f, Offset(cx + s * 0.10f, cy - s * 0.10f))
}

internal fun DrawScope.drawIceBarrier(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val hex = Path().apply {
        for (i in 0 until 6) {
            val angle = (i * 60.0 - 90.0) * PI / 180.0
            val x = cx + (cos(angle) * s * 0.34f).toFloat()
            val y = cy + (sin(angle) * s * 0.34f).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
    drawPath(hex, brush = Brush.radialGradient(listOf(ArtFrostBright.copy(alpha = 0.7f), ArtFrostMid.copy(alpha = 0.45f), ArtFrostDeep.copy(alpha = 0.8f)), Offset(cx, cy), s * 0.36f))
    drawPath(hex, color = ArtFrostBright, style = stroke)
    drawStar(cx, cy, s * 0.18f, s * 0.07f, 6, Color.White, ArtFrostMid)
}

internal fun DrawScope.drawLightning(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val bolt = Path().apply {
        moveTo(cx + s * 0.12f, cy - s * 0.38f)
        lineTo(cx - s * 0.22f, cy + s * 0.02f)
        lineTo(cx - s * 0.02f, cy + s * 0.02f)
        lineTo(cx - s * 0.14f, cy + s * 0.38f)
        lineTo(cx + s * 0.24f, cy - s * 0.04f)
        lineTo(cx + s * 0.04f, cy - s * 0.04f)
        close()
    }
    drawPath(bolt, brush = Brush.verticalGradient(listOf(Color.White, ArtFrostMid, Color(0xFF1D4ED8))))
    drawPath(bolt, color = Color.White.copy(alpha = 0.85f), style = Stroke(s * 0.03f, join = StrokeJoin.Round))
}

internal fun DrawScope.drawArcane(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawCircle(ArtArcaneMid, s * 0.32f, Offset(cx, cy), style = stroke)
    drawCircle(ArtArcaneBright.copy(alpha = 0.55f), s * 0.22f, Offset(cx, cy), style = Stroke(stroke.width * 0.7f))
    drawStar(cx, cy, s * 0.30f, s * 0.10f, 4, Color.White, ArtArcaneMid)
}

internal fun DrawScope.drawShadowBolt(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val trail = Path().apply {
        moveTo(cx - s * 0.36f, cy + s * 0.32f)
        quadraticTo(cx - s * 0.24f, cy - s * 0.18f, cx + s * 0.18f, cy - s * 0.28f)
        quadraticTo(cx + s * 0.34f, cy - s * 0.02f, cx + s * 0.10f, cy + s * 0.22f)
        close()
    }
    drawPath(trail, brush = Brush.radialGradient(listOf(ArtShadowBright, ArtShadowMid, ArtShadowDeep), Offset(cx + s * 0.08f, cy - s * 0.08f), s * 0.44f))
    drawCircle(ArtInk, s * 0.12f, Offset(cx + s * 0.08f, cy - s * 0.06f))
    drawCircle(ArtShadowBright, s * 0.04f, Offset(cx + s * 0.04f, cy - s * 0.09f))
    drawCircle(ArtShadowBright, s * 0.04f, Offset(cx + s * 0.13f, cy - s * 0.09f))
}

private fun DrawScope.drawSkull(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawSkullBase(cx, cy, s, ArtSteelBright, ac)
}

private fun DrawScope.drawEye(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val lid = Path().apply {
        moveTo(cx - s * 0.35f, cy)
        quadraticTo(cx, cy - s * 0.30f, cx + s * 0.35f, cy)
        quadraticTo(cx, cy + s * 0.30f, cx - s * 0.35f, cy)
        close()
    }
    drawPath(lid, brush = Brush.radialGradient(listOf(hi, ac, ArtShadowDeep), Offset(cx, cy), s * 0.35f))
    drawPath(lid, color = hi, style = stroke)
    drawCircle(ac, s * 0.13f, Offset(cx, cy))
    drawCircle(ArtInk, s * 0.06f, Offset(cx, cy))
    drawCircle(Color.White, s * 0.025f, Offset(cx - s * 0.04f, cy - s * 0.04f))
}

private fun DrawScope.drawVenom(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawDroplet(cx, cy, s * 0.24f, ArtFelBright, ArtFelDeep)
}

private fun DrawScope.drawHolyLight(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    for (i in 0 until 8) {
        val angle = (i * 45.0) * PI / 180.0
        val inner = s * 0.14f
        val outer = if (i % 2 == 0) s * 0.38f else s * 0.26f
        drawLine(
            color = if (i % 2 == 0) ArtHolyBright else ArtHolyMid,
            start = Offset(cx + (cos(angle) * inner).toFloat(), cy + (sin(angle) * inner).toFloat()),
            end = Offset(cx + (cos(angle) * outer).toFloat(), cy + (sin(angle) * outer).toFloat()),
            strokeWidth = stroke.width * 1.15f,
            cap = StrokeCap.Round,
        )
    }
    drawCircle(Brush.radialGradient(listOf(Color.White, ArtHolyMid), Offset(cx, cy), s * 0.16f), s * 0.15f, Offset(cx, cy))
}

private fun DrawScope.drawHealCross(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val barW = s * 0.21f
    val barL = s * 0.64f
    drawRoundRect(Brush.verticalGradient(listOf(hi, ac)), Offset(cx - barW / 2, cy - barL / 2), Size(barW, barL), CornerRadius(s * 0.07f, s * 0.07f))
    drawRoundRect(Brush.horizontalGradient(listOf(ac, hi, ac)), Offset(cx - barL / 2, cy - barW / 2), Size(barL, barW), CornerRadius(s * 0.07f, s * 0.07f))
    drawCircle(Color.White, s * 0.08f, Offset(cx, cy))
}

private fun DrawScope.drawHeart(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val heart = Path().apply {
        moveTo(cx, cy + s * 0.32f)
        cubicTo(cx - s * 0.40f, cy + s * 0.04f, cx - s * 0.34f, cy - s * 0.32f, cx, cy - s * 0.10f)
        cubicTo(cx + s * 0.34f, cy - s * 0.32f, cx + s * 0.40f, cy + s * 0.04f, cx, cy + s * 0.32f)
        close()
    }
    drawPath(heart, brush = Brush.radialGradient(listOf(hi, ac, ArtCrimsonDeep), Offset(cx - s * 0.08f, cy - s * 0.08f), s * 0.42f))
}

private fun DrawScope.drawLeaf(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val leaf = Path().apply {
        moveTo(cx + s * 0.32f, cy - s * 0.32f)
        quadraticTo(cx + s * 0.26f, cy + s * 0.28f, cx - s * 0.28f, cy + s * 0.28f)
        quadraticTo(cx - s * 0.26f, cy - s * 0.28f, cx + s * 0.32f, cy - s * 0.32f)
        close()
    }
    drawPath(leaf, brush = Brush.linearGradient(listOf(ArtNatureBright, ArtNatureMid, ArtNatureDeep)))
    drawLine(Color(0xFF0A2A15), Offset(cx - s * 0.24f, cy + s * 0.24f), Offset(cx + s * 0.20f, cy - s * 0.20f), stroke.width)
}

private fun DrawScope.drawMoon(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    val moon = Path().apply {
        moveTo(cx + s * 0.16f, cy - s * 0.32f)
        cubicTo(cx - s * 0.32f, cy - s * 0.28f, cx - s * 0.32f, cy + s * 0.28f, cx + s * 0.16f, cy + s * 0.32f)
        cubicTo(cx - s * 0.08f, cy + s * 0.18f, cx - s * 0.08f, cy - s * 0.18f, cx + s * 0.16f, cy - s * 0.32f)
        close()
    }
    drawPath(moon, brush = Brush.verticalGradient(listOf(Color.White, ArtFrostMid, ArtArcaneMid)))
    drawSparkle(cx + s * 0.18f, cy - s * 0.06f, s * 0.09f, ArtHolyBright)
}

private fun DrawScope.drawPaw(cx: Float, cy: Float, s: Float, hi: Color, ac: Color) {
    drawCircle(Brush.radialGradient(listOf(hi, ac), Offset(cx, cy + s * 0.10f), s * 0.18f), s * 0.17f, Offset(cx, cy + s * 0.10f))
    listOf(
        Offset(cx - s * 0.21f, cy - s * 0.06f),
        Offset(cx - s * 0.075f, cy - s * 0.21f),
        Offset(cx + s * 0.075f, cy - s * 0.21f),
        Offset(cx + s * 0.21f, cy - s * 0.06f),
    ).forEach { toe ->
        drawCircle(Brush.radialGradient(listOf(Color.White, ac), toe, s * 0.08f), s * 0.075f, toe)
    }
}

private fun DrawScope.drawTotem(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(Brush.verticalGradient(listOf(ArtGoldMid, Color(0xFF5C3A18))), Offset(cx - s * 0.12f, cy - s * 0.30f), Size(s * 0.24f, s * 0.62f), CornerRadius(s * 0.06f, s * 0.06f))
    drawLine(hi, Offset(cx - s * 0.28f, cy - s * 0.12f), Offset(cx + s * 0.28f, cy - s * 0.12f), stroke.width * 1.4f, StrokeCap.Round)
    drawLine(ac, Offset(cx - s * 0.22f, cy + s * 0.08f), Offset(cx + s * 0.22f, cy + s * 0.08f), stroke.width * 1.2f, StrokeCap.Round)
}

private fun DrawScope.drawBoot(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val boot = Path().apply {
        moveTo(cx - s * 0.12f, cy - s * 0.28f)
        lineTo(cx + s * 0.08f, cy - s * 0.28f)
        lineTo(cx + s * 0.08f, cy + s * 0.08f)
        lineTo(cx + s * 0.32f, cy + s * 0.15f)
        lineTo(cx + s * 0.32f, cy + s * 0.28f)
        lineTo(cx - s * 0.16f, cy + s * 0.28f)
        close()
    }
    drawPath(boot, brush = Brush.linearGradient(listOf(ArtGoldBright, ArtGoldMid, ArtGoldDeep)))
    // Mini speed wing on ankle + wind lines
    val wing = Path().apply {
        moveTo(cx - s * 0.12f, cy - s * 0.08f)
        quadraticTo(cx - s * 0.30f, cy - s * 0.26f, cx - s * 0.04f, cy - s * 0.18f)
        close()
    }
    drawPath(wing, color = Color.White)
    drawLine(ArtGoldBright, Offset(cx - s * 0.36f, cy + s * 0.04f), Offset(cx - s * 0.20f, cy + s * 0.04f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.32f, cy + s * 0.16f), Offset(cx - s * 0.20f, cy + s * 0.16f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawWing(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val wing = Path().apply {
        moveTo(cx - s * 0.32f, cy + s * 0.22f)
        quadraticTo(cx - s * 0.14f, cy - s * 0.36f, cx + s * 0.34f, cy - s * 0.26f)
        quadraticTo(cx + s * 0.12f, cy + s * 0.20f, cx - s * 0.32f, cy + s * 0.22f)
        close()
    }
    drawPath(wing, brush = Brush.linearGradient(listOf(Color.White, ArtFrostMid, ac)))
    drawSparkle(cx + s * 0.22f, cy - s * 0.22f, s * 0.09f, ArtArcaneBright)
    drawSparkle(cx - s * 0.20f, cy + s * 0.14f, s * 0.07f, ArtFrostBright)
}

private fun DrawScope.drawStealth(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    val hood = Path().apply {
        moveTo(cx, cy - s * 0.34f)
        quadraticTo(cx + s * 0.32f, cy - s * 0.06f, cx + s * 0.25f, cy + s * 0.32f)
        lineTo(cx - s * 0.25f, cy + s * 0.32f)
        quadraticTo(cx - s * 0.32f, cy - s * 0.06f, cx, cy - s * 0.34f)
        close()
    }
    drawPath(hood, brush = Brush.verticalGradient(listOf(ArtShadowMid.copy(alpha = 0.85f), ArtInk)))
    drawPath(hood, color = ArtShadowBright, style = stroke)
    // Glowing amber eyes peering from darkness
    drawCircle(ArtGoldBright, s * 0.048f, Offset(cx - s * 0.09f, cy + s * 0.01f))
    drawCircle(ArtGoldBright, s * 0.048f, Offset(cx + s * 0.09f, cy + s * 0.01f))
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
    drawRoundRect(ArtGoldMid, Offset(cx - s * 0.08f, cy - s * 0.34f), Size(s * 0.16f, s * 0.14f), CornerRadius(s * 0.04f, s * 0.04f))
    drawCircle(Brush.radialGradient(listOf(hi, ac, ArtCrimsonDeep), Offset(cx - s * 0.06f, cy + s * 0.02f), s * 0.24f), s * 0.23f, Offset(cx, cy + s * 0.08f))
    drawCircle(Color.White.copy(alpha = 0.85f), s * 0.23f, Offset(cx, cy + s * 0.08f), style = stroke)
    drawCircle(Color.White, s * 0.055f, Offset(cx - s * 0.08f, cy + s * 0.01f))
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
    drawPath(horse, brush = Brush.linearGradient(listOf(ArtGoldBright, ac, ArtGoldDeep)))
    drawPath(horse, color = hi, style = stroke)
}

private fun DrawScope.drawScroll(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke) {
    drawRoundRect(Brush.verticalGradient(listOf(ArtGoldBright.copy(alpha = 0.65f), ArtGoldDeep)), Offset(cx - s * 0.24f, cy - s * 0.26f), Size(s * 0.48f, s * 0.52f), CornerRadius(s * 0.08f, s * 0.08f))
    drawRoundRect(hi, Offset(cx - s * 0.24f, cy - s * 0.26f), Size(s * 0.48f, s * 0.52f), CornerRadius(s * 0.08f, s * 0.08f), style = stroke)
    drawLine(hi, Offset(cx - s * 0.12f, cy - s * 0.10f), Offset(cx + s * 0.12f, cy - s * 0.10f), stroke.width, StrokeCap.Round)
    drawLine(hi, Offset(cx - s * 0.12f, cy + s * 0.02f), Offset(cx + s * 0.12f, cy + s * 0.02f), stroke.width, StrokeCap.Round)
    drawLine(ac, Offset(cx - s * 0.12f, cy + s * 0.14f), Offset(cx + s * 0.06f, cy + s * 0.14f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawFishHook(cx: Float, cy: Float, s: Float, hi: Color, ac: Color, stroke: Stroke, thinStroke: Stroke) {
    drawCircle(hi, s * 0.06f, Offset(cx + s * 0.08f, cy - s * 0.30f), style = thinStroke)
    val hook = Path().apply {
        moveTo(cx + s * 0.08f, cy - s * 0.24f)
        lineTo(cx + s * 0.08f, cy + s * 0.12f)
        cubicTo(cx + s * 0.08f, cy + s * 0.34f, cx - s * 0.24f, cy + s * 0.34f, cx - s * 0.24f, cy + s * 0.10f)
        lineTo(cx - s * 0.15f, cy + s * 0.18f)
    }
    drawPath(hook, color = hi, style = stroke)
    drawCircle(ac, s * 0.09f, Offset(cx + s * 0.08f, cy - s * 0.08f))
    drawCircle(Color.White.copy(alpha = 0.85f), s * 0.04f, Offset(cx + s * 0.05f, cy - s * 0.11f))
    val wave = Path().apply {
        moveTo(cx - s * 0.34f, cy + s * 0.34f)
        quadraticTo(cx - s * 0.16f, cy + s * 0.26f, cx, cy + s * 0.34f)
        quadraticTo(cx + s * 0.16f, cy + s * 0.42f, cx + s * 0.34f, cy + s * 0.34f)
    }
    drawPath(wave, color = ac.copy(alpha = 0.8f), style = thinStroke)
}

// =========================================================================
// ROGUE UNIQUE WOW FOREVER SPELL ICONS (28 HAND-CRAFTED ICONS)
// =========================================================================

private fun DrawScope.drawSinisterStrike(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Sweeping razor crimson-steel crescent slash arc + gleaming curved blade tip
    val arc = Path().apply {
        moveTo(cx - s * 0.34f, cy + s * 0.28f)
        cubicTo(cx - s * 0.36f, cy - s * 0.26f, cx + s * 0.12f, cy - s * 0.38f, cx + s * 0.36f, cy - s * 0.12f)
        cubicTo(cx + s * 0.14f, cy - s * 0.18f, cx - s * 0.14f, cy - s * 0.06f, cx - s * 0.18f, cy + s * 0.28f)
        close()
    }
    drawPath(arc, brush = Brush.linearGradient(listOf(ArtCrimsonDeep, ArtCrimsonBright, Color.White)))
    drawPath(arc, color = Color.White.copy(alpha = 0.8f), style = Stroke(s * 0.025f))
    // Counter-glint spark at impact point
    drawSparkle(cx + s * 0.26f, cy - s * 0.14f, s * 0.13f, ArtGoldBright)
    drawLine(ArtSteelBright, Offset(cx - s * 0.06f, cy + s * 0.30f), Offset(cx + s * 0.22f, cy + s * 0.02f), thin.width, StrokeCap.Round)
}

private fun DrawScope.drawEviscerate(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Triple savage crimson evisceration rip slashes tearing across gleaming steel
    for (i in -1..1) {
        val off = i * s * 0.16f
        val gash = Path().apply {
            moveTo(cx - s * 0.30f + off * 0.45f, cy - s * 0.28f + off * 0.55f)
            quadraticTo(cx + off * 0.2f, cy - s * 0.04f + off * 0.3f, cx + s * 0.30f + off * 0.35f, cy + s * 0.24f + off * 0.4f)
            quadraticTo(cx - s * 0.04f + off * 0.2f, cy + s * 0.06f + off * 0.3f, cx - s * 0.30f + off * 0.45f, cy - s * 0.28f + off * 0.55f)
            close()
        }
        drawPath(gash, brush = Brush.linearGradient(listOf(Color.White, ArtCrimsonBright, ArtCrimsonDeep)))
    }
    drawDroplet(cx + s * 0.22f, cy + s * 0.26f, s * 0.06f, ArtCrimsonBright, ArtCrimsonDeep)
    drawSparkle(cx - s * 0.18f, cy - s * 0.20f, s * 0.09f, ArtGoldBright)
}

private fun DrawScope.drawSliceAndDice(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Twin golden-steel speed-blurred crossed daggers with haste rings
    drawArc(ArtGoldMid.copy(alpha = 0.7f), -30f, 120f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
    drawArc(ArtGoldBright.copy(alpha = 0.85f), 150f, 120f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
    drawDagger(cx, cy, s * 0.86f, Color.White, ArtGoldBright, stroke)
    drawSparkle(cx, cy - s * 0.26f, s * 0.09f, ArtGoldBright)
}

private fun DrawScope.drawMutilate(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Dual venomous jade-dripping serrated curved fangs striking inward
    val leftFang = Path().apply {
        moveTo(cx - s * 0.34f, cy - s * 0.28f)
        quadraticTo(cx - s * 0.04f, cy - s * 0.14f, cx + s * 0.14f, cy + s * 0.24f)
        quadraticTo(cx - s * 0.14f, cy + s * 0.04f, cx - s * 0.34f, cy - s * 0.28f)
        close()
    }
    val rightFang = Path().apply {
        moveTo(cx + s * 0.34f, cy - s * 0.28f)
        quadraticTo(cx + s * 0.04f, cy - s * 0.14f, cx - s * 0.14f, cy + s * 0.24f)
        quadraticTo(cx + s * 0.14f, cy + s * 0.04f, cx + s * 0.34f, cy - s * 0.28f)
        close()
    }
    drawPath(leftFang, brush = Brush.linearGradient(listOf(ArtFelBright, ArtFelMid, ArtFelDeep)))
    drawPath(rightFang, brush = Brush.linearGradient(listOf(Color.White, ArtFelBright, ArtFelMid)))
    drawDroplet(cx, cy + s * 0.28f, s * 0.07f, ArtFelBright, ArtFelDeep)
}

private fun DrawScope.drawDeathMark(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Ominous crimson-violet marked skull inside glowing target crosshairs
    drawCircle(ArtCrimsonBright, s * 0.34f, Offset(cx, cy), style = thin)
    drawLine(ArtCrimsonBright, Offset(cx, cy - s * 0.40f), Offset(cx, cy - s * 0.26f), thin.width, StrokeCap.Round)
    drawLine(ArtCrimsonBright, Offset(cx, cy + s * 0.26f), Offset(cx, cy + s * 0.40f), thin.width, StrokeCap.Round)
    drawLine(ArtCrimsonBright, Offset(cx - s * 0.40f, cy), Offset(cx - s * 0.26f, cy), thin.width, StrokeCap.Round)
    drawLine(ArtCrimsonBright, Offset(cx + s * 0.26f, cy), Offset(cx + s * 0.40f, cy), thin.width, StrokeCap.Round)
    drawSkullBase(cx, cy, s * 0.78f, ArtArcaneBright, ArtCrimsonBright)
}

private fun DrawScope.drawShank(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Razor stiletto thrusting upward diagonally with emerald poison streak
    val stiletto = Path().apply {
        moveTo(cx + s * 0.32f, cy - s * 0.34f)
        lineTo(cx - s * 0.08f, cy + s * 0.02f)
        lineTo(cx + s * 0.02f, cy + s * 0.12f)
        close()
    }
    drawPath(stiletto, brush = Brush.linearGradient(listOf(Color.White, ArtSteelBright, ArtFelMid)))
    drawLine(ArtGoldMid, Offset(cx - s * 0.14f, cy - s * 0.04f), Offset(cx + s * 0.08f, cy + s * 0.18f), stroke.width * 0.9f, StrokeCap.Round)
    drawLine(ArtSteelDark, Offset(cx - s * 0.04f, cy + s * 0.08f), Offset(cx - s * 0.26f, cy + s * 0.30f), stroke.width, StrokeCap.Round)
    drawDroplet(cx + s * 0.24f, cy - s * 0.08f, s * 0.065f, ArtFelBright, ArtFelDeep)
}

private fun DrawScope.drawEnvenom(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Bubbling toxic emerald venom splash burst
    drawDroplet(cx, cy + s * 0.04f, s * 0.22f, ArtFelBright, ArtFelDeep)
    drawDroplet(cx - s * 0.24f, cy - s * 0.10f, s * 0.085f, ArtFelBright, ArtFelMid)
    drawDroplet(cx + s * 0.24f, cy - s * 0.12f, s * 0.085f, ArtFelBright, ArtFelMid)
    drawSparkle(cx, cy - s * 0.28f, s * 0.09f, ArtFelBright)
}

private fun DrawScope.drawBackstab(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Plunging downward dagger piercing a glowing crimson burst
    drawStar(cx, cy + s * 0.14f, s * 0.28f, s * 0.10f, 6, ArtGoldBright, ArtCrimsonDeep)
    val blade = Path().apply {
        moveTo(cx, cy + s * 0.32f)
        lineTo(cx - s * 0.11f, cy - s * 0.14f)
        lineTo(cx + s * 0.11f, cy - s * 0.14f)
        close()
    }
    drawPath(blade, brush = Brush.verticalGradient(listOf(Color.White, ArtSteelMid, ArtCrimsonBright)))
    drawLine(ArtGoldBright, Offset(cx - s * 0.20f, cy - s * 0.14f), Offset(cx + s * 0.20f, cy - s * 0.14f), stroke.width, StrokeCap.Round)
    drawLine(ArtGoldDeep, Offset(cx, cy - s * 0.14f), Offset(cx, cy - s * 0.34f), stroke.width, StrokeCap.Round)
}

private fun DrawScope.drawAmbush(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Shadowy hooded lunge bursting with twin blinding silver X-flashes
    drawStealth(cx, cy, s * 0.85f, ArtShadowBright, ArtShadowDeep, thin)
    drawLine(Color.White, Offset(cx - s * 0.34f, cy - s * 0.24f), Offset(cx + s * 0.34f, cy + s * 0.24f), stroke.width * 0.85f, StrokeCap.Round)
    drawLine(ArtCrimsonBright, Offset(cx + s * 0.34f, cy - s * 0.24f), Offset(cx - s * 0.34f, cy + s * 0.24f), stroke.width * 0.85f, StrokeCap.Round)
    drawSparkle(cx, cy, s * 0.14f, ArtGoldBright)
}

private fun DrawScope.drawHemorrhage(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Deep bleeding dark-crimson diagonal tear + 3 falling blood drops
    val cut = Path().apply {
        moveTo(cx - s * 0.34f, cy - s * 0.22f)
        quadraticTo(cx, cy - s * 0.08f, cx + s * 0.34f, cy - s * 0.20f)
        quadraticTo(cx, cy + s * 0.12f, cx - s * 0.34f, cy - s * 0.22f)
        close()
    }
    drawPath(cut, brush = Brush.horizontalGradient(listOf(ArtCrimsonDeep, ArtCrimsonBright, ArtCrimsonDeep)))
    drawDroplet(cx - s * 0.16f, cy + s * 0.18f, s * 0.085f, ArtCrimsonBright, ArtCrimsonDeep)
    drawDroplet(cx + s * 0.02f, cy + s * 0.26f, s * 0.10f, ArtCrimsonBright, ArtCrimsonDeep)
    drawDroplet(cx + s * 0.20f, cy + s * 0.14f, s * 0.075f, ArtCrimsonBright, ArtCrimsonDeep)
}

private fun DrawScope.drawGhostlyStrike(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Ethereal cyan-violet phantom blade curving with spectral wisps
    val phantom = Path().apply {
        moveTo(cx - s * 0.28f, cy + s * 0.30f)
        cubicTo(cx - s * 0.30f, cy - s * 0.20f, cx + s * 0.08f, cy - s * 0.36f, cx + s * 0.32f, cy - s * 0.26f)
        cubicTo(cx + s * 0.10f, cy - s * 0.08f, cx + s * 0.04f, cy + s * 0.14f, cx - s * 0.28f, cy + s * 0.30f)
        close()
    }
    drawPath(phantom, brush = Brush.linearGradient(listOf(ArtFrostBright, ArtArcaneMid, ArtShadowDeep)))
    drawCircle(ArtFrostBright, s * 0.05f, Offset(cx + s * 0.18f, cy + s * 0.10f))
    drawCircle(ArtArcaneBright, s * 0.04f, Offset(cx + s * 0.28f, cy + s * 0.22f))
}

private fun DrawScope.drawRupture(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Jagged vertical crimson rupture wound splitting outward
    val tear = Path().apply {
        moveTo(cx, cy - s * 0.36f)
        lineTo(cx + s * 0.12f, cy - s * 0.10f)
        lineTo(cx + s * 0.04f, cy + s * 0.04f)
        lineTo(cx + s * 0.14f, cy + s * 0.20f)
        lineTo(cx, cy + s * 0.36f)
        lineTo(cx - s * 0.14f, cy + s * 0.14f)
        lineTo(cx - s * 0.06f, cy - s * 0.02f)
        lineTo(cx - s * 0.12f, cy - s * 0.18f)
        close()
    }
    drawPath(tear, brush = Brush.verticalGradient(listOf(ArtFireMid, ArtCrimsonBright, ArtCrimsonDeep)))
    drawPath(tear, color = Color.White.copy(alpha = 0.7f), style = Stroke(s * 0.025f))
    drawDroplet(cx - s * 0.24f, cy + s * 0.04f, s * 0.06f, ArtCrimsonBright, ArtCrimsonDeep)
    drawDroplet(cx + s * 0.24f, cy - s * 0.04f, s * 0.06f, ArtCrimsonBright, ArtCrimsonDeep)
}

private fun DrawScope.drawGarrote(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Coiled dark-steel garrote wire loop with wooden handles & crimson sparks
    drawCircle(ArtSteelBright, s * 0.22f, Offset(cx, cy - s * 0.04f), style = thin)
    drawLine(ArtGoldMid, Offset(cx - s * 0.32f, cy + s * 0.18f), Offset(cx - s * 0.16f, cy + s * 0.32f), stroke.width * 1.1f, StrokeCap.Round)
    drawLine(ArtGoldMid, Offset(cx + s * 0.32f, cy + s * 0.18f), Offset(cx + s * 0.16f, cy + s * 0.32f), stroke.width * 1.1f, StrokeCap.Round)
    drawLine(ArtSteelMid, Offset(cx - s * 0.22f, cy + s * 0.22f), Offset(cx - s * 0.08f, cy + s * 0.14f), thin.width)
    drawLine(ArtSteelMid, Offset(cx + s * 0.22f, cy + s * 0.22f), Offset(cx + s * 0.08f, cy + s * 0.14f), thin.width)
    drawSparkle(cx, cy + s * 0.14f, s * 0.10f, ArtCrimsonBright)
}

private fun DrawScope.drawGouge(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Eye slashed diagonally by a gleaming blade
    drawEye(cx, cy, s * 0.85f, ArtGoldBright, ArtCrimsonBright, thin)
    drawLine(Color.White, Offset(cx - s * 0.34f, cy + s * 0.26f), Offset(cx + s * 0.34f, cy - s * 0.26f), stroke.width * 0.95f, StrokeCap.Round)
}

private fun DrawScope.drawKick(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Dynamic forward kicking armored boot with golden-red interrupt shockwaves
    val leg = Path().apply {
        moveTo(cx - s * 0.34f, cy - s * 0.20f)
        lineTo(cx - s * 0.16f, cy - s * 0.28f)
        lineTo(cx + s * 0.08f, cy + s * 0.04f)
        lineTo(cx + s * 0.22f, cy - s * 0.06f)
        lineTo(cx + s * 0.30f, cy + s * 0.10f)
        lineTo(cx + s * 0.02f, cy + s * 0.28f)
        close()
    }
    drawPath(leg, brush = Brush.linearGradient(listOf(ArtSteelBright, ArtGoldMid, ArtCrimsonDeep)))
    drawArc(ArtGoldBright, -45f, 90f, false, Offset(cx + s * 0.10f, cy - s * 0.24f), Size(s * 0.30f, s * 0.46f), style = thin)
    drawSparkle(cx + s * 0.28f, cy + s * 0.02f, s * 0.10f, ArtCrimsonBright)
}

private fun DrawScope.drawKidneyShot(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Heavy strike impact + 3 golden stun stars orbiting above
    drawFist(cx, cy + s * 0.10f, s * 0.72f, ArtGoldBright, ArtCrimsonBright, thin)
    drawStar(cx - s * 0.22f, cy - s * 0.22f, s * 0.10f, s * 0.04f, 5, Color.White, ArtGoldBright)
    drawStar(cx, cy - s * 0.30f, s * 0.12f, s * 0.05f, 5, Color.White, ArtGoldBright)
    drawStar(cx + s * 0.22f, cy - s * 0.22f, s * 0.10f, s * 0.04f, 5, Color.White, ArtGoldBright)
}

private fun DrawScope.drawCheapShot(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Shadowy crescent stun strike with amber dizzy swirl
    drawArc(ArtGoldBright, 180f, 220f, false, Offset(cx - s * 0.30f, cy - s * 0.32f), Size(s * 0.60f, s * 0.40f), style = thin)
    drawStar(cx - s * 0.18f, cy - s * 0.24f, s * 0.09f, s * 0.04f, 5, Color.White, ArtGoldBright)
    drawStar(cx + s * 0.20f, cy - s * 0.20f, s * 0.10f, s * 0.04f, 5, Color.White, ArtGoldMid)
    val club = Path().apply {
        moveTo(cx - s * 0.26f, cy + s * 0.32f)
        lineTo(cx + s * 0.14f, cy - s * 0.08f)
        lineTo(cx + s * 0.26f, cy + s * 0.06f)
        lineTo(cx - s * 0.12f, cy + s * 0.34f)
        close()
    }
    drawPath(club, brush = Brush.linearGradient(listOf(ArtShadowBright, ArtCrimsonDeep)))
}

private fun DrawScope.drawBladeFlurry(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Whirling twin-blade golden-orange cyclone vortex
    drawArc(ArtFireMid, 0f, 145f, false, Offset(cx - s * 0.36f, cy - s * 0.36f), Size(s * 0.72f, s * 0.72f), style = stroke)
    drawArc(ArtGoldBright, 180f, 145f, false, Offset(cx - s * 0.36f, cy - s * 0.36f), Size(s * 0.72f, s * 0.72f), style = stroke)
    drawDagger(cx, cy, s * 0.70f, Color.White, ArtFireMid, thin)
}

private fun DrawScope.drawAdrenalineRush(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Blazing golden-amber lightning bolt + double upward surge chevrons
    val bolt = Path().apply {
        moveTo(cx + s * 0.06f, cy - s * 0.36f)
        lineTo(cx - s * 0.18f, cy + s * 0.02f)
        lineTo(cx + s * 0.02f, cy + s * 0.02f)
        lineTo(cx - s * 0.08f, cy + s * 0.36f)
        lineTo(cx + s * 0.20f, cy - s * 0.04f)
        lineTo(cx, cy - s * 0.04f)
        close()
    }
    drawPath(bolt, brush = Brush.verticalGradient(listOf(Color.White, ArtGoldBright, ArtFireMid)))
    // Side speed chevrons
    drawLine(ArtGoldBright, Offset(cx - s * 0.32f, cy + s * 0.14f), Offset(cx - s * 0.24f, cy - s * 0.06f), thin.width, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx + s * 0.32f, cy + s * 0.14f), Offset(cx + s * 0.24f, cy - s * 0.06f), thin.width, StrokeCap.Round)
}

private fun DrawScope.drawRiposte(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Deflected steel sword sparking into a golden counter-thrust
    drawLine(ArtSteelMid, Offset(cx - s * 0.32f, cy + s * 0.22f), Offset(cx + s * 0.12f, cy - s * 0.28f), stroke.width * 0.85f, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx - s * 0.16f, cy + s * 0.32f), Offset(cx + s * 0.34f, cy - s * 0.14f), stroke.width, StrokeCap.Round)
    drawSparkle(cx, cy - s * 0.02f, s * 0.16f, ArtGoldBright)
}

private fun DrawScope.drawEvasion(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Triple fading cyan-violet afterimage dodge silhouettes
    listOf(-0.22f to 0.35f, 0f to 0.65f, 0.22f to 1.0f).forEach { (dx, alpha) ->
        val x = cx + s * dx
        drawCircle(ArtFrostMid.copy(alpha = alpha), s * 0.085f, Offset(x, cy - s * 0.20f))
        val body = Path().apply {
            moveTo(x - s * 0.09f, cy - s * 0.08f)
            lineTo(x + s * 0.10f, cy - s * 0.08f)
            lineTo(x + s * 0.14f, cy + s * 0.28f)
            lineTo(x - s * 0.12f, cy + s * 0.28f)
            close()
        }
        drawPath(body, color = ArtArcaneBright.copy(alpha = alpha * 0.85f))
    }
}

private fun DrawScope.drawVanish(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Billowing silver-violet smoke bomb cloud with fading shadow sparkles
    drawCircle(ArtShadowMid.copy(alpha = 0.65f), s * 0.20f, Offset(cx - s * 0.14f, cy + s * 0.06f))
    drawCircle(ArtSteelMid.copy(alpha = 0.78f), s * 0.22f, Offset(cx + s * 0.12f, cy + s * 0.04f))
    drawCircle(Color.White.copy(alpha = 0.85f), s * 0.21f, Offset(cx, cy - s * 0.08f))
    drawCircle(ArtShadowDeep.copy(alpha = 0.75f), s * 0.12f, Offset(cx, cy + s * 0.02f))
    drawSparkle(cx - s * 0.26f, cy - s * 0.22f, s * 0.08f, ArtFrostBright)
    drawSparkle(cx + s * 0.26f, cy - s * 0.18f, s * 0.09f, ArtArcaneBright)
}

private fun DrawScope.drawBlind(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Bursting lime-emerald blinding dust cloud over a shadowed eye
    drawEye(cx, cy, s * 0.78f, ArtSteelMid, ArtFelDeep, thin)
    listOf(
        Offset(cx - s * 0.22f, cy - s * 0.18f) to 0.07f,
        Offset(cx + s * 0.20f, cy - s * 0.14f) to 0.08f,
        Offset(cx, cy + s * 0.02f) to 0.11f,
        Offset(cx - s * 0.16f, cy + s * 0.20f) to 0.06f,
        Offset(cx + s * 0.18f, cy + s * 0.18f) to 0.07f,
    ).forEach { (pos, r) ->
        drawCircle(Brush.radialGradient(listOf(ArtFelBright, ArtFelMid.copy(alpha = 0.2f)), pos, s * r), s * r, pos)
    }
}

private fun DrawScope.drawPremeditation(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Glowing amethyst tactical rune circle + luminous third eye
    drawCircle(ArtArcaneMid, s * 0.34f, Offset(cx, cy), style = thin)
    drawEye(cx, cy, s * 0.72f, ArtArcaneBright, ArtGoldBright, thin)
    drawSparkle(cx, cy - s * 0.34f, s * 0.08f, ArtGoldBright)
}

private fun DrawScope.drawColdBlood(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Icy crystalline blood droplet freezing with frost spikes
    drawDroplet(cx, cy, s * 0.24f, ArtFrostBright, ArtFrostDeep)
    drawStar(cx, cy + s * 0.04f, s * 0.15f, s * 0.05f, 6, Color.White, ArtFrostMid)
}

private fun DrawScope.drawSap(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Leather sap blackjack + sleeping crescent stars
    drawRoundRect(
        brush = Brush.linearGradient(listOf(ArtGoldMid, Color(0xFF45270F))),
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.04f),
        size = Size(s * 0.42f, s * 0.22f),
        cornerRadius = CornerRadius(s * 0.11f, s * 0.11f),
    )
    drawStar(cx + s * 0.22f, cy - s * 0.22f, s * 0.11f, s * 0.045f, 5, Color.White, ArtArcaneBright)
    drawStar(cx - s * 0.04f, cy - s * 0.28f, s * 0.08f, s * 0.035f, 5, Color.White, ArtFrostBright)
}

private fun DrawScope.drawFeint(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Curved silvery backward evade arrow
    drawArc(ArtSteelBright, 160f, 190f, false, Offset(cx - s * 0.28f, cy - s * 0.28f), Size(s * 0.56f, s * 0.56f), style = stroke)
    drawLine(Color.White, Offset(cx - s * 0.26f, cy + s * 0.08f), Offset(cx - s * 0.34f, cy - s * 0.08f), stroke.width * 0.85f, StrokeCap.Round)
    drawLine(Color.White, Offset(cx - s * 0.26f, cy + s * 0.08f), Offset(cx - s * 0.10f, cy + s * 0.04f), stroke.width * 0.85f, StrokeCap.Round)
}

private fun DrawScope.drawExposeArmor(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Split iron breastplate cracking cleanly down the center
    drawShieldBase(cx, cy, s * 0.92f, ArtSteelMid, ArtSteelDark, ArtGoldMid, thin)
    val crack = Path().apply {
        moveTo(cx + s * 0.04f, cy - s * 0.34f)
        lineTo(cx - s * 0.06f, cy - s * 0.06f)
        lineTo(cx + s * 0.08f, cy + s * 0.10f)
        lineTo(cx - s * 0.04f, cy + s * 0.34f)
    }
    drawPath(crack, color = ArtGoldBright, style = stroke)
}

// =========================================================================
// WARRIOR UNIQUE WOW FOREVER SPELL ICONS (19 HAND-CRAFTED ICONS)
// =========================================================================

private fun DrawScope.drawMortalStrike(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Massive crimson greatsword cleaving down through a cracked skull
    drawSkullBase(cx, cy + s * 0.04f, s * 0.72f, ArtSteelMid, ArtCrimsonBright)
    drawLine(Color.White, Offset(cx + s * 0.34f, cy - s * 0.34f), Offset(cx - s * 0.28f, cy + s * 0.30f), stroke.width * 1.35f, StrokeCap.Round)
    drawLine(ArtCrimsonBright, Offset(cx + s * 0.32f, cy - s * 0.32f), Offset(cx - s * 0.24f, cy + s * 0.26f), stroke.width * 0.6f, StrokeCap.Round)
    drawSparkle(cx, cy, s * 0.14f, ArtGoldBright)
}

private fun DrawScope.drawBloodthirst(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Ferocious crimson blood-frenzy fangs + glowing red heart drop
    drawDroplet(cx, cy + s * 0.04f, s * 0.25f, ArtCrimsonBright, ArtCrimsonDeep)
    // Upper fangs biting down
    val leftTooth = Path().apply {
        moveTo(cx - s * 0.24f, cy - s * 0.32f); lineTo(cx - s * 0.10f, cy - s * 0.06f); lineTo(cx - s * 0.06f, cy - s * 0.32f); close()
    }
    val rightTooth = Path().apply {
        moveTo(cx + s * 0.24f, cy - s * 0.32f); lineTo(cx + s * 0.10f, cy - s * 0.06f); lineTo(cx + s * 0.06f, cy - s * 0.32f); close()
    }
    drawPath(leftTooth, color = Color.White)
    drawPath(rightTooth, color = Color.White)
}

private fun DrawScope.drawShieldSlam(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Heavy forged kite shield slamming forward with radiating golden shock rings
    drawShieldBase(cx - s * 0.06f, cy, s * 0.85f, ArtGoldMid, ArtSteelDark, ArtGoldBright, stroke)
    drawArc(ArtGoldBright, -55f, 110f, false, Offset(cx + s * 0.04f, cy - s * 0.30f), Size(s * 0.32f, s * 0.60f), style = thin)
    drawArc(ArtFireMid, -40f, 80f, false, Offset(cx + s * 0.14f, cy - s * 0.22f), Size(s * 0.26f, s * 0.44f), style = thin)
}

private fun DrawScope.drawVictoryRush(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // WoW Forever lvl 20 signature: triumphant raised golden-emerald blade + healing cross glow
    drawCircle(Brush.radialGradient(listOf(ArtNatureBright.copy(alpha = 0.55f), Color.Transparent), Offset(cx, cy), s * 0.42f), s * 0.42f, Offset(cx, cy))
    val blade = Path().apply {
        moveTo(cx, cy - s * 0.38f)
        lineTo(cx + s * 0.10f, cy + s * 0.10f)
        lineTo(cx - s * 0.10f, cy + s * 0.10f)
        close()
    }
    drawPath(blade, brush = Brush.verticalGradient(listOf(Color.White, ArtGoldBright, ArtNatureMid)))
    drawLine(ArtGoldBright, Offset(cx - s * 0.22f, cy + s * 0.10f), Offset(cx + s * 0.22f, cy + s * 0.10f), stroke.width, StrokeCap.Round)
    drawLine(ArtGoldDeep, Offset(cx, cy + s * 0.10f), Offset(cx, cy + s * 0.34f), stroke.width, StrokeCap.Round)
    drawSparkle(cx - s * 0.22f, cy - s * 0.16f, s * 0.10f, ArtNatureBright)
    drawSparkle(cx + s * 0.22f, cy - s * 0.16f, s * 0.10f, ArtGoldBright)
}

private fun DrawScope.drawOverpower(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Blazing heavy upward amber axe smash shattering a defense line
    drawAxe(cx, cy, s * 0.92f, ArtFireCore, ArtFireMid, stroke)
    drawSparkle(cx + s * 0.18f, cy - s * 0.14f, s * 0.15f, ArtGoldBright)
}

private fun DrawScope.drawWhirlwind(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Spinning 360° silver-blue steel tornado
    for (i in 0 until 3) {
        val start = i * 120f
        drawArc(
            color = if (i % 2 == 0) ArtSteelBright else ArtFrostMid,
            startAngle = start,
            sweepAngle = 85f,
            useCenter = false,
            topLeft = Offset(cx - s * 0.35f, cy - s * 0.35f),
            size = Size(s * 0.70f, s * 0.70f),
            style = stroke,
        )
    }
    drawCircle(Brush.radialGradient(listOf(Color.White, ArtFrostMid), Offset(cx, cy), s * 0.15f), s * 0.14f, Offset(cx, cy))
}

private fun DrawScope.drawExecute(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Massive glowing crimson executioner axe-head dropping straight down
    val axeHead = Path().apply {
        moveTo(cx - s * 0.32f, cy - s * 0.20f)
        quadraticTo(cx, cy - s * 0.04f, cx + s * 0.32f, cy - s * 0.20f)
        lineTo(cx + s * 0.28f, cy + s * 0.20f)
        quadraticTo(cx, cy + s * 0.38f, cx - s * 0.28f, cy + s * 0.20f)
        close()
    }
    drawLine(ArtGoldDeep, Offset(cx, cy - s * 0.38f), Offset(cx, cy + s * 0.36f), stroke.width, StrokeCap.Round)
    drawPath(axeHead, brush = Brush.verticalGradient(listOf(ArtCrimsonBright, ArtCrimsonDeep, Color.White)))
    drawPath(axeHead, color = Color.White.copy(alpha = 0.85f), style = Stroke(s * 0.03f))
}

private fun DrawScope.drawCharge(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Surging horned warrior helm streaking forward with blazing speed trails
    drawLine(ArtFireMid, Offset(cx - s * 0.38f, cy - s * 0.12f), Offset(cx - s * 0.12f, cy - s * 0.12f), thin.width, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx - s * 0.34f, cy + s * 0.04f), Offset(cx - s * 0.10f, cy + s * 0.04f), thin.width, StrokeCap.Round)
    drawLine(ArtFireMid, Offset(cx - s * 0.38f, cy + s * 0.20f), Offset(cx - s * 0.12f, cy + s * 0.20f), thin.width, StrokeCap.Round)
    // Horned helm
    drawCircle(Brush.radialGradient(listOf(ArtSteelBright, ArtSteelDark), Offset(cx + s * 0.10f, cy + s * 0.04f), s * 0.22f), s * 0.19f, Offset(cx + s * 0.10f, cy + s * 0.04f))
    val hornL = Path().apply { moveTo(cx - s * 0.02f, cy - s * 0.10f); quadraticTo(cx - s * 0.12f, cy - s * 0.34f, cx + s * 0.06f, cy - s * 0.28f); close() }
    val hornR = Path().apply { moveTo(cx + s * 0.22f, cy - s * 0.10f); quadraticTo(cx + s * 0.34f, cy - s * 0.34f, cx + s * 0.16f, cy - s * 0.28f); close() }
    drawPath(hornL, color = ArtGoldBright)
    drawPath(hornR, color = ArtGoldBright)
}

private fun DrawScope.drawSweepingStrikes(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Twin wide parallel golden-crimson cleave crescents
    drawArc(ArtGoldBright, 200f, 140f, false, Offset(cx - s * 0.36f, cy - s * 0.32f), Size(s * 0.72f, s * 0.50f), style = stroke)
    drawArc(ArtCrimsonBright, 200f, 140f, false, Offset(cx - s * 0.30f, cy - s * 0.12f), Size(s * 0.60f, s * 0.48f), style = stroke)
}

private fun DrawScope.drawCleave(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Heavy horizontal slicing battle arc
    val arc = Path().apply {
        moveTo(cx - s * 0.36f, cy + s * 0.10f)
        quadraticTo(cx, cy - s * 0.36f, cx + s * 0.36f, cy + s * 0.10f)
        quadraticTo(cx, cy - s * 0.12f, cx - s * 0.36f, cy + s * 0.10f)
        close()
    }
    drawPath(arc, brush = Brush.horizontalGradient(listOf(ArtFireMid, Color.White, ArtFireMid)))
    drawSparkle(cx, cy - s * 0.14f, s * 0.12f, ArtGoldBright)
}

private fun DrawScope.drawRend(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Three diagonal bleeding claw/blade gashes
    for (i in -1..1) {
        val d = i * s * 0.15f
        drawLine(ArtCrimsonBright, Offset(cx - s * 0.24f + d, cy - s * 0.26f), Offset(cx + s * 0.14f + d, cy + s * 0.26f), stroke.width * 0.85f, StrokeCap.Round)
    }
    drawDroplet(cx + s * 0.22f, cy + s * 0.22f, s * 0.07f, ArtCrimsonBright, ArtCrimsonDeep)
}

private fun DrawScope.drawRevenge(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Spiked fiery gauntlet counter-punch
    drawFist(cx, cy, s * 0.86f, ArtFireCore, ArtFireMid, stroke)
    drawSparkle(cx, cy - s * 0.28f, s * 0.12f, ArtGoldBright)
}

private fun DrawScope.drawSunderArmor(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Cracked iron shield plate shattering with orange sparks
    drawShieldBase(cx, cy, s * 0.90f, ArtSteelMid, ArtSteelDark, ArtSteelBright, thin)
    drawLine(ArtFireMid, Offset(cx - s * 0.20f, cy - s * 0.20f), Offset(cx + s * 0.22f, cy + s * 0.22f), stroke.width, StrokeCap.Round)
    drawLine(ArtGoldBright, Offset(cx + s * 0.14f, cy - s * 0.18f), Offset(cx - s * 0.16f, cy + s * 0.18f), thin.width, StrokeCap.Round)
}

private fun DrawScope.drawThunderClap(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Radiating electric blue lightning shockwave rings
    drawCircle(ArtFrostMid.copy(alpha = 0.7f), s * 0.34f, Offset(cx, cy), style = thin)
    drawCircle(ArtFrostBright, s * 0.20f, Offset(cx, cy), style = thin)
    drawLightning(cx, cy, s * 0.68f, Color.White, ArtFrostMid)
}

private fun DrawScope.drawHamstring(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Curved blade slicing through a snapping golden chain link
    drawArc(ArtGoldMid, 30f, 150f, false, Offset(cx - s * 0.28f, cy - s * 0.16f), Size(s * 0.56f, s * 0.44f), style = stroke)
    drawLine(Color.White, Offset(cx - s * 0.26f, cy + s * 0.26f), Offset(cx + s * 0.30f, cy - s * 0.26f), stroke.width * 0.85f, StrokeCap.Round)
    drawSparkle(cx, cy + s * 0.04f, s * 0.11f, ArtCrimsonBright)
}

private fun DrawScope.drawBattleShout(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Golden warhorn emitting 3 bold battle-cry sound arcs
    val horn = Path().apply {
        moveTo(cx - s * 0.32f, cy + s * 0.10f)
        lineTo(cx - s * 0.04f, cy - s * 0.22f)
        lineTo(cx + s * 0.08f, cy + s * 0.24f)
        close()
    }
    drawPath(horn, brush = Brush.linearGradient(listOf(ArtGoldBright, ArtGoldDeep)))
    drawArc(ArtGoldBright, -45f, 90f, false, Offset(cx - s * 0.04f, cy - s * 0.22f), Size(s * 0.26f, s * 0.44f), style = thin)
    drawArc(ArtFireMid, -50f, 100f, false, Offset(cx + s * 0.02f, cy - s * 0.30f), Size(s * 0.34f, s * 0.60f), style = thin)
}

private fun DrawScope.drawTaunt(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Blazing crimson roaring skull-shout with aggro rays
    drawSkullBase(cx, cy, s * 0.78f, ArtFireCore, ArtCrimsonBright)
    for (i in 0 until 6) {
        val ang = (i * 60.0) * PI / 180.0
        drawLine(
            ArtCrimsonBright,
            Offset(cx + (cos(ang) * s * 0.27f).toFloat(), cy + (sin(ang) * s * 0.27f).toFloat()),
            Offset(cx + (cos(ang) * s * 0.38f).toFloat(), cy + (sin(ang) * s * 0.38f).toFloat()),
            thin.width,
            StrokeCap.Round,
        )
    }
}

private fun DrawScope.drawShieldWall(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Triple interlocked golden fortress shields
    drawShieldBase(cx - s * 0.18f, cy + s * 0.04f, s * 0.62f, ArtSteelMid, ArtSteelDark, ArtGoldMid, thin)
    drawShieldBase(cx + s * 0.18f, cy + s * 0.04f, s * 0.62f, ArtSteelMid, ArtSteelDark, ArtGoldMid, thin)
    drawShieldBase(cx, cy - s * 0.02f, s * 0.74f, ArtGoldBright, ArtGoldDeep, Color.White, stroke)
}

private fun DrawScope.drawBerserkerRage(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Flaming crimson-orange horned rage aura
    drawFlame(cx, cy, s * 0.96f, ArtFireCore, ArtCrimsonBright)
    drawCircle(ArtGoldBright, s * 0.055f, Offset(cx - s * 0.09f, cy + s * 0.04f))
    drawCircle(ArtGoldBright, s * 0.055f, Offset(cx + s * 0.09f, cy + s * 0.04f))
}

private fun DrawScope.drawSlam(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Heavy two-handed war-mace slamming straight down into an amber shockwave crater
    drawLine(ArtGoldDeep, Offset(cx, cy - s * 0.36f), Offset(cx, cy + s * 0.06f), stroke.width, StrokeCap.Round)
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(Color.White, ArtSteelMid, ArtSteelDark)),
        topLeft = Offset(cx - s * 0.24f, cy - s * 0.14f),
        size = Size(s * 0.48f, s * 0.22f),
        cornerRadius = CornerRadius(s * 0.06f),
    )
    drawOval(ArtFireMid, Offset(cx - s * 0.34f, cy + s * 0.14f), Size(s * 0.68f, s * 0.18f), style = stroke)
    drawSparkle(cx, cy + s * 0.14f, s * 0.12f, ArtGoldBright)
}

private fun DrawScope.drawBloodrage(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Crimson blood droplet erupting with jagged golden rage sparks
    drawDroplet(cx, cy + s * 0.02f, s * 0.26f, ArtCrimsonBright, ArtCrimsonDeep)
    drawArc(ArtFireCore, -145f, 110f, false, Offset(cx - s * 0.34f, cy - s * 0.34f), Size(s * 0.68f, s * 0.68f), style = thin)
    drawSparkle(cx - s * 0.22f, cy - s * 0.18f, s * 0.10f, ArtGoldBright)
    drawSparkle(cx + s * 0.22f, cy - s * 0.18f, s * 0.10f, ArtFireMid)
}

private fun DrawScope.drawDeathWish(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Crimson-violet fiery berserker skull radiating wild battle energy
    drawFlame(cx, cy - s * 0.04f, s * 0.96f, ArtFireMid, ArtCrimsonDeep)
    drawSkullBase(cx, cy + s * 0.06f, s * 0.66f, Color.White, ArtGoldBright)
}

private fun DrawScope.drawConcussionBlow(cx: Float, cy: Float, s: Float, stroke: Stroke, thin: Stroke) {
    // Armored war-gauntlet impact star with twin golden stun swirl rings
    drawArc(ArtGoldBright, 15f, 250f, false, Offset(cx - s * 0.32f, cy - s * 0.32f), Size(s * 0.64f, s * 0.36f), style = thin)
    drawStar(cx, cy + s * 0.08f, s * 0.24f, s * 0.10f, 6, Color.White, ArtGoldBright)
    drawSparkle(cx - s * 0.24f, cy - s * 0.18f, s * 0.09f, ArtFrostBright)
    drawSparkle(cx + s * 0.24f, cy - s * 0.18f, s * 0.09f, ArtGoldBright)
}
