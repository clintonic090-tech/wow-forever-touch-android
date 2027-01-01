package app.gamenative.ui.screen.wow.touch

import androidx.compose.ui.graphics.Color
import com.winlator.xserver.XKeycode
import kotlinx.serialization.Serializable

/**
 * Custom-drawn Azeroth-style fantasy spell icon emblems rendered via Compose Canvas.
 */
@Serializable
enum class SpellGlyph(val displayName: String) {
    // Classic / Core Emblems (preserved for saved config compatibility)
    SWORD("Sword"),
    AXE("Battle Axe"),
    SHIELD("Shield"),
    BOW("Longbow"),
    DAGGER("Dagger"),
    FIST("Strike"),
    FIREBALL("Fireball"),
    FLAME("Flame"),
    FROSTBOLT("Frostbolt"),
    ICE_BARRIER("Ice Barrier"),
    LIGHTNING("Lightning"),
    ARCANE("Arcane"),
    STAR("Starburst"),
    SHADOW_BOLT("Shadow Bolt"),
    SKULL("Skull"),
    DEMON_EYE("Curse Eye"),
    VENOM("Venom"),
    HOLY_LIGHT("Holy Light"),
    HOLY_SHIELD("Holy Shield"),
    HEAL_CROSS("Heal"),
    HEART("Vitality"),
    LEAF("Nature"),
    MOON("Lunar"),
    PAW("Feral Paw"),
    TOTEM("Totem"),
    BOOT_SPRINT("Sprint"),
    WING_BLINK("Blink"),
    STEALTH("Stealth"),
    TARGET("Target"),
    POTION("Potion"),
    MOUNT("Mount"),
    SCROLL("Utility"),
    FISH("Fishing Hook"),

    // Rogue Unique WoW Forever Icons
    SINISTER_STRIKE("Sinister Strike"),
    EVISCERATE("Eviscerate"),
    SLICE_AND_DICE("Slice & Dice"),
    MUTILATE("Mutilate"),
    DEATH_MARK("Death Mark"),
    SHANK("Shank"),
    ENVENOM("Envenom"),
    BACKSTAB("Backstab"),
    AMBUSH("Ambush"),
    HEMORRHAGE("Hemorrhage"),
    GHOSTLY_STRIKE("Ghostly Strike"),
    RUPTURE("Rupture"),
    GARROTE("Garrote"),
    GOUGE("Gouge"),
    KICK("Kick"),
    KIDNEY_SHOT("Kidney Shot"),
    CHEAP_SHOT("Cheap Shot"),
    BLADE_FLURRY("Blade Flurry"),
    ADRENALINE_RUSH("Adrenaline Rush"),
    RIPOSTE("Riposte"),
    EVASION("Evasion"),
    VANISH("Vanish"),
    BLIND("Blind"),
    PREMEDITATION("Premeditation"),
    COLD_BLOOD("Cold Blood"),
    SAP("Sap"),
    FEINT("Feint"),
    EXPOSE_ARMOR("Expose Armor"),

    // Warrior Unique WoW Forever Icons
    MORTAL_STRIKE("Mortal Strike"),
    BLOODTHIRST("Bloodthirst"),
    SHIELD_SLAM("Shield Slam"),
    VICTORY_RUSH("Victory Rush"),
    OVERPOWER("Overpower"),
    WHIRLWIND("Whirlwind"),
    EXECUTE("Execute"),
    CHARGE("Charge"),
    SWEEPING_STRIKES("Sweeping Strikes"),
    CLEAVE("Cleave"),
    REND("Rend"),
    REVENGE("Revenge"),
    SUNDER_ARMOR("Sunder Armor"),
    THUNDER_CLAP("Thunder Clap"),
    HAMSTRING("Hamstring"),
    BATTLE_SHOUT("Battle Shout"),
    TAUNT("Taunt"),
    SHIELD_WALL("Shield Wall"),
    BERSERKER_RAGE("Berserker Rage"),
    SLAM("Slam"),
    BLOODRAGE("Bloodrage"),
    DEATH_WISH("Death Wish"),
    CONCUSSION_BLOW("Concussion Blow"),

    // Mage Unique WoW Forever Icons
    ARCANE_BLAST("Arcane Blast"),
    ARCANE_WRATH("Arcane Wrath"),
    ARCANE_MISSILES("Arcane Missiles"),
    ARCANE_POWER("Arcane Power"),
    FROSTFIRE_BOLT("Frostfire Bolt"),
    ICE_LANCE("Ice Lance"),
    BLIZZARD("Blizzard"),
    CONE_OF_COLD("Cone of Cold"),
    FROST_NOVA("Frost Nova"),
    ICE_BLOCK("Ice Block"),
    PYROBLAST("Pyroblast"),
    FIRE_BLAST("Fire Blast"),
    SCORCH("Scorch"),
    COMBUSTION("Combustion"),
    BLAST_WAVE("Blast Wave"),
    COUNTERSPELL("Counterspell"),
    POLYMORPH("Polymorph"),
    EVOCATION("Evocation"),

    // Paladin Unique WoW Forever Icons
    HOLY_STRIKE("Holy Strike"),
    JUDGEMENT("Judgement"),
    UNSEALED_WRATH("Unsealed Wrath"),
    CONSECRATION("Consecration"),
    HAMMER_OF_WRATH("Hammer of Wrath"),
    HAMMER_OF_JUSTICE("Hammer of Justice"),
    HOLY_SHOCK("Holy Shock"),
    EXORCISM("Exorcism"),
    SEAL_OF_COMMAND("Seal of Command"),
    SEAL_OF_RIGHTEOUSNESS("Seal of Righteousness"),
    SEAL_OF_FURY("Seal of Fury"),
    RIGHTEOUS_FURY("Righteous Fury"),
    FLASH_OF_LIGHT("Flash of Light"),
    LIGHTS_VIGIL("Light's Vigil"),
    DIVINE_SHIELD("Divine Shield"),
    LAY_ON_HANDS("Lay on Hands"),
    BLESSING_FREEDOM("Freedom"),
    CLEANSE("Cleanse"),

