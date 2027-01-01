package app.gamenative.ui.screen.wow.touch

/**
 * Authentic World of Warcraft: Forever (1.60.1) class & specialization spell catalog and
 * rotation-ordered Action Bars (Bar 1 + Bar 2 Shift) for all 9 classes and 28 spec presets,
 * audited against Wowhead / WoW Forever class guides and talent trees.
 *
 * Mobile Arc ergonomic ordering (Bar 1):
 * - Slot 1 (`1`, Giant Hero Medallion): Primary filler / core spam ability
 * - Slots 2-5 (`2`-`5`, Inner Core Arc): Core rotation spenders, DoTs, procs, and spec capstones
 * - Slots 6-12 (`6`-`=`, Outer Tactical Arc): Cooldowns, interrupts, stuns, defensives, and escapes
 */
object WowForeverSpellCatalog {

    private val barKeys = listOf(
        SpellKey.KEY_1, SpellKey.KEY_2, SpellKey.KEY_3, SpellKey.KEY_4,
        SpellKey.KEY_5, SpellKey.KEY_6, SpellKey.KEY_7, SpellKey.KEY_8,
        SpellKey.KEY_9, SpellKey.KEY_0, SpellKey.KEY_MINUS, SpellKey.KEY_EQUAL,
    )

    private fun slot(
        page: Int,
        index: Int,
        label: String,
        glyph: SpellGlyph,
        school: SpellSchoolColor,
        cd: Float = 1.5f,
    ): SpellSlot = SpellSlot(
        id = "p${page}_s$index",
        label = label,
        key = barKeys[index],
        modifier = if (page == TouchSpellPresets.PAGE_SHIFT) SpellModifier.SHIFT else SpellModifier.NONE,
        glyph = glyph,
        school = school,
        cooldownSeconds = cd,
    )

    private fun tpl(
        label: String,
        glyph: SpellGlyph,
        school: SpellSchoolColor,
        cd: Float = 1.5f,
    ): SpellTemplate = SpellTemplate(label, glyph, school, cd)