    // Hunter Unique WoW Forever Icons
    SUMMON_HAWK("Summon Hawk"),
    AIMED_SHOT("Aimed Shot"),
    SNIPER_SHOT("Sniper Shot"),
    MULTI_SHOT("Multi-Shot"),
    ARCANE_SHOT("Arcane Shot"),
    SERPENT_STING("Serpent Sting"),
    WYVERN_STING("Wyvern Sting"),
    BESTIAL_WRATH("Bestial Wrath"),
    KILL_COMMAND("Kill Command"),
    INTIMIDATION("Intimidation"),
    TRUESHOT_AURA("Trueshot Aura"),
    RAPID_FIRE("Rapid Fire"),
    HUNTERS_MARK("Hunter's Mark"),
    RAPTOR_STRIKE("Raptor Strike"),
    MONGOOSE_BITE("Mongoose Bite"),
    FREEZING_TRAP("Freezing Trap"),
    EXPLOSIVE_TRAP("Explosive Trap"),
    CONCUSSIVE_SHOT("Concussive Shot"),
    FEIGN_DEATH("Feign Death"),
    MEND_PET("Mend Pet"),

    // Priest Unique WoW Forever Icons
    PENANCE("Penance"),
    PRAYER_OF_MENDING("Prayer of Mending"),
    PW_SHIELD("PW: Shield"),
    POWER_INFUSION("Power Infusion"),
    RENEW("Renew"),
    FLASH_HEAL("Flash Heal"),
    GREATER_HEAL("Greater Heal"),
    SMITE("Smite"),
    SHADOWFORM("Shadowform"),
    MIND_FLAY("Mind Flay"),
    MIND_BLAST("Mind Blast"),
    SW_PAIN("SW: Pain"),
    SW_DEATH("SW: Death"),
    VAMPIRIC_TOUCH("Vampiric Touch"),
    DEVOURING_PLAGUE("Devouring Plague"),
    VAMPIRIC_EMBRACE("Vampiric Embrace"),
    HOLY_FIRE("Holy Fire"),
    PSYCHIC_SCREAM("Psychic Scream"),
    FADE("Fade"),

    // Shaman Unique WoW Forever Icons
    CHAIN_LIGHTNING("Chain Lightning"),
    LAVA_BURST("Lava Burst"),
    EARTH_SHOCK("Earth Shock"),
    FLAME_SHOCK("Flame Shock"),
    FROST_SHOCK("Frost Shock"),
    STORMSTRIKE("Stormstrike"),
    LAVA_LASH("Lava Lash"),
    WINDFURY("Windfury"),
    CHAIN_HEAL("Chain Heal"),
    HEALING_WAVE("Healing Wave"),
    RIPTIDE("Riptide"),
    TOTEM_FIRE("Fire Totem"),
    TOTEM_AIR("Air Totem"),
    TOTEM_WATER("Water Totem"),
    TOTEM_EARTH("Earth Totem"),
    GHOST_WOLF("Ghost Wolf"),
    LIGHTNING_SHIELD("Lightning Shield"),
    RAGE_OF_FARSEER("Rage of the Farseer"),
    WATER_SHIELD("Water Shield"),
    CALL_OF_ELEMENTS("Call of the Elements"),
    FIRE_NOVA("Fire Nova"),
    ELEMENTAL_MASTERY("Elemental Mastery"),

    // Warlock Unique WoW Forever Icons
    WRACK("Wrack"),
    CORRUPTION("Corruption"),
    BANE_OF_AGONY("Bane of Agony"),
    SIPHON_LIFE("Siphon Life"),
    IMMOLATE("Immolate"),
    INCINERATE("Incinerate"),
    CONFLAGRATE("Conflagrate"),
    SHADOWBURN("Shadowburn"),
    CHAOS_BOLT("Chaos Bolt"),
    DRAIN_LIFE("Drain Life"),
    DRAIN_SOUL("Drain Soul"),
    LIFE_TAP("Life Tap"),
    FEAR("Fear"),
    DEATH_COIL("Death Coil"),
    DEMONIC_SACRIFICE("Demonic Sacrifice"),
    SOUL_LINK("Soul Link"),
    HELLFIRE("Hellfire"),
    SOUL_FIRE("Soul Fire"),
    RAIN_OF_FIRE("Rain of Fire"),
    BANE_OF_HAVOC("Bane of Havoc"),

    // Druid Unique WoW Forever Icons
    WRATH("Wrath"),
    STARFIRE("Starfire"),
    MOONFIRE("Moonfire"),
    INSECT_SWARM("Insect Swarm"),
    MOONKIN_FORM("Moonkin Form"),
    SHRED("Shred"),
    RIP("Rip"),
    PRIMAL_BITE("Primal Bite"),
    PROWL("Prowl"),
    LACERATE("Lacerate"),
    MAUL("Maul"),
    BARKSKIN("Barkskin"),
    BLOOM("Bloom"),
    WILD_GROWTH("Wild Growth"),
    SWIFTMEND("Swiftmend"),
    REJUVENATION("Rejuvenation"),
    REGROWTH("Regrowth"),
    HEALING_TOUCH("Healing Touch"),
    INNERVATE("Innervate"),
    ENTANGLING_ROOTS("Entangling Roots"),
    CAT_FORM("Cat Form"),
    BEAR_FORM("Bear Form"),
    RAKE("Rake"),
    FEROCIOUS_BITE("Ferocious Bite"),
    SHIFTING_POWER("Shifting Power"),
    SWIPE("Swipe"),
    FAERIE_FIRE("Faerie Fire"),
    TRANQUILITY("Tranquility"),
}

@Serializable
enum class SpellSchoolColor(
    val displayName: String,
    val topColorArgb: Long,
    val bottomColorArgb: Long,
    val accentArgb: Long,
) {
    FIRE("Fire", 0xFF7C1F0A, 0xFF2E0B05, 0xFFFF8A2B),
    FROST("Frost", 0xFF0E4A73, 0xFF071F33, 0xFF5CE1FF),
    ARCANE("Arcane", 0xFF4A1D7A, 0xFF1D0B38, 0xFFD08CFF),
    HOLY("Holy", 0xFF735714, 0xFF2B1F06, 0xFFFFE27A),
    SHADOW("Shadow", 0xFF3A1254, 0xFF170724, 0xFFB86BFF),
    NATURE("Nature", 0xFF14592B, 0xFF072613, 0xFF5CE68A),
    PHYSICAL("Steel", 0xFF454E5C, 0xFF1A1E26, 0xFFD4DCE8),
    BLOOD("Crimson", 0xFF6E111D, 0xFF29060B, 0xFFFF5C73),
    FEL("Fel", 0xFF1E5C10, 0xFF0B2606, 0xFF8CFF4D),
    UTILITY("Bronze", 0xFF4D3B24, 0xFF1C150C, 0xFFC79C6E),
    ;

    val topColor: Color get() = Color(topColorArgb)
    val bottomColor: Color get() = Color(bottomColorArgb)
    val accentColor: Color get() = Color(accentArgb)
}

@Serializable
enum class SpellModifier(val badge: String, val xKeycode: XKeycode?) {
    NONE("", null),
    SHIFT("S-", XKeycode.KEY_SHIFT_L),
    CTRL("C-", XKeycode.KEY_CTRL_L),
    ALT("A-", XKeycode.KEY_ALT_L),
}

@Serializable
enum class SpellKey(val badge: String, val xKeycode: XKeycode?) {
    KEY_1("1", XKeycode.KEY_1),
    KEY_2("2", XKeycode.KEY_2),
    KEY_3("3", XKeycode.KEY_3),
    KEY_4("4", XKeycode.KEY_4),
    KEY_5("5", XKeycode.KEY_5),
    KEY_6("6", XKeycode.KEY_6),
    KEY_7("7", XKeycode.KEY_7),
    KEY_8("8", XKeycode.KEY_8),
    KEY_9("9", XKeycode.KEY_9),
    KEY_0("0", XKeycode.KEY_0),
    KEY_MINUS("-", XKeycode.KEY_MINUS),
    KEY_EQUAL("=", XKeycode.KEY_EQUAL),
    KEY_Q("Q", XKeycode.KEY_Q),
    KEY_E("E", XKeycode.KEY_E),
    KEY_R("R", XKeycode.KEY_R),
    KEY_T("T", XKeycode.KEY_T),
    KEY_F("F", XKeycode.KEY_F),
    KEY_G("G", XKeycode.KEY_G),
    KEY_Z("Z", XKeycode.KEY_Z),
    KEY_X("X", XKeycode.KEY_X),
    KEY_C("C", XKeycode.KEY_C),
    KEY_V("V", XKeycode.KEY_V),
    KEY_B("B", XKeycode.KEY_B),
    KEY_N("N", XKeycode.KEY_N),
    KEY_M("M", XKeycode.KEY_M),
    KEY_P("P", XKeycode.KEY_P),
    KEY_L("L", XKeycode.KEY_L),
    KEY_O("O", XKeycode.KEY_O),
    KEY_K("K", XKeycode.KEY_K),
    KEY_U("U", XKeycode.KEY_U),
    KEY_F1("F1", XKeycode.KEY_F1),
    KEY_F2("F2", XKeycode.KEY_F2),
    KEY_F3("F3", XKeycode.KEY_F3),
    KEY_F4("F4", XKeycode.KEY_F4),
    KEY_F5("F5", XKeycode.KEY_F5),
    KEY_F6("F6", XKeycode.KEY_F6),
    KEY_F7("F7", XKeycode.KEY_F7),
    KEY_F8("F8", XKeycode.KEY_F8),
    KEY_F9("F9", XKeycode.KEY_F9),
    KEY_F10("F10", XKeycode.KEY_F10),
    KEY_F11("F11", XKeycode.KEY_F11),
    KEY_F12("F12", XKeycode.KEY_F12),
    KEY_SPACE("SPC", XKeycode.KEY_SPACE),
    KEY_TAB("TAB", XKeycode.KEY_TAB),
    KEY_ESC("ESC", XKeycode.KEY_ESC),
    KEY_ENTER("ENT", XKeycode.KEY_ENTER),
    KEY_NUM_LOCK("NUM", XKeycode.KEY_NUM_LOCK),
    KEY_GRAVE("`", XKeycode.KEY_GRAVE),
    MOUSE_LEFT("LMB", null),
    MOUSE_RIGHT("RMB", null),
}