    fun mainBarForSpec(spec: WowSpecPreset): List<SpellSlot> = when (spec) {
        WowSpecPreset.GENERIC_BAR -> listOf(
            slot(0, 0, "Slot 1", SpellGlyph.SWORD, SpellSchoolColor.UTILITY),
            slot(0, 1, "Slot 2", SpellGlyph.FIREBALL, SpellSchoolColor.FIRE),
            slot(0, 2, "Slot 3", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST),
            slot(0, 3, "Slot 4", SpellGlyph.LIGHTNING, SpellSchoolColor.ARCANE),
            slot(0, 4, "Slot 5", SpellGlyph.AXE, SpellSchoolColor.BLOOD),
            slot(0, 5, "Slot 6", SpellGlyph.FIST, SpellSchoolColor.PHYSICAL),
            slot(0, 6, "Slot 7", SpellGlyph.SHIELD, SpellSchoolColor.HOLY),
            slot(0, 7, "Slot 8", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE),
            slot(0, 8, "Slot 9", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW),
            slot(0, 9, "Slot 0", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.UTILITY),
            slot(0, 10, "Slot -", SpellGlyph.POTION, SpellSchoolColor.BLOOD),
            slot(0, 11, "Slot =", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY),
        )

        // =========================================================================
        // ROGUE (WoW Forever: Combat, Assassination, Subtlety)
        // - Shank: lvl 24 baseline for all specs (off-hand energy/Venom buff)
        // - Mutilate: Assassination 31-pt capstone (NO Death Mark, NO Envenom)
        // - Death Mark: Subtlety-only 31-pt capstone
        // - Blade Flurry & Adrenaline Rush: Combat-only
        // =========================================================================
        WowSpecPreset.ROGUE_COMBAT -> listOf(
            slot(0, 0, "Sinister", SpellGlyph.SINISTER_STRIKE, SpellSchoolColor.PHYSICAL, cd = 1f),
            slot(0, 1, "Slice Dice", SpellGlyph.SLICE_AND_DICE, SpellSchoolColor.HOLY, cd = 1f),
            slot(0, 2, "Eviscerate", SpellGlyph.EVISCERATE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 3, "Shank", SpellGlyph.SHANK, SpellSchoolColor.FEL, cd = 6f),
            slot(0, 4, "Flurry", SpellGlyph.BLADE_FLURRY, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 5, "Adren", SpellGlyph.ADRENALINE_RUSH, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 6, "Kick", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 7, "Kidney", SpellGlyph.KIDNEY_SHOT, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 8, "Stealth", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 9, "Sprint", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 10, "Evasion", SpellGlyph.EVASION, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 11, "Vanish", SpellGlyph.VANISH, SpellSchoolColor.SHADOW, cd = 15f),
        )
        WowSpecPreset.ROGUE_ASSASSINATION -> listOf(
            slot(0, 0, "Mutilate", SpellGlyph.MUTILATE, SpellSchoolColor.FEL, cd = 1f),
            slot(0, 1, "Slice Dice", SpellGlyph.SLICE_AND_DICE, SpellSchoolColor.HOLY, cd = 1f),
            slot(0, 2, "Shank", SpellGlyph.SHANK, SpellSchoolColor.FEL, cd = 6f),
            slot(0, 3, "Eviscerate", SpellGlyph.EVISCERATE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 4, "Rupture", SpellGlyph.RUPTURE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 5, "Cold Blood", SpellGlyph.COLD_BLOOD, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 6, "Kick", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 7, "Kidney", SpellGlyph.KIDNEY_SHOT, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 8, "Stealth", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 9, "Sprint", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 10, "Evasion", SpellGlyph.EVASION, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 11, "Vanish", SpellGlyph.VANISH, SpellSchoolColor.SHADOW, cd = 15f),
        )
        WowSpecPreset.ROGUE_SUBTLETY -> listOf(
            slot(0, 0, "Hemorrhage", SpellGlyph.HEMORRHAGE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 1, "Death Mark", SpellGlyph.DEATH_MARK, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 2, "Slice Dice", SpellGlyph.SLICE_AND_DICE, SpellSchoolColor.HOLY, cd = 1f),
            slot(0, 3, "Rupture", SpellGlyph.RUPTURE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 4, "Shank", SpellGlyph.SHANK, SpellSchoolColor.FEL, cd = 6f),
            slot(0, 5, "Ambush", SpellGlyph.AMBUSH, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 6, "Ghostly", SpellGlyph.GHOSTLY_STRIKE, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 7, "Premed", SpellGlyph.PREMEDITATION, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 8, "Kick", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 9, "Kidney", SpellGlyph.KIDNEY_SHOT, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 10, "Stealth", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 11, "Vanish", SpellGlyph.VANISH, SpellSchoolColor.SHADOW, cd = 15f),
        )

        // =========================================================================
        // WARRIOR (WoW Forever: Arms, Fury, Protection)
        // - Victory Rush: baseline lvl 20 instant strike + 10% HP heal
        // - Arms: Mortal Strike, Overpower, Slam, Sweeping Strikes
        // - Fury: Bloodthirst, Whirlwind, Death Wish, Bloodrage
        // - Protection: Shield Slam, Revenge, Shield Block, Sunder, Concussion Blow
        // =========================================================================
        WowSpecPreset.WARRIOR_ARMS -> listOf(
            slot(0, 0, "Mortal Str", SpellGlyph.MORTAL_STRIKE, SpellSchoolColor.BLOOD, cd = 6f),
            slot(0, 1, "Overpower", SpellGlyph.OVERPOWER, SpellSchoolColor.FIRE, cd = 5f),
            slot(0, 2, "Slam", SpellGlyph.SLAM, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 3, "Victory R", SpellGlyph.VICTORY_RUSH, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 4, "Execute", SpellGlyph.EXECUTE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 5, "Sweeping", SpellGlyph.SWEEPING_STRIKES, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 6, "Whirlwind", SpellGlyph.WHIRLWIND, SpellSchoolColor.PHYSICAL, cd = 10f),
            slot(0, 7, "Charge", SpellGlyph.CHARGE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 8, "Hamstring", SpellGlyph.HAMSTRING, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 9, "Pummel", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 10, "B. Shout", SpellGlyph.BATTLE_SHOUT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 11, "Zerk Rage", SpellGlyph.BERSERKER_RAGE, SpellSchoolColor.BLOOD, cd = 15f),
        )
        WowSpecPreset.WARRIOR_FURY -> listOf(
            slot(0, 0, "Bloodthrst", SpellGlyph.BLOODTHIRST, SpellSchoolColor.BLOOD, cd = 6f),
            slot(0, 1, "Whirlwind", SpellGlyph.WHIRLWIND, SpellSchoolColor.PHYSICAL, cd = 10f),
            slot(0, 2, "Heroic Str", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 3, "Death Wish", SpellGlyph.DEATH_WISH, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 4, "Execute", SpellGlyph.EXECUTE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 5, "Victory R", SpellGlyph.VICTORY_RUSH, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 6, "Bloodrage", SpellGlyph.BLOODRAGE, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 7, "Charge", SpellGlyph.CHARGE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 8, "Pummel", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 9, "Cleave", SpellGlyph.CLEAVE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 10, "B. Shout", SpellGlyph.BATTLE_SHOUT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 11, "Zerk Rage", SpellGlyph.BERSERKER_RAGE, SpellSchoolColor.BLOOD, cd = 15f),
        )
        WowSpecPreset.WARRIOR_PROTECTION -> listOf(
            slot(0, 0, "Shield Slm", SpellGlyph.SHIELD_SLAM, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 1, "Revenge", SpellGlyph.REVENGE, SpellSchoolColor.BLOOD, cd = 5f),
            slot(0, 2, "Shield Blk", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL, cd = 5f),
            slot(0, 3, "Sunder", SpellGlyph.SUNDER_ARMOR, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 4, "Thunder", SpellGlyph.THUNDER_CLAP, SpellSchoolColor.FROST, cd = 4f),
            slot(0, 5, "Taunt", SpellGlyph.TAUNT, SpellSchoolColor.BLOOD, cd = 8f),
            slot(0, 6, "Conc Blow", SpellGlyph.CONCUSSION_BLOW, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 7, "Heroic Str", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 8, "Bloodrage", SpellGlyph.BLOODRAGE, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 9, "Pummel", SpellGlyph.KICK, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 10, "B. Shout", SpellGlyph.BATTLE_SHOUT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 11, "Shield Wll", SpellGlyph.SHIELD_WALL, SpellSchoolColor.HOLY, cd = 15f),
        )

        // =========================================================================
        // MAGE (WoW Forever: Frost, Fire, Arcane)
        // - Frostfire Bolt: baseline lvl 40 hybrid Fire+Frost spell
        // - Ice Lance: 11-pt Frost talent; Arcane Wrath: 16-pt Arcane talent
        // - Pyroblast: Fire-only talent (NOT on Arcane Bar 1)
        // =========================================================================
        WowSpecPreset.MAGE_FROST -> listOf(
            slot(0, 0, "Frostbolt", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 1, "Ice Lance", SpellGlyph.ICE_LANCE, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 2, "Frostfire", SpellGlyph.FROSTFIRE_BOLT, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 3, "Cone", SpellGlyph.CONE_OF_COLD, SpellSchoolColor.FROST, cd = 10f),
            slot(0, 4, "Nova", SpellGlyph.FROST_NOVA, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 5, "Blizzard", SpellGlyph.BLIZZARD, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 6, "Barrier", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 7, "Blink", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 8, "Counter", SpellGlyph.COUNTERSPELL, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 9, "Poly", SpellGlyph.POLYMORPH, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Ice Blk", SpellGlyph.ICE_BLOCK, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 11, "Evocate", SpellGlyph.EVOCATION, SpellSchoolColor.ARCANE, cd = 15f),
        )
        WowSpecPreset.MAGE_FIRE -> listOf(
            slot(0, 0, "Fireball", SpellGlyph.FIREBALL, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 1, "Fire Blst", SpellGlyph.FIRE_BLAST, SpellSchoolColor.FIRE, cd = 8f),
            slot(0, 2, "Scorch", SpellGlyph.SCORCH, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 3, "Pyroblast", SpellGlyph.PYROBLAST, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 4, "Combust", SpellGlyph.COMBUSTION, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 5, "Blast Wv", SpellGlyph.BLAST_WAVE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 6, "Frostfire", SpellGlyph.FROSTFIRE_BOLT, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 7, "Blink", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 8, "Counter", SpellGlyph.COUNTERSPELL, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 9, "Poly", SpellGlyph.POLYMORPH, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Ice Blk", SpellGlyph.ICE_BLOCK, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 11, "Evocate", SpellGlyph.EVOCATION, SpellSchoolColor.ARCANE, cd = 15f),
        )
        WowSpecPreset.MAGE_ARCANE -> listOf(
            slot(0, 0, "Arc Blast", SpellGlyph.ARCANE_BLAST, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 1, "Arc Wrath", SpellGlyph.ARCANE_WRATH, SpellSchoolColor.ARCANE, cd = 6f),
            slot(0, 2, "Missiles", SpellGlyph.ARCANE_MISSILES, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 3, "Arc Power", SpellGlyph.ARCANE_POWER, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 4, "PoM", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 5, "Fire Blst", SpellGlyph.FIRE_BLAST, SpellSchoolColor.FIRE, cd = 8f),
            slot(0, 6, "Arc Expl", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 7, "Blink", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 8, "Counter", SpellGlyph.COUNTERSPELL, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 9, "Poly", SpellGlyph.POLYMORPH, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Ice Blk", SpellGlyph.ICE_BLOCK, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 11, "Evocate", SpellGlyph.EVOCATION, SpellSchoolColor.ARCANE, cd = 15f),
        )

        // =========================================================================
        // PALADIN (WoW Forever: Retribution, Protection, Holy)
        // - Holy Strike: baseline lvl 6 active strike; Seal of Fury: lvl 10 tank taunt seal
        // - Unsealed Wrath: passive echo mechanic triggered by swapping Seals (Cmd <-> Right)
        // - Light's Vigil: active 31-pt Holy capstone
        // =========================================================================
        WowSpecPreset.PALADIN_RETRIBUTION -> listOf(
            slot(0, 0, "Holy Strk", SpellGlyph.HOLY_STRIKE, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 1, "Judgement", SpellGlyph.JUDGEMENT, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 2, "Seal Cmd", SpellGlyph.SEAL_OF_COMMAND, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 3, "Seal Right", SpellGlyph.SEAL_OF_RIGHTEOUSNESS, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 4, "Consecrate", SpellGlyph.CONSECRATION, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 5, "Hmr Wrath", SpellGlyph.HAMMER_OF_WRATH, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 6, "Exorcism", SpellGlyph.EXORCISM, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 7, "Hammer Stn", SpellGlyph.HAMMER_OF_JUSTICE, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 8, "Flash Lgt", SpellGlyph.FLASH_OF_LIGHT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 9, "Cleanse", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Freedom", SpellGlyph.BLESSING_FREEDOM, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 11, "Div Shield", SpellGlyph.DIVINE_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
        )
        WowSpecPreset.PALADIN_PROTECTION -> listOf(
            slot(0, 0, "Consecrate", SpellGlyph.CONSECRATION, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 1, "Holy Strk", SpellGlyph.HOLY_STRIKE, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 2, "Judgement", SpellGlyph.JUDGEMENT, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 3, "Holy Shld", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 10f),
            slot(0, 4, "Seal Fury", SpellGlyph.SEAL_OF_FURY, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 5, "Hammer Stn", SpellGlyph.HAMMER_OF_JUSTICE, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 6, "Exorcism", SpellGlyph.EXORCISM, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 7, "Hmr Wrath", SpellGlyph.HAMMER_OF_WRATH, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 8, "Right Fury", SpellGlyph.RIGHTEOUS_FURY, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 9, "Cleanse", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Div Shield", SpellGlyph.DIVINE_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 11, "Lay Hands", SpellGlyph.LAY_ON_HANDS, SpellSchoolColor.HOLY, cd = 15f),
        )
        WowSpecPreset.PALADIN_HOLY -> listOf(
            slot(0, 0, "Flash Lgt", SpellGlyph.FLASH_OF_LIGHT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 1, "Holy Light", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 2, "Holy Shock", SpellGlyph.HOLY_SHOCK, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 3, "Lgt Vigil", SpellGlyph.LIGHTS_VIGIL, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 4, "Cleanse", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 5, "Judgement", SpellGlyph.JUDGEMENT, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 6, "Consecrate", SpellGlyph.CONSECRATION, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 7, "Hammer Stn", SpellGlyph.HAMMER_OF_JUSTICE, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 8, "Freedom", SpellGlyph.BLESSING_FREEDOM, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 9, "Kings", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 10, "Div Shield", SpellGlyph.DIVINE_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 11, "Lay Hands", SpellGlyph.LAY_ON_HANDS, SpellSchoolColor.HOLY, cd = 15f),
        )

        // =========================================================================
        // HUNTER (WoW Forever: Beast Mastery, Marksmanship, Survival)
        // - Aimed Shot: baseline; Summon Hawk & Bestial Wrath & Intimidation: BM
        // - Sniper Shot: Marksmanship capstone; Wyvern Sting & Counterattack: Survival
        // =========================================================================
        WowSpecPreset.HUNTER_BEAST_MASTERY -> listOf(
            slot(0, 0, "Auto Shot", SpellGlyph.BOW, SpellSchoolColor.NATURE, cd = 0.5f),
            slot(0, 1, "Summ Hawk", SpellGlyph.SUMMON_HAWK, SpellSchoolColor.HOLY, cd = 12f),
            slot(0, 2, "Aimed Shot", SpellGlyph.AIMED_SHOT, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 3, "Multi-Shot", SpellGlyph.MULTI_SHOT, SpellSchoolColor.NATURE, cd = 10f),
            slot(0, 4, "Bestial Wr", SpellGlyph.BESTIAL_WRATH, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 5, "Intimidate", SpellGlyph.INTIMIDATION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 6, "Rapid Fire", SpellGlyph.RAPID_FIRE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 7, "Arcane Sht", SpellGlyph.ARCANE_SHOT, SpellSchoolColor.ARCANE, cd = 6f),
            slot(0, 8, "Mark", SpellGlyph.HUNTERS_MARK, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 9, "Mend Pet", SpellGlyph.MEND_PET, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Freeze Trp", SpellGlyph.FREEZING_TRAP, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 11, "Feign Dth", SpellGlyph.FEIGN_DEATH, SpellSchoolColor.SHADOW, cd = 15f),
        )
        WowSpecPreset.HUNTER_MARKSMANSHIP -> listOf(
            slot(0, 0, "Aimed Shot", SpellGlyph.AIMED_SHOT, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 1, "Sniper Sht", SpellGlyph.SNIPER_SHOT, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 2, "Multi-Shot", SpellGlyph.MULTI_SHOT, SpellSchoolColor.NATURE, cd = 10f),
            slot(0, 3, "Auto Shot", SpellGlyph.BOW, SpellSchoolColor.NATURE, cd = 0.5f),
            slot(0, 4, "Arcane Sht", SpellGlyph.ARCANE_SHOT, SpellSchoolColor.ARCANE, cd = 6f),
            slot(0, 5, "Serpent", SpellGlyph.SERPENT_STING, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 6, "Rapid Fire", SpellGlyph.RAPID_FIRE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 7, "Mark", SpellGlyph.HUNTERS_MARK, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 8, "Concuss", SpellGlyph.CONCUSSIVE_SHOT, SpellSchoolColor.ARCANE, cd = 12f),
            slot(0, 9, "Scatter", SpellGlyph.TARGET, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 10, "Freeze Trp", SpellGlyph.FREEZING_TRAP, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 11, "Feign Dth", SpellGlyph.FEIGN_DEATH, SpellSchoolColor.SHADOW, cd = 15f),
        )
        WowSpecPreset.HUNTER_SURVIVAL -> listOf(
            slot(0, 0, "Raptor Str", SpellGlyph.RAPTOR_STRIKE, SpellSchoolColor.PHYSICAL, cd = 6f),
            slot(0, 1, "Mongoose", SpellGlyph.MONGOOSE_BITE, SpellSchoolColor.BLOOD, cd = 5f),
            slot(0, 2, "Counteratk", SpellGlyph.SWORD, SpellSchoolColor.FIRE, cd = 5f),
            slot(0, 3, "Immo Trap", SpellGlyph.EXPLOSIVE_TRAP, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 4, "Wyvern Stg", SpellGlyph.WYVERN_STING, SpellSchoolColor.FEL, cd = 15f),
            slot(0, 5, "Wing Clip", SpellGlyph.DAGGER, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 6, "Aimed Shot", SpellGlyph.AIMED_SHOT, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 7, "Auto Shot", SpellGlyph.BOW, SpellSchoolColor.NATURE, cd = 0.5f),
            slot(0, 8, "Freeze Trp", SpellGlyph.FREEZING_TRAP, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 9, "Mend Pet", SpellGlyph.MEND_PET, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Mark", SpellGlyph.HUNTERS_MARK, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 11, "Feign Dth", SpellGlyph.FEIGN_DEATH, SpellSchoolColor.SHADOW, cd = 15f),
        )

        // =========================================================================
        // PRIEST (WoW Forever: Shadow, Holy, Discipline)
        // - Devouring Plague & Shadow Word: Death: baseline in WoW Forever (NO Vampiric Touch)
        // - Penance (row 5) & Power Infusion (capstone): Discipline
        // - Prayer of Mending (capstone): Holy
        // =========================================================================
        WowSpecPreset.PRIEST_SHADOW -> listOf(
            slot(0, 0, "Mind Flay", SpellGlyph.MIND_FLAY, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 1, "Mind Blast", SpellGlyph.MIND_BLAST, SpellSchoolColor.SHADOW, cd = 8f),
            slot(0, 2, "SW: Pain", SpellGlyph.SW_PAIN, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 3, "Dev Plague", SpellGlyph.DEVOURING_PLAGUE, SpellSchoolColor.FEL, cd = 1.5f),
            slot(0, 4, "SW: Death", SpellGlyph.SW_DEATH, SpellSchoolColor.BLOOD, cd = 12f),
            slot(0, 5, "Shadowform", SpellGlyph.SHADOWFORM, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 6, "Vamp Emb", SpellGlyph.VAMPIRIC_EMBRACE, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 7, "PW: Shield", SpellGlyph.PW_SHIELD, SpellSchoolColor.HOLY, cd = 4f),
            slot(0, 8, "Psychic", SpellGlyph.PSYCHIC_SCREAM, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 9, "Dispel", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Fade", SpellGlyph.FADE, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 11, "Flash Heal", SpellGlyph.FLASH_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
        )
        WowSpecPreset.PRIEST_HOLY -> listOf(
            slot(0, 0, "Flash Heal", SpellGlyph.FLASH_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 1, "Pr Mending", SpellGlyph.PRAYER_OF_MENDING, SpellSchoolColor.HOLY, cd = 10f),
            slot(0, 2, "Renew", SpellGlyph.RENEW, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 3, "Great Heal", SpellGlyph.GREATER_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 4, "PW: Shield", SpellGlyph.PW_SHIELD, SpellSchoolColor.HOLY, cd = 4f),
            slot(0, 5, "Dispel", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 6, "Smite", SpellGlyph.SMITE, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 7, "SW: Pain", SpellGlyph.SW_PAIN, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 8, "Psychic", SpellGlyph.PSYCHIC_SCREAM, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 9, "Fade", SpellGlyph.FADE, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 10, "Fear Ward", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 11, "Fortitude", SpellGlyph.HEART, SpellSchoolColor.HOLY, cd = 1.5f),
        )
        WowSpecPreset.PRIEST_DISCIPLINE -> listOf(
            slot(0, 0, "Penance", SpellGlyph.PENANCE, SpellSchoolColor.HOLY, cd = 9f),
            slot(0, 1, "PW: Shield", SpellGlyph.PW_SHIELD, SpellSchoolColor.HOLY, cd = 4f),
            slot(0, 2, "Flash Heal", SpellGlyph.FLASH_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 3, "Power Inf", SpellGlyph.POWER_INFUSION, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 4, "Renew", SpellGlyph.RENEW, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 5, "Great Heal", SpellGlyph.GREATER_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 6, "Smite", SpellGlyph.SMITE, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 7, "Holy Fire", SpellGlyph.HOLY_FIRE, SpellSchoolColor.FIRE, cd = 10f),
            slot(0, 8, "Dispel", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 9, "Psychic", SpellGlyph.PSYCHIC_SCREAM, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 10, "Fade", SpellGlyph.FADE, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 11, "Fear Ward", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
        )

        // =========================================================================
        // SHAMAN (WoW Forever: Enhancement, Elemental, Restoration)
        // - Enhancement: Stormstrike, 5x Maelstrom Lightning Bolt, Rage of the Farseer, Fire Nova (NO Lava Lash)
        // - Elemental: Pure Lightning caster (Lava Burst removed in WoW Forever!) + Elemental Mastery
        // - Restoration: Riptide, Chain Heal, Water Shield, Call of the Elements, Mana Tide
        // =========================================================================
        WowSpecPreset.SHAMAN_ENHANCEMENT -> listOf(
            slot(0, 0, "Stormstrk", SpellGlyph.STORMSTRIKE, SpellSchoolColor.FROST, cd = 10f),
            slot(0, 1, "Earth Shk", SpellGlyph.EARTH_SHOCK, SpellSchoolColor.NATURE, cd = 6f),
            slot(0, 2, "Flame Shk", SpellGlyph.FLAME_SHOCK, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 3, "Lightning", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 4, "Rage Fars", SpellGlyph.RAGE_OF_FARSEER, SpellSchoolColor.HOLY, cd = 15f),
            slot(0, 5, "Fire Nova", SpellGlyph.FIRE_NOVA, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 6, "Magma Tot", SpellGlyph.TOTEM_FIRE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 7, "Lgt Shield", SpellGlyph.LIGHTNING_SHIELD, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 8, "Lesser Hl", SpellGlyph.HEALING_WAVE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 9, "Purge", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Windfury", SpellGlyph.WINDFURY, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 11, "Ghost Wolf", SpellGlyph.GHOST_WOLF, SpellSchoolColor.FROST, cd = 1.5f),
        )
        WowSpecPreset.SHAMAN_ELEMENTAL -> listOf(
            slot(0, 0, "Lightning", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 1, "Chain Lgt", SpellGlyph.CHAIN_LIGHTNING, SpellSchoolColor.FROST, cd = 6f),
            slot(0, 2, "Flame Shk", SpellGlyph.FLAME_SHOCK, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 3, "Earth Shk", SpellGlyph.EARTH_SHOCK, SpellSchoolColor.NATURE, cd = 6f),
            slot(0, 4, "Elem Mast", SpellGlyph.ELEMENTAL_MASTERY, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 5, "Fire Nova", SpellGlyph.FIRE_NOVA, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 6, "Searing", SpellGlyph.TOTEM_FIRE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 7, "Lesser Hl", SpellGlyph.HEALING_WAVE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 8, "Purge", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 9, "Frost Shk", SpellGlyph.FROST_SHOCK, SpellSchoolColor.FROST, cd = 6f),
            slot(0, 10, "Earthbind", SpellGlyph.TOTEM_EARTH, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 11, "Ghost Wolf", SpellGlyph.GHOST_WOLF, SpellSchoolColor.FROST, cd = 1.5f),
        )
        WowSpecPreset.SHAMAN_RESTORATION -> listOf(
            slot(0, 0, "Chain Heal", SpellGlyph.CHAIN_HEAL, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 1, "Riptide", SpellGlyph.RIPTIDE, SpellSchoolColor.FROST, cd = 6f),
            slot(0, 2, "Heal Wave", SpellGlyph.HEALING_WAVE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 3, "Lesser Hl", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 4, "Nat Swift", SpellGlyph.LEAF, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 5, "Water Shld", SpellGlyph.WATER_SHIELD, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 6, "Mana Tide", SpellGlyph.TOTEM_WATER, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 7, "Call Elem", SpellGlyph.CALL_OF_ELEMENTS, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(0, 8, "Earth Shk", SpellGlyph.EARTH_SHOCK, SpellSchoolColor.NATURE, cd = 6f),
            slot(0, 9, "Purge", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 10, "Windfury", SpellGlyph.TOTEM_AIR, SpellSchoolColor.FROST, cd = 1.5f),
            slot(0, 11, "Ghost Wolf", SpellGlyph.GHOST_WOLF, SpellSchoolColor.FROST, cd = 1.5f),
        )

        // =========================================================================
        // WARLOCK (WoW Forever: Affliction, Destruction, Demonology)
        // - Affliction: Wrack 31-pt capstone (2x DoT tick speed) + Nightfall Shadow Bolt
        // - Destruction: Incinerate 31-pt capstone + Immolate + Conflagrate + Shadowburn + Soul Fire (NO Chaos Bolt)
        // - Demonology: Soul Link + Pet Attack + Fel Domination (keeps demon alive!)
        // =========================================================================
        WowSpecPreset.WARLOCK_AFFLICTION -> listOf(
            slot(0, 0, "Wrack", SpellGlyph.WRACK, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 1, "Corruption", SpellGlyph.CORRUPTION, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 2, "Bane Agony", SpellGlyph.BANE_OF_AGONY, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 3, "Siphon Lf", SpellGlyph.SIPHON_LIFE, SpellSchoolColor.FEL, cd = 1.5f),
            slot(0, 4, "Shadow Blt", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 5, "Drain Life", SpellGlyph.DRAIN_LIFE, SpellSchoolColor.FEL, cd = 1.5f),
            slot(0, 6, "Life Tap", SpellGlyph.LIFE_TAP, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 7, "Fear", SpellGlyph.FEAR, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 8, "Death Coil", SpellGlyph.DEATH_COIL, SpellSchoolColor.FEL, cd = 15f),
            slot(0, 9, "Drain Soul", SpellGlyph.DRAIN_SOUL, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 10, "Demon Sac", SpellGlyph.DEMONIC_SACRIFICE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 11, "Healthstne", SpellGlyph.POTION, SpellSchoolColor.FEL, cd = 15f),
        )
        WowSpecPreset.WARLOCK_DESTRUCTION -> listOf(
            slot(0, 0, "Incinerate", SpellGlyph.INCINERATE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 1, "Immolate", SpellGlyph.IMMOLATE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 2, "Conflag", SpellGlyph.CONFLAGRATE, SpellSchoolColor.FIRE, cd = 10f),
            slot(0, 3, "Shadowburn", SpellGlyph.SHADOWBURN, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 4, "Soul Fire", SpellGlyph.SOUL_FIRE, SpellSchoolColor.FIRE, cd = 15f),
            slot(0, 5, "Bane Doom", SpellGlyph.BANE_OF_AGONY, SpellSchoolColor.SHADOW, cd = 15f),
            slot(0, 6, "Rain Fire", SpellGlyph.RAIN_OF_FIRE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 7, "Life Tap", SpellGlyph.LIFE_TAP, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 8, "Fear", SpellGlyph.FEAR, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 9, "Death Coil", SpellGlyph.DEATH_COIL, SpellSchoolColor.FEL, cd = 15f),
            slot(0, 10, "Demon Sac", SpellGlyph.DEMONIC_SACRIFICE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 11, "Healthstne", SpellGlyph.POTION, SpellSchoolColor.FEL, cd = 15f),
        )
        WowSpecPreset.WARLOCK_DEMONOLOGY -> listOf(
            slot(0, 0, "Shadow Blt", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 1, "Corruption", SpellGlyph.CORRUPTION, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 2, "Immolate", SpellGlyph.IMMOLATE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 3, "Soul Link", SpellGlyph.SOUL_LINK, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 4, "Pet Attack", SpellGlyph.DEMON_EYE, SpellSchoolColor.FEL, cd = 0.5f),
            slot(0, 5, "Drain Life", SpellGlyph.DRAIN_LIFE, SpellSchoolColor.FEL, cd = 1.5f),
            slot(0, 6, "Life Tap", SpellGlyph.LIFE_TAP, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 7, "Fear", SpellGlyph.FEAR, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 8, "Death Coil", SpellGlyph.DEATH_COIL, SpellSchoolColor.FEL, cd = 15f),
            slot(0, 9, "Demon Arm", SpellGlyph.SHIELD, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(0, 10, "Fel Dom", SpellGlyph.STAR, SpellSchoolColor.FEL, cd = 15f),
            slot(0, 11, "Healthstne", SpellGlyph.POTION, SpellSchoolColor.FEL, cd = 15f),
        )

        // =========================================================================
        // DRUID (WoW Forever: Feral Cat, Feral Bear, Balance, Restoration)
        // - Feral Cat: Shred, Rake, Rip, Ferocious Bite, Shifting Power (energy refill)
        // - Feral Bear: Primal Bite (Bear tank strike!), 5x Lacerate, Maul, Swipe, Demo Roar, Growl
        // - Restoration: Rejuvenation, Wild Growth, Swiftmend, Regrowth, Nat Swift, Tranquility (Bloom is passive!)
        // =========================================================================
        WowSpecPreset.DRUID_FERAL_CAT -> listOf(
            slot(0, 0, "Shred", SpellGlyph.SHRED, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 1, "Rake", SpellGlyph.RAKE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 2, "Rip", SpellGlyph.RIP, SpellSchoolColor.BLOOD, cd = 1f),
            slot(0, 3, "Feroc Bite", SpellGlyph.FEROCIOUS_BITE, SpellSchoolColor.FIRE, cd = 1f),
            slot(0, 4, "Shift Pwr", SpellGlyph.SHIFTING_POWER, SpellSchoolColor.NATURE, cd = 10f),
            slot(0, 5, "Prowl", SpellGlyph.PROWL, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 6, "Cat Form", SpellGlyph.CAT_FORM, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 7, "Bear Form", SpellGlyph.BEAR_FORM, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 8, "Rejuv", SpellGlyph.REJUVENATION, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 9, "Barkskin", SpellGlyph.BARKSKIN, SpellSchoolColor.UTILITY, cd = 15f),
            slot(0, 10, "Roots", SpellGlyph.ENTANGLING_ROOTS, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 11, "Travel", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE, cd = 1.5f),
        )
        WowSpecPreset.DRUID_FERAL_BEAR -> listOf(
            slot(0, 0, "Primal Bt", SpellGlyph.PRIMAL_BITE, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 1, "Lacerate", SpellGlyph.LACERATE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 2, "Maul", SpellGlyph.MAUL, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(0, 3, "Swipe", SpellGlyph.SWIPE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(0, 4, "Demo Roar", SpellGlyph.BATTLE_SHOUT, SpellSchoolColor.UTILITY, cd = 1.5f),
            slot(0, 5, "Growl", SpellGlyph.TAUNT, SpellSchoolColor.BLOOD, cd = 8f),
            slot(0, 6, "Barkskin", SpellGlyph.BARKSKIN, SpellSchoolColor.UTILITY, cd = 15f),
            slot(0, 7, "Bear Form", SpellGlyph.BEAR_FORM, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(0, 8, "Frenz Reg", SpellGlyph.HEART, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 9, "Faerie Fr", SpellGlyph.FAERIE_FIRE, SpellSchoolColor.ARCANE, cd = 6f),
            slot(0, 10, "Rejuv", SpellGlyph.REJUVENATION, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 11, "Travel", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE, cd = 1.5f),
        )
        WowSpecPreset.DRUID_BALANCE -> listOf(
            slot(0, 0, "Wrath", SpellGlyph.WRATH, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 1, "Starfire", SpellGlyph.STARFIRE, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 2, "Moonfire", SpellGlyph.MOONFIRE, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 3, "Swarm", SpellGlyph.INSECT_SWARM, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 4, "Moonkin", SpellGlyph.MOONKIN_FORM, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(0, 5, "Roots", SpellGlyph.ENTANGLING_ROOTS, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 6, "Barkskin", SpellGlyph.BARKSKIN, SpellSchoolColor.UTILITY, cd = 15f),
            slot(0, 7, "Innervate", SpellGlyph.INNERVATE, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 8, "Rejuv", SpellGlyph.REJUVENATION, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 9, "Heal Touch", SpellGlyph.HEALING_TOUCH, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Travel", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 11, "MotW", SpellGlyph.PAW, SpellSchoolColor.NATURE, cd = 1.5f),
        )
        WowSpecPreset.DRUID_RESTORATION -> listOf(
            slot(0, 0, "Rejuv", SpellGlyph.REJUVENATION, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 1, "Wild Grwth", SpellGlyph.WILD_GROWTH, SpellSchoolColor.NATURE, cd = 8f),
            slot(0, 2, "Swiftmend", SpellGlyph.SWIFTMEND, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 3, "Regrowth", SpellGlyph.REGROWTH, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 4, "Heal Touch", SpellGlyph.HEALING_TOUCH, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 5, "Nat Swift", SpellGlyph.LEAF, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 6, "Tranquil", SpellGlyph.TRANQUILITY, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 7, "Innervate", SpellGlyph.INNERVATE, SpellSchoolColor.FROST, cd = 15f),
            slot(0, 8, "Barkskin", SpellGlyph.BARKSKIN, SpellSchoolColor.UTILITY, cd = 15f),
            slot(0, 9, "Roots", SpellGlyph.ENTANGLING_ROOTS, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 10, "Travel", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(0, 11, "MotW", SpellGlyph.PAW, SpellSchoolColor.NATURE, cd = 1.5f),
        )
    }

    /**
     * Bar 2 (`Shift+1` through `Shift+=`) tailored to each WoW Forever class & spec:
     * openers, secondary abilities, stances/seals/totems, class utility, potions, bandage & mount.
     */
    fun shiftBarForSpec(spec: WowSpecPreset): List<SpellSlot> = when (spec.wowClass) {
        WowClassPreset.ROGUE -> listOf(
            slot(1, 0, "Blind", SpellGlyph.BLIND, SpellSchoolColor.FEL, cd = 15f),
            slot(1, 1, "Gouge", SpellGlyph.GOUGE, SpellSchoolColor.PHYSICAL, cd = 10f),
            slot(1, 2, "Rupture", SpellGlyph.RUPTURE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(1, 3, "Expose Arm", SpellGlyph.EXPOSE_ARMOR, SpellSchoolColor.PHYSICAL, cd = 1f),
            slot(1, 4, "Garrote", SpellGlyph.GARROTE, SpellSchoolColor.BLOOD, cd = 1f),
            slot(1, 5, "Cheap Shot", SpellGlyph.CHEAP_SHOT, SpellSchoolColor.BLOOD, cd = 1f),
            slot(1, 6, "Feint", SpellGlyph.FEINT, SpellSchoolColor.SHADOW, cd = 10f),
            slot(1, 7, "Sap", SpellGlyph.SAP, SpellSchoolColor.SHADOW, cd = 1f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Thistl Tea", SpellGlyph.VENOM, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.WARRIOR -> listOf(
            slot(1, 0, "Intercept", SpellGlyph.CHARGE, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 1, "Rend", SpellGlyph.REND, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(1, 2, "Sunder", SpellGlyph.SUNDER_ARMOR, SpellSchoolColor.PHYSICAL, cd = 1.5f),
            slot(1, 3, "Demo Shout", SpellGlyph.DEMON_EYE, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(1, 4, "Battle St", SpellGlyph.SWORD, SpellSchoolColor.UTILITY, cd = 1.5f),
            slot(1, 5, "Def Stance", SpellGlyph.SHIELD, SpellSchoolColor.FROST, cd = 1.5f),
            slot(1, 6, "Zerk Stnc", SpellGlyph.AXE, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(1, 7, "Shield Wll", SpellGlyph.SHIELD_WALL, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Trinket 1", SpellGlyph.STAR, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.MAGE -> listOf(
            slot(1, 0, "Arc. Int", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 1, "Ice Armor", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, cd = 1.5f),
            slot(1, 2, "Arc Expl", SpellGlyph.ARCANE_WRATH, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 3, "Flamestrk", SpellGlyph.FLAME, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(1, 4, "Nova", SpellGlyph.FROST_NOVA, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 5, "Decipher", SpellGlyph.SCROLL, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 6, "Remove Crs", SpellGlyph.CLEANSE, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 7, "Mana Gem", SpellGlyph.STAR, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Wand", SpellGlyph.ARCANE_MISSILES, SpellSchoolColor.UTILITY, cd = 0f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.PALADIN -> listOf(
            slot(1, 0, "Seal Right", SpellGlyph.SEAL_OF_RIGHTEOUSNESS, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 1, "Seal Cmd", SpellGlyph.SEAL_OF_COMMAND, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 2, "Seal Fury", SpellGlyph.SEAL_OF_FURY, SpellSchoolColor.BLOOD, cd = 1.5f),
            slot(1, 3, "Kings", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 4, "Might", SpellGlyph.SWORD, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 5, "Wisdom", SpellGlyph.STAR, SpellSchoolColor.FROST, cd = 1.5f),
            slot(1, 6, "BoP", SpellGlyph.DIVINE_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 7, "Redemption", SpellGlyph.LAY_ON_HANDS, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Charger", SpellGlyph.MOUNT, SpellSchoolColor.HOLY, cd = 3f),
        )
        WowClassPreset.HUNTER -> listOf(
            slot(1, 0, "Aspect Hwk", SpellGlyph.SUMMON_HAWK, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 1, "Cheetah", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 2, "Pet Attack", SpellGlyph.PAW, SpellSchoolColor.BLOOD, cd = 0f),
            slot(1, 3, "Call Pet", SpellGlyph.MEND_PET, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 4, "Trueshot", SpellGlyph.TRUESHOT_AURA, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 5, "Frost Trap", SpellGlyph.FREEZING_TRAP, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 6, "Scatter", SpellGlyph.TARGET, SpellSchoolColor.FIRE, cd = 15f),
            slot(1, 7, "Tranquil", SpellGlyph.STAR, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.PRIEST -> listOf(
            slot(1, 0, "Fortitude", SpellGlyph.HEART, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 1, "Inner Fire", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 2, "Fear Ward", SpellGlyph.PW_SHIELD, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 3, "Prayer Hl", SpellGlyph.PRAYER_OF_MENDING, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 4, "Holy Nova", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 5, "Mana Burn", SpellGlyph.MIND_BLAST, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(1, 6, "Shackle", SpellGlyph.STAR, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 7, "Resurrect", SpellGlyph.GREATER_HEAL, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Wand", SpellGlyph.SMITE, SpellSchoolColor.UTILITY, cd = 0f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.SHAMAN -> listOf(
            slot(1, 0, "Call Elem", SpellGlyph.CALL_OF_ELEMENTS, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 1, "Str Earth", SpellGlyph.TOTEM_EARTH, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 2, "Grace Air", SpellGlyph.TOTEM_AIR, SpellSchoolColor.FROST, cd = 1.5f),
            slot(1, 3, "Mana Sprg", SpellGlyph.TOTEM_WATER, SpellSchoolColor.FROST, cd = 1.5f),
            slot(1, 4, "Tremor", SpellGlyph.TOTEM, SpellSchoolColor.UTILITY, cd = 1.5f),
            slot(1, 5, "Grounding", SpellGlyph.LIGHTNING_SHIELD, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 6, "Cure Pois", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 7, "Anc Spirit", SpellGlyph.HEALING_WAVE, SpellSchoolColor.HOLY, cd = 1.5f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.WARLOCK -> listOf(
            slot(1, 0, "Curse Elem", SpellGlyph.BANE_OF_AGONY, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 1, "Bane Havoc", SpellGlyph.BANE_OF_HAVOC, SpellSchoolColor.SHADOW, cd = 15f),
            slot(1, 2, "Rain Fire", SpellGlyph.RAIN_OF_FIRE, SpellSchoolColor.FIRE, cd = 1.5f),
            slot(1, 3, "Howl Terr", SpellGlyph.FEAR, SpellSchoolColor.SHADOW, cd = 15f),
            slot(1, 4, "Banish", SpellGlyph.SOUL_LINK, SpellSchoolColor.FEL, cd = 1.5f),
            slot(1, 5, "Soulstone", SpellGlyph.DRAIN_SOUL, SpellSchoolColor.SHADOW, cd = 15f),
            slot(1, 6, "Dark Pact", SpellGlyph.LIFE_TAP, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(1, 7, "Demon Arm", SpellGlyph.SHIELD, SpellSchoolColor.SHADOW, cd = 1.5f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Wand", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.UTILITY, cd = 0f),
            slot(1, 11, "Dreadsteed", SpellGlyph.MOUNT, SpellSchoolColor.FIRE, cd = 3f),
        )
        WowClassPreset.DRUID -> listOf(
            slot(1, 0, "Faerie Fr", SpellGlyph.FAERIE_FIRE, SpellSchoolColor.ARCANE, cd = 6f),
            slot(1, 1, "MotW", SpellGlyph.PAW, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 2, "Thorns", SpellGlyph.BARKSKIN, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 3, "Abolish P", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, cd = 1.5f),
            slot(1, 4, "Remove Crs", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 1.5f),
            slot(1, 5, "Hurricane", SpellGlyph.LIGHTNING, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 6, "Tranquil", SpellGlyph.TRANQUILITY, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 7, "Rebirth", SpellGlyph.INNERVATE, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
        WowClassPreset.ACTION_BAR -> listOf(
            slot(1, 0, "Shift 1", SpellGlyph.SWORD, SpellSchoolColor.FIRE),
            slot(1, 1, "Shift 2", SpellGlyph.STAR, SpellSchoolColor.ARCANE),
            slot(1, 2, "Shift 3", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL),
            slot(1, 3, "Shift 4", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST),
            slot(1, 4, "Shift 5", SpellGlyph.HEAL_CROSS, SpellSchoolColor.HOLY),
            slot(1, 5, "Shift 6", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
            slot(1, 6, "Trinket 1", SpellGlyph.STAR, SpellSchoolColor.HOLY, cd = 15f),
            slot(1, 7, "Trinket 2", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, cd = 15f),
            slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 15f),
            slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 15f),
            slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 15f),
            slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
        )
    }

    private val universalUtilityTemplates: List<SpellTemplate> = listOf(
        tpl("Auto Atk", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, 0f),
        tpl("Interact", SpellGlyph.TARGET, SpellSchoolColor.UTILITY, 0f),
        tpl("HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, 15f),
        tpl("Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, 15f),
        tpl("Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, 15f),
        tpl("Trinket 1", SpellGlyph.STAR, SpellSchoolColor.HOLY, 15f),
        tpl("Trinket 2", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, 15f),
        tpl("Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, 3f),
        tpl("Hearth", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, 15f),
        tpl("Fishing", SpellGlyph.FISH, SpellSchoolColor.FROST, 0.5f),
    )

    /**
     * Complete WoW Forever class spellbook (~25-38 authentic active abilities per class)
     * combining all specs of that class plus trainer/baseline/utility abilities.
     */
    fun fullClassSpellbook(wowClass: WowClassPreset): List<SpellTemplate> {
        val specTemplates = WowSpecPreset.forClass(wowClass).flatMap { spec ->
            (mainBarForSpec(spec) + shiftBarForSpec(spec)).map {
                SpellTemplate(it.label, it.glyph, it.school, it.cooldownSeconds)
            }
        }
        val classExtras = when (wowClass) {
            WowClassPreset.ROGUE -> listOf(
                tpl("Backstab", SpellGlyph.BACKSTAB, SpellSchoolColor.BLOOD, 1f),
                tpl("Mutilate", SpellGlyph.MUTILATE, SpellSchoolColor.FEL, 1f),
                tpl("Death Mark", SpellGlyph.DEATH_MARK, SpellSchoolColor.SHADOW, 15f),
                tpl("Shank", SpellGlyph.SHANK, SpellSchoolColor.FEL, 6f),
                tpl("Hemorrhage", SpellGlyph.HEMORRHAGE, SpellSchoolColor.BLOOD, 1f),
                tpl("Ghostly", SpellGlyph.GHOSTLY_STRIKE, SpellSchoolColor.SHADOW, 15f),
                tpl("Premed", SpellGlyph.PREMEDITATION, SpellSchoolColor.ARCANE, 15f),
                tpl("Ambush", SpellGlyph.AMBUSH, SpellSchoolColor.BLOOD, 1f),
                tpl("Cold Blood", SpellGlyph.COLD_BLOOD, SpellSchoolColor.FROST, 15f),
                tpl("Riposte", SpellGlyph.RIPOSTE, SpellSchoolColor.PHYSICAL, 6f),
                tpl("Expose Arm", SpellGlyph.EXPOSE_ARMOR, SpellSchoolColor.PHYSICAL, 1f),
                tpl("Gouge", SpellGlyph.GOUGE, SpellSchoolColor.PHYSICAL, 10f),
                tpl("Cheap Shot", SpellGlyph.CHEAP_SHOT, SpellSchoolColor.BLOOD, 1f),
                tpl("Garrote", SpellGlyph.GARROTE, SpellSchoolColor.BLOOD, 1f),
                tpl("Sap", SpellGlyph.SAP, SpellSchoolColor.SHADOW, 1f),
                tpl("Feint", SpellGlyph.FEINT, SpellSchoolColor.SHADOW, 10f),
                tpl("Pick Pckt", SpellGlyph.SCROLL, SpellSchoolColor.UTILITY, 0f),
                tpl("Distract", SpellGlyph.TARGET, SpellSchoolColor.UTILITY, 15f),
                tpl("Throw", SpellGlyph.BOW, SpellSchoolColor.PHYSICAL, 0f),
                tpl("Preparation", SpellGlyph.STAR, SpellSchoolColor.SHADOW, 15f),
            )
            WowClassPreset.WARRIOR -> listOf(
                tpl("Victory R", SpellGlyph.VICTORY_RUSH, SpellSchoolColor.HOLY, 1.5f),
                tpl("Mortal Str", SpellGlyph.MORTAL_STRIKE, SpellSchoolColor.BLOOD, 6f),
                tpl("Bloodthrst", SpellGlyph.BLOODTHIRST, SpellSchoolColor.BLOOD, 6f),
                tpl("Shield Slm", SpellGlyph.SHIELD_SLAM, SpellSchoolColor.HOLY, 6f),
                tpl("Slam", SpellGlyph.SLAM, SpellSchoolColor.PHYSICAL, 1.5f),
                tpl("Death Wish", SpellGlyph.DEATH_WISH, SpellSchoolColor.BLOOD, 15f),
                tpl("Bloodrage", SpellGlyph.BLOODRAGE, SpellSchoolColor.BLOOD, 15f),
                tpl("Conc Blow", SpellGlyph.CONCUSSION_BLOW, SpellSchoolColor.HOLY, 15f),
                tpl("Sweeping", SpellGlyph.SWEEPING_STRIKES, SpellSchoolColor.FIRE, 15f),
                tpl("Overpower", SpellGlyph.OVERPOWER, SpellSchoolColor.FIRE, 5f),
                tpl("Whirlwind", SpellGlyph.WHIRLWIND, SpellSchoolColor.PHYSICAL, 10f),
                tpl("Execute", SpellGlyph.EXECUTE, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Revenge", SpellGlyph.REVENGE, SpellSchoolColor.BLOOD, 5f),
                tpl("Cleave", SpellGlyph.CLEAVE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Rend", SpellGlyph.REND, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Shield Bsh", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL, 12f),
                tpl("Disarm", SpellGlyph.DAGGER, SpellSchoolColor.PHYSICAL, 15f),
                tpl("Last Stand", SpellGlyph.HEART, SpellSchoolColor.BLOOD, 15f),
                tpl("Reckless", SpellGlyph.SKULL, SpellSchoolColor.BLOOD, 15f),
                tpl("Retaliate", SpellGlyph.SWORD, SpellSchoolColor.FIRE, 15f),
                tpl("Intim Sht", SpellGlyph.PSYCHIC_SCREAM, SpellSchoolColor.SHADOW, 15f),
                tpl("Mock Blow", SpellGlyph.TAUNT, SpellSchoolColor.BLOOD, 15f),
                tpl("Challeng", SpellGlyph.BATTLE_SHOUT, SpellSchoolColor.BLOOD, 15f),
            )
            WowClassPreset.MAGE -> listOf(
                tpl("Arc Blast", SpellGlyph.ARCANE_BLAST, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Arc Wrath", SpellGlyph.ARCANE_WRATH, SpellSchoolColor.ARCANE, 6f),
                tpl("Frostfire", SpellGlyph.FROSTFIRE_BOLT, SpellSchoolColor.FIRE, 1.5f),
                tpl("Ice Lance", SpellGlyph.ICE_LANCE, SpellSchoolColor.FROST, 1.5f),
                tpl("Missiles", SpellGlyph.ARCANE_MISSILES, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Arc Power", SpellGlyph.ARCANE_POWER, SpellSchoolColor.ARCANE, 15f),
                tpl("Pyroblast", SpellGlyph.PYROBLAST, SpellSchoolColor.FIRE, 1.5f),
                tpl("Fire Blst", SpellGlyph.FIRE_BLAST, SpellSchoolColor.FIRE, 8f),
                tpl("Scorch", SpellGlyph.SCORCH, SpellSchoolColor.FIRE, 1.5f),
                tpl("Combust", SpellGlyph.COMBUSTION, SpellSchoolColor.FIRE, 15f),
                tpl("Blast Wv", SpellGlyph.BLAST_WAVE, SpellSchoolColor.FIRE, 15f),
                tpl("Cone", SpellGlyph.CONE_OF_COLD, SpellSchoolColor.FROST, 10f),
                tpl("Blizzard", SpellGlyph.BLIZZARD, SpellSchoolColor.FROST, 1.5f),
                tpl("Ice Blk", SpellGlyph.ICE_BLOCK, SpellSchoolColor.FROST, 15f),
                tpl("Cold Snap", SpellGlyph.FROST_NOVA, SpellSchoolColor.FROST, 15f),
                tpl("Counter", SpellGlyph.COUNTERSPELL, SpellSchoolColor.ARCANE, 15f),
                tpl("Poly", SpellGlyph.POLYMORPH, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Evocate", SpellGlyph.EVOCATION, SpellSchoolColor.ARCANE, 15f),
                tpl("Decipher", SpellGlyph.SCROLL, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Slow Fall", SpellGlyph.WING_BLINK, SpellSchoolColor.FROST, 1.5f),
                tpl("Fire Ward", SpellGlyph.FLAME, SpellSchoolColor.FIRE, 15f),
                tpl("Frost Ward", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, 15f),
            )
            WowClassPreset.PALADIN -> listOf(
                tpl("Holy Strk", SpellGlyph.HOLY_STRIKE, SpellSchoolColor.HOLY, 6f),
                tpl("Seal Right", SpellGlyph.SEAL_OF_RIGHTEOUSNESS, SpellSchoolColor.HOLY, 1.5f),
                tpl("Seal Cmd", SpellGlyph.SEAL_OF_COMMAND, SpellSchoolColor.HOLY, 1.5f),
                tpl("Seal Fury", SpellGlyph.SEAL_OF_FURY, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Right Fury", SpellGlyph.RIGHTEOUS_FURY, SpellSchoolColor.FIRE, 1.5f),
                tpl("Lgt Vigil", SpellGlyph.LIGHTS_VIGIL, SpellSchoolColor.HOLY, 15f),
                tpl("Judgement", SpellGlyph.JUDGEMENT, SpellSchoolColor.HOLY, 8f),
                tpl("Consecrate", SpellGlyph.CONSECRATION, SpellSchoolColor.HOLY, 8f),
                tpl("Hmr Wrath", SpellGlyph.HAMMER_OF_WRATH, SpellSchoolColor.HOLY, 6f),
                tpl("Hammer Stn", SpellGlyph.HAMMER_OF_JUSTICE, SpellSchoolColor.HOLY, 15f),
                tpl("Holy Shock", SpellGlyph.HOLY_SHOCK, SpellSchoolColor.HOLY, 15f),
                tpl("Exorcism", SpellGlyph.EXORCISM, SpellSchoolColor.HOLY, 15f),
                tpl("Flash Lgt", SpellGlyph.FLASH_OF_LIGHT, SpellSchoolColor.HOLY, 1.5f),
                tpl("Div Shield", SpellGlyph.DIVINE_SHIELD, SpellSchoolColor.HOLY, 15f),
                tpl("Lay Hands", SpellGlyph.LAY_ON_HANDS, SpellSchoolColor.HOLY, 15f),
                tpl("Freedom", SpellGlyph.BLESSING_FREEDOM, SpellSchoolColor.HOLY, 15f),
                tpl("Cleanse", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, 1.5f),
                tpl("Repentance", SpellGlyph.STAR, SpellSchoolColor.HOLY, 15f),
                tpl("Div Favor", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, 15f),
                tpl("Holy Wrath", SpellGlyph.CONSECRATION, SpellSchoolColor.HOLY, 15f),
                tpl("Sacrifice", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, 15f),
                tpl("Salvation", SpellGlyph.WING_BLINK, SpellSchoolColor.HOLY, 1.5f),
            )
            WowClassPreset.HUNTER -> listOf(
                tpl("Summ Hawk", SpellGlyph.SUMMON_HAWK, SpellSchoolColor.HOLY, 12f),
                tpl("Sniper Sht", SpellGlyph.SNIPER_SHOT, SpellSchoolColor.BLOOD, 10f),
                tpl("Aimed Shot", SpellGlyph.AIMED_SHOT, SpellSchoolColor.FIRE, 6f),
                tpl("Multi-Shot", SpellGlyph.MULTI_SHOT, SpellSchoolColor.NATURE, 10f),
                tpl("Arcane Sht", SpellGlyph.ARCANE_SHOT, SpellSchoolColor.ARCANE, 6f),
                tpl("Serpent", SpellGlyph.SERPENT_STING, SpellSchoolColor.NATURE, 1.5f),
                tpl("Wyvern Stg", SpellGlyph.WYVERN_STING, SpellSchoolColor.FEL, 15f),
                tpl("Bestial Wr", SpellGlyph.BESTIAL_WRATH, SpellSchoolColor.FIRE, 15f),
                tpl("Intimidate", SpellGlyph.INTIMIDATION, SpellSchoolColor.BLOOD, 15f),
                tpl("Trueshot", SpellGlyph.TRUESHOT_AURA, SpellSchoolColor.HOLY, 1.5f),
                tpl("Rapid Fire", SpellGlyph.RAPID_FIRE, SpellSchoolColor.FIRE, 15f),
                tpl("Mark", SpellGlyph.HUNTERS_MARK, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Raptor Str", SpellGlyph.RAPTOR_STRIKE, SpellSchoolColor.PHYSICAL, 6f),
                tpl("Mongoose", SpellGlyph.MONGOOSE_BITE, SpellSchoolColor.BLOOD, 5f),
                tpl("Counteratk", SpellGlyph.SWORD, SpellSchoolColor.FIRE, 5f),
                tpl("Freeze Trp", SpellGlyph.FREEZING_TRAP, SpellSchoolColor.FROST, 15f),
                tpl("Immo Trap", SpellGlyph.EXPLOSIVE_TRAP, SpellSchoolColor.FIRE, 15f),
                tpl("Explo Trap", SpellGlyph.EXPLOSIVE_TRAP, SpellSchoolColor.FIRE, 15f),
                tpl("Concuss", SpellGlyph.CONCUSSIVE_SHOT, SpellSchoolColor.ARCANE, 12f),
                tpl("Feign Dth", SpellGlyph.FEIGN_DEATH, SpellSchoolColor.SHADOW, 15f),
                tpl("Mend Pet", SpellGlyph.MEND_PET, SpellSchoolColor.NATURE, 1.5f),
                tpl("Viper Stg", SpellGlyph.VENOM, SpellSchoolColor.FROST, 1.5f),
                tpl("Flare", SpellGlyph.STAR, SpellSchoolColor.HOLY, 15f),
                tpl("Deterrence", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL, 15f),
            )
            WowClassPreset.PRIEST -> listOf(
                tpl("Penance", SpellGlyph.PENANCE, SpellSchoolColor.HOLY, 9f),
                tpl("Pr Mending", SpellGlyph.PRAYER_OF_MENDING, SpellSchoolColor.HOLY, 10f),
                tpl("Dev Plague", SpellGlyph.DEVOURING_PLAGUE, SpellSchoolColor.FEL, 1.5f),
                tpl("SW: Death", SpellGlyph.SW_DEATH, SpellSchoolColor.BLOOD, 12f),
                tpl("Vamp Emb", SpellGlyph.VAMPIRIC_EMBRACE, SpellSchoolColor.SHADOW, 10f),
                tpl("Holy Fire", SpellGlyph.HOLY_FIRE, SpellSchoolColor.FIRE, 10f),
                tpl("PW: Shield", SpellGlyph.PW_SHIELD, SpellSchoolColor.HOLY, 4f),
                tpl("Power Inf", SpellGlyph.POWER_INFUSION, SpellSchoolColor.ARCANE, 15f),
                tpl("Renew", SpellGlyph.RENEW, SpellSchoolColor.HOLY, 1.5f),
                tpl("Flash Heal", SpellGlyph.FLASH_HEAL, SpellSchoolColor.HOLY, 1.5f),
                tpl("Great Heal", SpellGlyph.GREATER_HEAL, SpellSchoolColor.HOLY, 1.5f),
                tpl("Smite", SpellGlyph.SMITE, SpellSchoolColor.HOLY, 1.5f),
                tpl("Shadowform", SpellGlyph.SHADOWFORM, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Mind Flay", SpellGlyph.MIND_FLAY, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Mind Blast", SpellGlyph.MIND_BLAST, SpellSchoolColor.SHADOW, 8f),
                tpl("SW: Pain", SpellGlyph.SW_PAIN, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Psychic", SpellGlyph.PSYCHIC_SCREAM, SpellSchoolColor.SHADOW, 15f),
                tpl("Fade", SpellGlyph.FADE, SpellSchoolColor.SHADOW, 15f),
                tpl("Silence", SpellGlyph.COUNTERSPELL, SpellSchoolColor.SHADOW, 15f),
                tpl("Lightwell", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, 15f),
                tpl("Mind Cntrl", SpellGlyph.ARCANE, SpellSchoolColor.SHADOW, 1.5f),
            )
            WowClassPreset.SHAMAN -> listOf(
                tpl("Stormstrk", SpellGlyph.STORMSTRIKE, SpellSchoolColor.FROST, 10f),
                tpl("Rage Fars", SpellGlyph.RAGE_OF_FARSEER, SpellSchoolColor.HOLY, 15f),
                tpl("Elem Mast", SpellGlyph.ELEMENTAL_MASTERY, SpellSchoolColor.FIRE, 15f),
                tpl("Fire Nova", SpellGlyph.FIRE_NOVA, SpellSchoolColor.FIRE, 15f),
                tpl("Riptide", SpellGlyph.RIPTIDE, SpellSchoolColor.FROST, 6f),
                tpl("Water Shld", SpellGlyph.WATER_SHIELD, SpellSchoolColor.FROST, 1.5f),
                tpl("Call Elem", SpellGlyph.CALL_OF_ELEMENTS, SpellSchoolColor.HOLY, 1.5f),
                tpl("Chain Lgt", SpellGlyph.CHAIN_LIGHTNING, SpellSchoolColor.FROST, 6f),
                tpl("Chain Heal", SpellGlyph.CHAIN_HEAL, SpellSchoolColor.NATURE, 1.5f),
                tpl("Heal Wave", SpellGlyph.HEALING_WAVE, SpellSchoolColor.NATURE, 1.5f),
                tpl("Earth Shk", SpellGlyph.EARTH_SHOCK, SpellSchoolColor.NATURE, 6f),
                tpl("Flame Shk", SpellGlyph.FLAME_SHOCK, SpellSchoolColor.FIRE, 6f),
                tpl("Frost Shk", SpellGlyph.FROST_SHOCK, SpellSchoolColor.FROST, 6f),
                tpl("Windfury", SpellGlyph.WINDFURY, SpellSchoolColor.FROST, 1.5f),
                tpl("Ghost Wolf", SpellGlyph.GHOST_WOLF, SpellSchoolColor.FROST, 1.5f),
                tpl("Lgt Shield", SpellGlyph.LIGHTNING_SHIELD, SpellSchoolColor.FROST, 1.5f),
                tpl("Magma Tot", SpellGlyph.TOTEM_FIRE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Stoneclaw", SpellGlyph.TOTEM_EARTH, SpellSchoolColor.UTILITY, 15f),
                tpl("Stoneskin", SpellGlyph.SHIELD, SpellSchoolColor.NATURE, 1.5f),
                tpl("Disease", SpellGlyph.CLEANSE, SpellSchoolColor.NATURE, 1.5f),
                tpl("Water Walk", SpellGlyph.TOTEM_WATER, SpellSchoolColor.FROST, 1.5f),
            )
            WowClassPreset.WARLOCK -> listOf(
                tpl("Wrack", SpellGlyph.WRACK, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Incinerate", SpellGlyph.INCINERATE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Conflag", SpellGlyph.CONFLAGRATE, SpellSchoolColor.FIRE, 10f),
                tpl("Shadowburn", SpellGlyph.SHADOWBURN, SpellSchoolColor.SHADOW, 15f),
                tpl("Soul Fire", SpellGlyph.SOUL_FIRE, SpellSchoolColor.FIRE, 15f),
                tpl("Rain Fire", SpellGlyph.RAIN_OF_FIRE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Bane Havoc", SpellGlyph.BANE_OF_HAVOC, SpellSchoolColor.SHADOW, 15f),
                tpl("Corruption", SpellGlyph.CORRUPTION, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Bane Agony", SpellGlyph.BANE_OF_AGONY, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Siphon Lf", SpellGlyph.SIPHON_LIFE, SpellSchoolColor.FEL, 1.5f),
                tpl("Immolate", SpellGlyph.IMMOLATE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Drain Life", SpellGlyph.DRAIN_LIFE, SpellSchoolColor.FEL, 1.5f),
                tpl("Drain Soul", SpellGlyph.DRAIN_SOUL, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Life Tap", SpellGlyph.LIFE_TAP, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Fear", SpellGlyph.FEAR, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Death Coil", SpellGlyph.DEATH_COIL, SpellSchoolColor.FEL, 15f),
                tpl("Demon Sac", SpellGlyph.DEMONIC_SACRIFICE, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Soul Link", SpellGlyph.SOUL_LINK, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Hellfire", SpellGlyph.HELLFIRE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Searing Pn", SpellGlyph.FIRE_BLAST, SpellSchoolColor.FIRE, 1.5f),
                tpl("Drain Mana", SpellGlyph.EVOCATION, SpellSchoolColor.FROST, 1.5f),
                tpl("Curse Shdw", SpellGlyph.DEMON_EYE, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Fel Dom", SpellGlyph.STAR, SpellSchoolColor.FEL, 15f),
            )
            WowClassPreset.DRUID -> listOf(
                tpl("Shred", SpellGlyph.SHRED, SpellSchoolColor.BLOOD, 1f),
                tpl("Rake", SpellGlyph.RAKE, SpellSchoolColor.BLOOD, 1f),
                tpl("Rip", SpellGlyph.RIP, SpellSchoolColor.BLOOD, 1f),
                tpl("Feroc Bite", SpellGlyph.FEROCIOUS_BITE, SpellSchoolColor.FIRE, 1f),
                tpl("Shift Pwr", SpellGlyph.SHIFTING_POWER, SpellSchoolColor.NATURE, 10f),
                tpl("Primal Bt", SpellGlyph.PRIMAL_BITE, SpellSchoolColor.FIRE, 6f),
                tpl("Lacerate", SpellGlyph.LACERATE, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Maul", SpellGlyph.MAUL, SpellSchoolColor.PHYSICAL, 1.5f),
                tpl("Swipe", SpellGlyph.SWIPE, SpellSchoolColor.FIRE, 1.5f),
                tpl("Faerie Fr", SpellGlyph.FAERIE_FIRE, SpellSchoolColor.ARCANE, 6f),
                tpl("Wild Grwth", SpellGlyph.WILD_GROWTH, SpellSchoolColor.NATURE, 8f),
                tpl("Swiftmend", SpellGlyph.SWIFTMEND, SpellSchoolColor.NATURE, 15f),
                tpl("Tranquil", SpellGlyph.TRANQUILITY, SpellSchoolColor.NATURE, 15f),
                tpl("Wrath", SpellGlyph.WRATH, SpellSchoolColor.NATURE, 1.5f),
                tpl("Starfire", SpellGlyph.STARFIRE, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Moonfire", SpellGlyph.MOONFIRE, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Swarm", SpellGlyph.INSECT_SWARM, SpellSchoolColor.NATURE, 1.5f),
                tpl("Moonkin", SpellGlyph.MOONKIN_FORM, SpellSchoolColor.ARCANE, 1.5f),
                tpl("Prowl", SpellGlyph.PROWL, SpellSchoolColor.SHADOW, 10f),
                tpl("Barkskin", SpellGlyph.BARKSKIN, SpellSchoolColor.UTILITY, 15f),
                tpl("Rejuv", SpellGlyph.REJUVENATION, SpellSchoolColor.NATURE, 1.5f),
                tpl("Regrowth", SpellGlyph.REGROWTH, SpellSchoolColor.NATURE, 1.5f),
                tpl("Heal Touch", SpellGlyph.HEALING_TOUCH, SpellSchoolColor.NATURE, 1.5f),
                tpl("Innervate", SpellGlyph.INNERVATE, SpellSchoolColor.FROST, 15f),
                tpl("Roots", SpellGlyph.ENTANGLING_ROOTS, SpellSchoolColor.NATURE, 1.5f),
                tpl("Cat Form", SpellGlyph.CAT_FORM, SpellSchoolColor.FIRE, 1.5f),
                tpl("Bear Form", SpellGlyph.BEAR_FORM, SpellSchoolColor.BLOOD, 1.5f),
                tpl("Claw", SpellGlyph.REND, SpellSchoolColor.PHYSICAL, 1f),
                tpl("Ravage", SpellGlyph.AMBUSH, SpellSchoolColor.BLOOD, 1f),
                tpl("Pounce", SpellGlyph.CHEAP_SHOT, SpellSchoolColor.BLOOD, 1f),
                tpl("Growl", SpellGlyph.TAUNT, SpellSchoolColor.BLOOD, 8f),
                tpl("Bash", SpellGlyph.FIST, SpellSchoolColor.PHYSICAL, 15f),
                tpl("Feral Chrg", SpellGlyph.CHARGE, SpellSchoolColor.BLOOD, 15f),
                tpl("Dash", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.FIRE, 15f),
            )
            WowClassPreset.ACTION_BAR -> listOf(
                tpl("Sinister", SpellGlyph.SINISTER_STRIKE, SpellSchoolColor.PHYSICAL, 1f),
                tpl("Mortal Str", SpellGlyph.MORTAL_STRIKE, SpellSchoolColor.BLOOD, 6f),
                tpl("Frostbolt", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, 1.5f),
                tpl("Fireball", SpellGlyph.FIREBALL, SpellSchoolColor.FIRE, 1.5f),
                tpl("Holy Strk", SpellGlyph.HOLY_STRIKE, SpellSchoolColor.HOLY, 6f),
                tpl("Aimed Shot", SpellGlyph.AIMED_SHOT, SpellSchoolColor.FIRE, 6f),
                tpl("Penance", SpellGlyph.PENANCE, SpellSchoolColor.HOLY, 9f),
                tpl("Stormstrk", SpellGlyph.STORMSTRIKE, SpellSchoolColor.FROST, 10f),
                tpl("Wrack", SpellGlyph.WRACK, SpellSchoolColor.SHADOW, 1.5f),
                tpl("Shred", SpellGlyph.SHRED, SpellSchoolColor.BLOOD, 1f),
                tpl("Kick", SpellGlyph.KICK, SpellSchoolColor.BLOOD, 10f),
                tpl("Blink", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, 15f),
            )
        }
        return (specTemplates + classExtras + universalUtilityTemplates)
            .distinctBy { it.label.lowercase() }
    }

    /**
     * Spec-prioritized WoW Forever spellbook: recommended Bar 1 + Bar 2 spells for [spec]
     * appear first, followed by all other spells of that class and universal consumables.
     */
    fun specSpellbook(spec: WowSpecPreset): List<SpellTemplate> {
        val recommended = (mainBarForSpec(spec) + shiftBarForSpec(spec)).map {
            SpellTemplate(it.label, it.glyph, it.school, it.cooldownSeconds)
        }
        return (recommended + fullClassSpellbook(spec.wowClass))
            .distinctBy { it.label.lowercase() }
    }
}