@Serializable
data class SpellSlot(
    val id: String,
    val label: String,
    val key: SpellKey,
    val modifier: SpellModifier = SpellModifier.NONE,
    val glyph: SpellGlyph,
    val school: SpellSchoolColor,
    val cooldownSeconds: Float = 1.5f,
) {
    val keybindBadge: String
        get() = "${modifier.badge}${key.badge}"
}

@Serializable
enum class WowClassPreset(
    val displayName: String,
    val classColorArgb: Long,
    val emblem: SpellGlyph,
) {
    ACTION_BAR("Bar 1-=", 0xFFE2C08D, SpellGlyph.STAR),
    WARRIOR("Warrior", 0xFFC79C6E, SpellGlyph.SWORD),
    MAGE("Mage", 0xFF69CCF0, SpellGlyph.FIREBALL),
    PALADIN("Paladin", 0xFFF58CBA, SpellGlyph.HOLY_SHIELD),
    HUNTER("Hunter", 0xFFABD473, SpellGlyph.BOW),
    ROGUE("Rogue", 0xFFFFF569, SpellGlyph.DAGGER),
    PRIEST("Priest", 0xFFFFFFFF, SpellGlyph.HOLY_LIGHT),
    SHAMAN("Shaman", 0xFF0070DE, SpellGlyph.LIGHTNING),
    WARLOCK("Warlock", 0xFF9482C9, SpellGlyph.SHADOW_BOLT),
    DRUID("Druid", 0xFFFF7D0A, SpellGlyph.PAW),
    ;

    val classColor: Color get() = Color(classColorArgb)

    val defaultSpec: WowSpecPreset
        get() = WowSpecPreset.forClass(this).first()
}

@Serializable
enum class WowSpecPreset(
    val wowClass: WowClassPreset,
    val specName: String,
    val roleTag: String,
    val emblem: SpellGlyph,
    val rotationSummary: String,
) {
    GENERIC_BAR(WowClassPreset.ACTION_BAR, "Bar 1-=", "ALL", SpellGlyph.STAR, "Generic 1-= action bar matching any class"),

    // Rogue (WoW Forever: Combat, Assassination, Subtlety)
    ROGUE_COMBAT(WowClassPreset.ROGUE, "Combat", "DPS", SpellGlyph.SINISTER_STRIKE, "Sinister Strike -> Slice & Dice -> Shank -> Eviscerate, Blade Flurry + Adrenaline"),
    ROGUE_ASSASSINATION(WowClassPreset.ROGUE, "Assassination", "DPS", SpellGlyph.MUTILATE, "Mutilate -> Slice & Dice -> Shank (Venom) -> Eviscerate / Rupture + Cold Blood"),
    ROGUE_SUBTLETY(WowClassPreset.ROGUE, "Subtlety", "DPS", SpellGlyph.DEATH_MARK, "Ambush -> Hemorrhage -> Death Mark -> Rupture -> Slice & Dice + Shank"),

    // Warrior (WoW Forever: Arms, Fury, Protection)
    WARRIOR_ARMS(WowClassPreset.WARRIOR, "Arms", "DPS", SpellGlyph.MORTAL_STRIKE, "Mortal Strike -> Overpower -> Slam -> Victory Rush -> Sweeping + Execute"),
    WARRIOR_FURY(WowClassPreset.WARRIOR, "Fury", "DPS", SpellGlyph.BLOODTHIRST, "Bloodthirst -> Whirlwind -> Death Wish -> Heroic Strike dump + Execute"),
    WARRIOR_PROTECTION(WowClassPreset.WARRIOR, "Protection", "TANK", SpellGlyph.SHIELD_SLAM, "Shield Slam -> Revenge -> Shield Block -> Sunder Armor -> Concussion Blow"),

    // Mage (WoW Forever: Frost, Fire, Arcane)
    MAGE_FROST(WowClassPreset.MAGE, "Frost", "DPS", SpellGlyph.FROSTBOLT, "Frostbolt -> Shatter Ice Lance / Frostfire Bolt -> Cone of Cold & Blizzard"),
    MAGE_FIRE(WowClassPreset.MAGE, "Fire", "DPS", SpellGlyph.FIREBALL, "Fireball -> Fire Blast -> Scorch -> Frostfire Bolt -> Pyroblast + Combustion"),
    MAGE_ARCANE(WowClassPreset.MAGE, "Arcane", "DPS", SpellGlyph.ARCANE_BLAST, "Arcane Blast stacks -> Arcane Wrath -> Clearcast Missiles + Arcane Power"),

    // Paladin (WoW Forever: Retribution, Protection, Holy)
    PALADIN_RETRIBUTION(WowClassPreset.PALADIN, "Retribution", "DPS", SpellGlyph.HOLY_STRIKE, "Holy Strike -> Judgement -> Seal of Command / Righteousness (Unsealed Wrath)"),
    PALADIN_PROTECTION(WowClassPreset.PALADIN, "Protection", "TANK", SpellGlyph.SEAL_OF_FURY, "Righteous Fury -> Consecration -> Holy Strike -> Seal of Fury Judge + Holy Shield"),
    PALADIN_HOLY(WowClassPreset.PALADIN, "Holy", "HEAL", SpellGlyph.HOLY_SHOCK, "Flash of Light -> Holy Light -> Light's Vigil -> Holy Shock + Cleanse"),

    // Hunter (WoW Forever: Beast Mastery, Marksmanship, Survival)
    HUNTER_BEAST_MASTERY(WowClassPreset.HUNTER, "Beast Mastery", "DPS", SpellGlyph.SUMMON_HAWK, "Bestial Wrath -> Summon Hawk -> Aimed Shot -> Multi-Shot + Intimidation"),
    HUNTER_MARKSMANSHIP(WowClassPreset.HUNTER, "Marksmanship", "DPS", SpellGlyph.SNIPER_SHOT, "Sniper Shot opener -> Aimed Shot -> Multi-Shot -> Serpent Sting + Rapid Fire"),
    HUNTER_SURVIVAL(WowClassPreset.HUNTER, "Survival", "DPS", SpellGlyph.RAPTOR_STRIKE, "Raptor Strike -> Mongoose Bite -> Counterattack -> Immolation Trap + Wyvern"),

    // Priest (WoW Forever: Shadow, Holy, Discipline)
    PRIEST_SHADOW(WowClassPreset.PRIEST, "Shadow", "DPS", SpellGlyph.MIND_FLAY, "SW: Pain -> Devouring Plague -> Mind Blast -> SW: Death -> Mind Flay + Shadowform"),
    PRIEST_HOLY(WowClassPreset.PRIEST, "Holy", "HEAL", SpellGlyph.PRAYER_OF_MENDING, "Prayer of Mending -> Renew -> Flash Heal (Holy Binding) -> Greater Heal"),
    PRIEST_DISCIPLINE(WowClassPreset.PRIEST, "Discipline", "HEAL", SpellGlyph.PENANCE, "PW: Shield -> Penance -> Flash Heal -> Power Infusion + Holy Fire"),

    // Shaman (WoW Forever: Enhancement, Elemental, Restoration)
    SHAMAN_ENHANCEMENT(WowClassPreset.SHAMAN, "Enhancement", "DPS", SpellGlyph.STORMSTRIKE, "Stormstrike -> Flame/Earth Shock -> 5x Maelstrom Lightning + Rage of Farseer"),
    SHAMAN_ELEMENTAL(WowClassPreset.SHAMAN, "Elemental", "DPS", SpellGlyph.CHAIN_LIGHTNING, "Lightning Bolt -> Chain Lightning -> Elemental Mastery -> Flame/Earth Shock"),
    SHAMAN_RESTORATION(WowClassPreset.SHAMAN, "Restoration", "HEAL", SpellGlyph.CHAIN_HEAL, "Call of Elements -> Water Shield -> Riptide -> Chain Heal + Nature's Swift"),

    // Warlock (WoW Forever: Affliction, Destruction, Demonology)
    WARLOCK_AFFLICTION(WowClassPreset.WARLOCK, "Affliction", "DPS", SpellGlyph.WRACK, "Corruption -> Bane of Agony -> Siphon Life -> Wrack channel + Nightfall Bolt"),
    WARLOCK_DESTRUCTION(WowClassPreset.WARLOCK, "Destruction", "DPS", SpellGlyph.INCINERATE, "Immolate -> Conflagrate -> Incinerate -> Shadowburn / Soul Fire + Rain of Fire"),
    WARLOCK_DEMONOLOGY(WowClassPreset.WARLOCK, "Demonology", "DPS", SpellGlyph.SOUL_LINK, "Soul Link -> Corruption -> Immolate -> Shadow Bolt + Pet Control & Fel Dom"),

    // Druid (WoW Forever: Feral Cat, Feral Bear, Balance, Restoration)
    DRUID_FERAL_CAT(WowClassPreset.DRUID, "Feral Cat", "DPS", SpellGlyph.SHRED, "Rake -> Shred -> 5CP Rip -> Ferocious Bite + Shifting Power energy refill"),
    DRUID_FERAL_BEAR(WowClassPreset.DRUID, "Feral Bear", "TANK", SpellGlyph.PRIMAL_BITE, "Primal Bite -> 5x Lacerate -> Maul -> Swipe / Demo Roar + Barkskin"),
    DRUID_BALANCE(WowClassPreset.DRUID, "Balance", "DPS", SpellGlyph.STARFIRE, "Moonfire -> Insect Swarm -> Eclipse Wrath / Starfire in Moonkin Form"),
    DRUID_RESTORATION(WowClassPreset.DRUID, "Restoration", "HEAL", SpellGlyph.WILD_GROWTH, "Rejuvenation -> Wild Growth -> Swiftmend -> Regrowth + Nature's Swift / Tranq"),
    ;

    val fullTitle: String
        get() = if (wowClass == WowClassPreset.ACTION_BAR) specName else "${wowClass.displayName} • $specName"

    val shortSpecTag: String
        get() = when (this) {
            GENERIC_BAR -> "BAR"
            ROGUE_COMBAT -> "COMBAT"
            ROGUE_ASSASSINATION -> "ASSASSIN"
            ROGUE_SUBTLETY -> "SUB"
            WARRIOR_ARMS -> "ARMS"
            WARRIOR_FURY -> "FURY"
            WARRIOR_PROTECTION -> "PROT"
            MAGE_FROST -> "FROST"
            MAGE_FIRE -> "FIRE"
            MAGE_ARCANE -> "ARCANE"
            PALADIN_RETRIBUTION -> "RET"
            PALADIN_PROTECTION -> "PROT"
            PALADIN_HOLY -> "HOLY"
            HUNTER_BEAST_MASTERY -> "BM"
            HUNTER_MARKSMANSHIP -> "MM"
            HUNTER_SURVIVAL -> "SURV"
            PRIEST_SHADOW -> "SHADOW"
            PRIEST_HOLY -> "HOLY"
            PRIEST_DISCIPLINE -> "DISC"
            SHAMAN_ENHANCEMENT -> "ENH"
            SHAMAN_ELEMENTAL -> "ELE"
            SHAMAN_RESTORATION -> "RESTO"
            WARLOCK_AFFLICTION -> "AFFL"
            WARLOCK_DESTRUCTION -> "DESTRO"
            WARLOCK_DEMONOLOGY -> "DEMO"
            DRUID_FERAL_CAT -> "CAT"
            DRUID_FERAL_BEAR -> "BEAR"
            DRUID_BALANCE -> "BAL"
            DRUID_RESTORATION -> "RESTO"
        }

    companion object {
        fun forClass(wowClass: WowClassPreset): List<WowSpecPreset> = entries.filter { it.wowClass == wowClass }
    }
}

data class SpellTemplate(
    val label: String,
    val glyph: SpellGlyph,
    val school: SpellSchoolColor,
    val cooldownSeconds: Float = 1.5f,
)

@Serializable
enum class InputPlayStyle(
    val label: String,
    val shortLabel: String,
    val description: String,
    val supportsTouchDeck: Boolean,
) {
    TOUCH_DECK(
        label = "Touchscreen (Spell Deck)",
        shortLabel = "Touch",
        description = "PC mode with on-screen movement, camera pad, and custom spell icons.",
        supportsTouchDeck = true,
    ),
    CONTROLLER(
        label = "Controller (Gamepad)",
        shortLabel = "Controller",
        description = "Fullscreen WoW gamepad UI for Backbone, GameSir, Kishi, Xbox, and PlayStation controllers.",
        supportsTouchDeck = false,
    ),
    KEYBOARD_MOUSE(
        label = "Keyboard & Mouse",
        shortLabel = "KB & Mouse",
        description = "Clean fullscreen PC mode with external USB/Bluetooth keyboard & mouse pointer capture.",
        supportsTouchDeck = false,
    ),
    HYBRID_CONTROLLER_TOUCH(
        label = "Controller + Touch Helper",
        shortLabel = "Hybrid",
        description = "Gamepad enabled in WoW plus on-screen spell deck for extra hotkeys, chat, and bags.",
        supportsTouchDeck = true,
    ),
}

@Serializable
enum class OverlayCombatStyle(
    val label: String,
    val shortLabel: String,
    val description: String,
) {
    MOBILE_ARC(
        label = "Mobile Arc (Slabphone)",
        shortLabel = "ARC",
        description = "Open MOBA/ARPG thumb-arc with giant primary attack medallion and floating joystick.",
    ),
    CLASSIC_GRID(
        label = "Classic 4x3 Grid",
        shortLabel = "GRID",
        description = "Traditional 4x3 WoW action bar grid with boxed movement cluster.",
    ),
}

@Serializable
enum class OverlayLayoutPreset(
    val label: String,
    val spellScale: Float,
    val moveScale: Float,
    val camScale: Float,
    val topBarScale: Float,
    val fishingScale: Float,
    val spellOffsetX: Float,
    val spellOffsetY: Float,
    val moveOffsetX: Float,
    val moveOffsetY: Float,
    val camOffsetX: Float,
    val camOffsetY: Float,
    val opacity: Float,
) {
    BAG_CLEAR(
        label = "Bag Clear",
        spellScale = 0.86f,
        moveScale = 0.86f,
        camScale = 0.86f,
        topBarScale = 0.92f,
        fishingScale = 0.90f,
        spellOffsetX = 0f,
        spellOffsetY = -38f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        camOffsetX = 0f,
        camOffsetY = -38f,
        opacity = 0.82f,
    ),
    COMPACT(
        label = "Compact",
        spellScale = 0.74f,
        moveScale = 0.76f,
        camScale = 0.72f,
        topBarScale = 0.84f,
        fishingScale = 0.78f,
        spellOffsetX = 0f,
        spellOffsetY = -42f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        camOffsetX = 0f,
        camOffsetY = -42f,
        opacity = 0.74f,
    ),
    CLASSIC(
        label = "Classic",
        spellScale = 0.92f,
        moveScale = 0.92f,
        camScale = 0.90f,
        topBarScale = 0.95f,
        fishingScale = 0.94f,
        spellOffsetX = 0f,
        spellOffsetY = 0f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        camOffsetX = 0f,
        camOffsetY = 0f,
        opacity = 0.84f,
    ),
    LARGE(
        label = "Large",
        spellScale = 1.06f,
        moveScale = 1.04f,
        camScale = 1.02f,
        topBarScale = 1.02f,
        fishingScale = 1.06f,
        spellOffsetX = 0f,
        spellOffsetY = -32f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        camOffsetX = 0f,
        camOffsetY = -32f,
        opacity = 0.86f,
    ),
}

@Serializable
data class TouchDeckConfig(
    val inputStyle: InputPlayStyle = InputPlayStyle.TOUCH_DECK,
    val layoutMode: TouchLayoutMode = TouchLayoutMode.AUTO,
    val selectedClass: WowClassPreset = WowClassPreset.ACTION_BAR,
    val selectedSpec: WowSpecPreset? = null,
    val fishingModeActive: Boolean = false,
    val verticalFishingMode: Boolean = false,
    val installFishingAddon: Boolean = true,
    val activeBarPage: Int = 0,
    val splitRatio: Float = 0.50f,
    val fitPortraitTo16By9: Boolean = true,
    val preferFlexWideAspect: Boolean = false,
    val overlayOpacity: Float = 0.82f,
    val overlaySpellScale: Float = 0.86f,
    val overlayMoveScale: Float = 0.86f,
    val overlayCamScale: Float = 0.86f,
    val overlayTopBarScale: Float = 0.92f,
    val overlayFishingScale: Float = 0.90f,
    val overlaySpellOffsetX: Float = 0f,
    val overlaySpellOffsetY: Float = -38f,
    val overlayMoveOffsetX: Float = 0f,
    val overlayMoveOffsetY: Float = 0f,
    val overlayCamOffsetX: Float = 0f,
    val overlayCamOffsetY: Float = -38f,
    val overlayTopBarOffsetX: Float = 0f,
    val overlayTopBarOffsetY: Float = 0f,
    val showOverlayCameraPad: Boolean = true,
    val hideGameActionBars: Boolean = false,
    val combatStyle: OverlayCombatStyle = OverlayCombatStyle.MOBILE_ARC,
    val topBarCollapsed: Boolean = false,
    val swapHands: Boolean = false,
    val strafeMode: Boolean = true,
    val hapticFeedback: Boolean = true,
    val showKeybindBadges: Boolean = true,
    val showSpellNames: Boolean = true,
    val cameraSensitivity: Float = 1.6f,
    val customOverrides: Map<String, Map<String, SpellSlot>> = emptyMap(),
) {
    val resolvedSpec: WowSpecPreset
        get() = selectedSpec?.takeIf { it.wowClass == selectedClass } ?: selectedClass.defaultSpec

    val effectiveLayoutMode: TouchLayoutMode
        get() = if (inputStyle.supportsTouchDeck) layoutMode else TouchLayoutMode.FULLSCREEN_CLEAN

    val usesTouchControls: Boolean
        get() = effectiveLayoutMode != TouchLayoutMode.FULLSCREEN_CLEAN

    val forcesPortraitForFishing: Boolean
        get() = usesTouchControls && fishingModeActive && verticalFishingMode

    val usesDirectTouchMode: Boolean
        get() = usesTouchControls

    val enablesGamePad: Boolean
        get() = inputStyle == InputPlayStyle.CONTROLLER ||
            inputStyle == InputPlayStyle.HYBRID_CONTROLLER_TOUCH

    val suppressesVirtualGamepadOverlay: Boolean
        get() = usesTouchControls || inputStyle == InputPlayStyle.KEYBOARD_MOUSE

    fun resolvedSpellsForPage(pageIndex: Int): List<SpellSlot> {
        val spec = resolvedSpec
        val defaults = TouchSpellPresets.pageSpells(spec, pageIndex)
        val overrides = customOverrides[spec.name].orEmpty()
        return defaults.map { slot -> overrides[slot.id] ?: slot }
    }

    fun withEditedSlot(slot: SpellSlot): TouchDeckConfig {
        val key = resolvedSpec.name
        val classMap = customOverrides[key].orEmpty().toMutableMap()
        classMap[slot.id] = slot
        val nextOverrides = customOverrides.toMutableMap()
        nextOverrides[key] = classMap
        return copy(customOverrides = nextOverrides)
    }

    fun resetCurrentClass(): TouchDeckConfig {
        val nextOverrides = customOverrides.toMutableMap()
        nextOverrides.remove(resolvedSpec.name)
        nextOverrides.remove(selectedClass.name)
        return copy(customOverrides = nextOverrides)
    }

    fun withClassAndSpec(wowClass: WowClassPreset, spec: WowSpecPreset = wowClass.defaultSpec): TouchDeckConfig =
        copy(selectedClass = wowClass, selectedSpec = spec)

    fun applyOverlayPreset(preset: OverlayLayoutPreset): TouchDeckConfig = copy(
        overlaySpellScale = preset.spellScale,
        overlayMoveScale = preset.moveScale,
        overlayCamScale = preset.camScale,
        overlayTopBarScale = preset.topBarScale,
        overlayFishingScale = preset.fishingScale,
        overlaySpellOffsetX = preset.spellOffsetX,
        overlaySpellOffsetY = preset.spellOffsetY,
        overlayMoveOffsetX = preset.moveOffsetX,
        overlayMoveOffsetY = preset.moveOffsetY,
        overlayCamOffsetX = preset.camOffsetX,
        overlayCamOffsetY = preset.camOffsetY,
        overlayTopBarOffsetX = 0f,
        overlayTopBarOffsetY = 0f,
        overlayOpacity = preset.opacity,
    )

    fun resetOverlayLayout(): TouchDeckConfig = applyOverlayPreset(OverlayLayoutPreset.BAG_CLEAR)
}

/**
 * Canonical hotkey bindings shared between the Android Fishing Touch Deck and the bundled
 * `WoWForeverFishing` Lua add-on.
 */
object FishingDeckActions {
    val CAST_OR_REEL = SpellSlot(
        id = "fish_cast_reel",
        label = "Cast / Reel",
        key = SpellKey.KEY_F9,
        glyph = SpellGlyph.FISH,
        school = SpellSchoolColor.FROST,
        cooldownSeconds = 0.5f,
    )
    val CAST_ONLY = SpellSlot(
        id = "fish_cast_only",
        label = "Recast",
        key = SpellKey.KEY_F10,
        glyph = SpellGlyph.FISH,
        school = SpellSchoolColor.FROST,
        cooldownSeconds = 0.5f,
    )
    val REEL_ONLY = SpellSlot(
        id = "fish_reel_only",
        label = "Reel In",
        key = SpellKey.KEY_F11,
        glyph = SpellGlyph.TARGET,
        school = SpellSchoolColor.NATURE,
        cooldownSeconds = 0.3f,
    )
    val SPLASH_AUDIO = SpellSlot(
        id = "fish_splash_sfx",
        label = "Splash SFX",
        key = SpellKey.KEY_F12,
        glyph = SpellGlyph.STAR,
        school = SpellSchoolColor.HOLY,
        cooldownSeconds = 0.3f,
    )
    val APPLY_LURE = SpellSlot(
        id = "fish_apply_lure",
        label = "Apply Lure",
        key = SpellKey.KEY_F9,
        modifier = SpellModifier.SHIFT,
        glyph = SpellGlyph.POTION,
        school = SpellSchoolColor.NATURE,
        cooldownSeconds = 1.5f,
    )
    val SWAP_POLE = SpellSlot(
        id = "fish_swap_pole",
        label = "Pole / Wpn",
        key = SpellKey.KEY_F10,
        modifier = SpellModifier.SHIFT,
        glyph = SpellGlyph.SWORD,
        school = SpellSchoolColor.UTILITY,
        cooldownSeconds = 0.5f,
    )
    val TOGGLE_AUTOLOOT = SpellSlot(
        id = "fish_autoloot",
        label = "Auto-Loot",
        key = SpellKey.KEY_F11,
        modifier = SpellModifier.SHIFT,
        glyph = SpellGlyph.SCROLL,
        school = SpellSchoolColor.ARCANE,
        cooldownSeconds = 0.3f,
    )
    val OPEN_BAGS = SpellSlot(
        id = "fish_bags",
        label = "All Bags",
        key = SpellKey.KEY_B,
        modifier = SpellModifier.SHIFT,
        glyph = SpellGlyph.SCROLL,
        school = SpellSchoolColor.UTILITY,
        cooldownSeconds = 0.3f,
    )
    val TOGGLE_WOW_ACTION_BARS = SpellSlot(
        id = "wow_toggle_bars",
        label = "WoW Bars",
        key = SpellKey.KEY_F12,
        modifier = SpellModifier.SHIFT,
        glyph = SpellGlyph.SCROLL,
        school = SpellSchoolColor.ARCANE,
        cooldownSeconds = 0.3f,
    )
}

object TouchSpellPresets {
    const val PAGE_MAIN = 0
    const val PAGE_SHIFT = 1
    const val PAGE_UTILITY = 2

    val pageLabels = listOf("BAR 1", "BAR 2", "UTILITY")

    private val bar1Keys = listOf(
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
        modifier: SpellModifier = if (page == PAGE_SHIFT) SpellModifier.SHIFT else SpellModifier.NONE,
        key: SpellKey = bar1Keys[index],
        cd: Float = 1.5f,
    ): SpellSlot = SpellSlot(
        id = "p${page}_s$index",
        label = label,
        key = key,
        modifier = modifier,
        glyph = glyph,
        school = school,
        cooldownSeconds = cd,
    )

    fun pageSpells(spec: WowSpecPreset, page: Int): List<SpellSlot> = when (page) {
        PAGE_MAIN -> WowForeverSpellCatalog.mainBarForSpec(spec)
        PAGE_SHIFT -> WowForeverSpellCatalog.shiftBarForSpec(spec)
        else -> utilityBar()
    }

    fun pageSpells(wowClass: WowClassPreset, page: Int): List<SpellSlot> =
        pageSpells(wowClass.defaultSpec, page)

    private fun utilityBar(): List<SpellSlot> = listOf(
        slot(2, 0, "All Bags", SpellGlyph.SCROLL, SpellSchoolColor.UTILITY, SpellModifier.SHIFT, SpellKey.KEY_B, cd = 0f),
        slot(2, 1, "World Map", SpellGlyph.TARGET, SpellSchoolColor.UTILITY, SpellModifier.NONE, SpellKey.KEY_M, cd = 0f),
        slot(2, 2, "Character", SpellGlyph.SHIELD, SpellSchoolColor.UTILITY, SpellModifier.NONE, SpellKey.KEY_C, cd = 0f),
        slot(2, 3, "Spellbook", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, SpellModifier.NONE, SpellKey.KEY_P, cd = 0f),
        slot(2, 4, "Talents", SpellGlyph.STAR, SpellSchoolColor.HOLY, SpellModifier.NONE, SpellKey.KEY_N, cd = 0f),
        slot(2, 5, "Quests", SpellGlyph.SCROLL, SpellSchoolColor.UTILITY, SpellModifier.NONE, SpellKey.KEY_L, cd = 0f),
        slot(2, 6, "Social", SpellGlyph.HEART, SpellSchoolColor.NATURE, SpellModifier.NONE, SpellKey.KEY_O, cd = 0f),
        slot(2, 7, "Skills", SpellGlyph.AXE, SpellSchoolColor.PHYSICAL, SpellModifier.NONE, SpellKey.KEY_K, cd = 0f),
        slot(2, 8, "Sit / Eat", SpellGlyph.POTION, SpellSchoolColor.NATURE, SpellModifier.NONE, SpellKey.KEY_X, cd = 0f),
        slot(2, 9, "Reply", SpellGlyph.SCROLL, SpellSchoolColor.ARCANE, SpellModifier.NONE, SpellKey.KEY_R, cd = 0f),
        slot(2, 10, "Chat", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, SpellModifier.NONE, SpellKey.KEY_ENTER, cd = 0f),
        slot(2, 11, "Game Menu", SpellGlyph.SHIELD, SpellSchoolColor.BLOOD, SpellModifier.NONE, SpellKey.KEY_ESC, cd = 0f),
    )

    fun classAbilityCatalog(wowClass: WowClassPreset): List<SpellTemplate> =
        WowForeverSpellCatalog.fullClassSpellbook(wowClass)

    fun specAbilityCatalog(spec: WowSpecPreset): List<SpellTemplate> =
        WowForeverSpellCatalog.specSpellbook(spec)
}
