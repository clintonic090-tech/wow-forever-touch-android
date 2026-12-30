package app.gamenative.ui.screen.wow.touch

import androidx.compose.ui.graphics.Color
import com.winlator.xserver.XKeycode
import kotlinx.serialization.Serializable

/**
 * Custom-drawn Azeroth-style fantasy spell icon emblems rendered via Compose Canvas.
 */
@Serializable
enum class SpellGlyph(val displayName: String) {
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
    SHADOW_BOLT("Shadow"),
    SKULL("Skull"),
    DEMON_EYE("Curse Eye"),
    VENOM("Poison"),
    HOLY_LIGHT("Holy Light"),
    HOLY_SHIELD("Divine Aegis"),
    HEAL_CROSS("Heal"),
    HEART("Vitality"),
    LEAF("Nature"),
    MOON("Lunar"),
    PAW("Feral"),
    TOTEM("Totem"),
    BOOT_SPRINT("Sprint"),
    WING_BLINK("Blink"),
    STEALTH("Stealth"),
    TARGET("Target"),
    POTION("Potion"),
    MOUNT("Mount"),
    SCROLL("Utility"),
    FISH("Fishing Hook"),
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
    val topBarScale: Float,
    val fishingScale: Float,
    val spellOffsetX: Float,
    val spellOffsetY: Float,
    val moveOffsetX: Float,
    val moveOffsetY: Float,
    val opacity: Float,
) {
    BAG_CLEAR(
        label = "Bag Clear",
        spellScale = 0.84f,
        moveScale = 0.86f,
        topBarScale = 0.92f,
        fishingScale = 0.90f,
        spellOffsetX = 0f,
        spellOffsetY = -38f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        opacity = 0.80f,
    ),
    COMPACT(
        label = "Compact",
        spellScale = 0.72f,
        moveScale = 0.76f,
        topBarScale = 0.84f,
        fishingScale = 0.78f,
        spellOffsetX = 0f,
        spellOffsetY = -42f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        opacity = 0.72f,
    ),
    CLASSIC(
        label = "Classic",
        spellScale = 0.92f,
        moveScale = 0.92f,
        topBarScale = 0.95f,
        fishingScale = 0.94f,
        spellOffsetX = 0f,
        spellOffsetY = 0f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        opacity = 0.82f,
    ),
    LARGE(
        label = "Large",
        spellScale = 1.08f,
        moveScale = 1.06f,
        topBarScale = 1.02f,
        fishingScale = 1.06f,
        spellOffsetX = 0f,
        spellOffsetY = -32f,
        moveOffsetX = 0f,
        moveOffsetY = 0f,
        opacity = 0.86f,
    ),
}

@Serializable
data class TouchDeckConfig(
    val inputStyle: InputPlayStyle = InputPlayStyle.TOUCH_DECK,
    val layoutMode: TouchLayoutMode = TouchLayoutMode.AUTO,
    val selectedClass: WowClassPreset = WowClassPreset.ACTION_BAR,
    val fishingModeActive: Boolean = false,
    val verticalFishingMode: Boolean = false,
    val installFishingAddon: Boolean = true,
    val activeBarPage: Int = 0,
    val splitRatio: Float = 0.50f,
    val fitPortraitTo16By9: Boolean = true,
    val preferFlexWideAspect: Boolean = false,
    val overlayOpacity: Float = 0.80f,
    val overlaySpellScale: Float = 0.84f,
    val overlayMoveScale: Float = 0.86f,
    val overlayTopBarScale: Float = 0.92f,
    val overlayFishingScale: Float = 0.90f,
    val overlaySpellOffsetX: Float = 0f,
    val overlaySpellOffsetY: Float = -38f,
    val overlayMoveOffsetX: Float = 0f,
    val overlayMoveOffsetY: Float = 0f,
    val overlayTopBarOffsetX: Float = 0f,
    val overlayTopBarOffsetY: Float = 0f,
    val showOverlayCameraPad: Boolean = true,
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
        val defaults = TouchSpellPresets.pageSpells(selectedClass, pageIndex)
        val overrides = customOverrides[selectedClass.name].orEmpty()
        return defaults.map { slot -> overrides[slot.id] ?: slot }
    }

    fun withEditedSlot(slot: SpellSlot): TouchDeckConfig {
        val classMap = customOverrides[selectedClass.name].orEmpty().toMutableMap()
        classMap[slot.id] = slot
        val nextOverrides = customOverrides.toMutableMap()
        nextOverrides[selectedClass.name] = classMap
        return copy(customOverrides = nextOverrides)
    }

    fun resetCurrentClass(): TouchDeckConfig {
        val nextOverrides = customOverrides.toMutableMap()
        nextOverrides.remove(selectedClass.name)
        return copy(customOverrides = nextOverrides)
    }

    fun applyOverlayPreset(preset: OverlayLayoutPreset): TouchDeckConfig = copy(
        overlaySpellScale = preset.spellScale,
        overlayMoveScale = preset.moveScale,
        overlayTopBarScale = preset.topBarScale,
        overlayFishingScale = preset.fishingScale,
        overlaySpellOffsetX = preset.spellOffsetX,
        overlaySpellOffsetY = preset.spellOffsetY,
        overlayMoveOffsetX = preset.moveOffsetX,
        overlayMoveOffsetY = preset.moveOffsetY,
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

    fun pageSpells(wowClass: WowClassPreset, page: Int): List<SpellSlot> = when (page) {
        PAGE_MAIN -> mainBar(wowClass)
        PAGE_SHIFT -> shiftBar(wowClass)
        else -> utilityBar()
    }

    private fun mainBar(wowClass: WowClassPreset): List<SpellSlot> = when (wowClass) {
        WowClassPreset.ACTION_BAR -> listOf(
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
        WowClassPreset.WARRIOR -> listOf(
            slot(0, 0, "Heroic", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL),
            slot(0, 1, "Charge", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.BLOOD, cd = 15f),
            slot(0, 2, "Rend", SpellGlyph.AXE, SpellSchoolColor.BLOOD),
            slot(0, 3, "Mortal", SpellGlyph.SWORD, SpellSchoolColor.BLOOD, cd = 6f),
            slot(0, 4, "Overpower", SpellGlyph.AXE, SpellSchoolColor.FIRE, cd = 5f),
            slot(0, 5, "Execute", SpellGlyph.SKULL, SpellSchoolColor.BLOOD),
            slot(0, 6, "Whirlwind", SpellGlyph.STAR, SpellSchoolColor.PHYSICAL, cd = 10f),
            slot(0, 7, "Thunder", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST, cd = 4f),
            slot(0, 8, "Hamstring", SpellGlyph.DAGGER, SpellSchoolColor.PHYSICAL),
            slot(0, 9, "Pummel", SpellGlyph.FIST, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 10, "Shield Blk", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL, cd = 5f),
            slot(0, 11, "B. Shout", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY),
        )
        WowClassPreset.MAGE -> listOf(
            slot(0, 0, "Frostbolt", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST),
            slot(0, 1, "Fireball", SpellGlyph.FIREBALL, SpellSchoolColor.FIRE),
            slot(0, 2, "Fire Blast", SpellGlyph.FLAME, SpellSchoolColor.FIRE, cd = 8f),
            slot(0, 3, "Arc. Miss", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE),
            slot(0, 4, "Frost Nova", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, cd = 25f),
            slot(0, 5, "Cone Cold", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, cd = 10f),
            slot(0, 6, "Blink", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, cd = 15f),
            slot(0, 7, "Polymorph", SpellGlyph.STAR, SpellSchoolColor.ARCANE),
            slot(0, 8, "Counter", SpellGlyph.DEMON_EYE, SpellSchoolColor.ARCANE, cd = 24f),
            slot(0, 9, "Ice Shield", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, cd = 30f),
            slot(0, 10, "Blizzard", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST),
            slot(0, 11, "Arc. Int", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE),
        )
        WowClassPreset.PALADIN -> listOf(
            slot(0, 0, "Crusader", SpellGlyph.SWORD, SpellSchoolColor.HOLY, cd = 6f),
            slot(0, 1, "Judgement", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 2, "Seal Right", SpellGlyph.STAR, SpellSchoolColor.HOLY),
            slot(0, 3, "Consecrate", SpellGlyph.FLAME, SpellSchoolColor.HOLY, cd = 8f),
            slot(0, 4, "Flash Heal", SpellGlyph.HEAL_CROSS, SpellSchoolColor.HOLY),
            slot(0, 5, "Holy Light", SpellGlyph.HEART, SpellSchoolColor.HOLY),
            slot(0, 6, "Hammer Stn", SpellGlyph.AXE, SpellSchoolColor.HOLY, cd = 45f),
            slot(0, 7, "Cleanse", SpellGlyph.LEAF, SpellSchoolColor.HOLY),
            slot(0, 8, "Blessing", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY),
            slot(0, 9, "Freedom", SpellGlyph.WING_BLINK, SpellSchoolColor.HOLY, cd = 25f),
            slot(0, 10, "Div Shield", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 60f),
            slot(0, 11, "Lay Hands", SpellGlyph.HEART, SpellSchoolColor.HOLY, cd = 60f),
        )
        WowClassPreset.HUNTER -> listOf(
            slot(0, 0, "Auto Shot", SpellGlyph.BOW, SpellSchoolColor.NATURE),
            slot(0, 1, "Arcane Sht", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, cd = 6f),
            slot(0, 2, "Serpent", SpellGlyph.VENOM, SpellSchoolColor.NATURE),
            slot(0, 3, "Aimed Shot", SpellGlyph.TARGET, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 4, "Multi-Shot", SpellGlyph.BOW, SpellSchoolColor.NATURE, cd = 10f),
            slot(0, 5, "Concuss", SpellGlyph.STAR, SpellSchoolColor.ARCANE, cd = 12f),
            slot(0, 6, "Mark", SpellGlyph.TARGET, SpellSchoolColor.BLOOD),
            slot(0, 7, "Raptor", SpellGlyph.AXE, SpellSchoolColor.PHYSICAL, cd = 6f),
            slot(0, 8, "Wing Clip", SpellGlyph.DAGGER, SpellSchoolColor.PHYSICAL),
            slot(0, 9, "Pet Attack", SpellGlyph.PAW, SpellSchoolColor.BLOOD),
            slot(0, 10, "Mend Pet", SpellGlyph.HEART, SpellSchoolColor.NATURE),
            slot(0, 11, "Feign Dth", SpellGlyph.SKULL, SpellSchoolColor.SHADOW, cd = 30f),
        )
        WowClassPreset.ROGUE -> listOf(
            slot(0, 0, "Sinister", SpellGlyph.DAGGER, SpellSchoolColor.PHYSICAL),
            slot(0, 1, "Eviscerate", SpellGlyph.SWORD, SpellSchoolColor.BLOOD),
            slot(0, 2, "Backstab", SpellGlyph.DAGGER, SpellSchoolColor.BLOOD),
            slot(0, 3, "Slice Dice", SpellGlyph.STAR, SpellSchoolColor.HOLY),
            slot(0, 4, "Gouge", SpellGlyph.DEMON_EYE, SpellSchoolColor.PHYSICAL, cd = 10f),
            slot(0, 5, "Kick", SpellGlyph.FIST, SpellSchoolColor.BLOOD, cd = 10f),
            slot(0, 6, "Kidney", SpellGlyph.SKULL, SpellSchoolColor.BLOOD, cd = 20f),
            slot(0, 7, "Stealth", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 10f),
            slot(0, 8, "Sprint", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.HOLY, cd = 60f),
            slot(0, 9, "Evasion", SpellGlyph.WING_BLINK, SpellSchoolColor.ARCANE, cd = 60f),
            slot(0, 10, "Blind", SpellGlyph.VENOM, SpellSchoolColor.FEL, cd = 60f),
            slot(0, 11, "Vanish", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 60f),
        )
        WowClassPreset.PRIEST -> listOf(
            slot(0, 0, "Smite", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY),
            slot(0, 1, "SW: Pain", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
            slot(0, 2, "Mind Blast", SpellGlyph.DEMON_EYE, SpellSchoolColor.SHADOW, cd = 8f),
            slot(0, 3, "Mind Flay", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
            slot(0, 4, "PW: Shield", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY, cd = 4f),
            slot(0, 5, "Renew", SpellGlyph.LEAF, SpellSchoolColor.HOLY),
            slot(0, 6, "Flash Heal", SpellGlyph.HEAL_CROSS, SpellSchoolColor.HOLY),
            slot(0, 7, "Great Heal", SpellGlyph.HEART, SpellSchoolColor.HOLY),
            slot(0, 8, "Dispel", SpellGlyph.STAR, SpellSchoolColor.ARCANE),
            slot(0, 9, "Psychic", SpellGlyph.SKULL, SpellSchoolColor.SHADOW, cd = 30f),
            slot(0, 10, "Fade", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW, cd = 30f),
            slot(0, 11, "Fortitude", SpellGlyph.HOLY_SHIELD, SpellSchoolColor.HOLY),
        )
        WowClassPreset.SHAMAN -> listOf(
            slot(0, 0, "Lightning", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST),
            slot(0, 1, "Chain Lgt", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST, cd = 6f),
            slot(0, 2, "Earth Shk", SpellGlyph.FIST, SpellSchoolColor.NATURE, cd = 6f),
            slot(0, 3, "Flame Shk", SpellGlyph.FLAME, SpellSchoolColor.FIRE, cd = 6f),
            slot(0, 4, "Frost Shk", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, cd = 6f),
            slot(0, 5, "Stormstrk", SpellGlyph.AXE, SpellSchoolColor.FROST, cd = 10f),
            slot(0, 6, "Heal Wave", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE),
            slot(0, 7, "Lesser Hl", SpellGlyph.HEART, SpellSchoolColor.NATURE),
            slot(0, 8, "Searing", SpellGlyph.TOTEM, SpellSchoolColor.FIRE),
            slot(0, 9, "Earthbind", SpellGlyph.TOTEM, SpellSchoolColor.NATURE, cd = 15f),
            slot(0, 10, "Purge", SpellGlyph.STAR, SpellSchoolColor.ARCANE),
            slot(0, 11, "Ghost Wolf", SpellGlyph.PAW, SpellSchoolColor.FROST),
        )
        WowClassPreset.WARLOCK -> listOf(
            slot(0, 0, "Shadow Blt", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
            slot(0, 1, "Corruption", SpellGlyph.SKULL, SpellSchoolColor.SHADOW),
            slot(0, 2, "Immolate", SpellGlyph.FLAME, SpellSchoolColor.FIRE),
            slot(0, 3, "Agony", SpellGlyph.DEMON_EYE, SpellSchoolColor.SHADOW),
            slot(0, 4, "Drain Life", SpellGlyph.HEART, SpellSchoolColor.FEL),
            slot(0, 5, "Drain Soul", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
            slot(0, 6, "Fear", SpellGlyph.SKULL, SpellSchoolColor.SHADOW),
            slot(0, 7, "Life Tap", SpellGlyph.POTION, SpellSchoolColor.BLOOD),
            slot(0, 8, "Siphon", SpellGlyph.VENOM, SpellSchoolColor.FEL),
            slot(0, 9, "Death Coil", SpellGlyph.SKULL, SpellSchoolColor.FEL, cd = 60f),
            slot(0, 10, "Pet Attack", SpellGlyph.DEMON_EYE, SpellSchoolColor.FEL),
            slot(0, 11, "Healthstne", SpellGlyph.POTION, SpellSchoolColor.FEL, cd = 60f),
        )
        WowClassPreset.DRUID -> listOf(
            slot(0, 0, "Wrath", SpellGlyph.STAR, SpellSchoolColor.NATURE),
            slot(0, 1, "Moonfire", SpellGlyph.MOON, SpellSchoolColor.ARCANE),
            slot(0, 2, "Starfire", SpellGlyph.MOON, SpellSchoolColor.ARCANE),
            slot(0, 3, "Swarm", SpellGlyph.LEAF, SpellSchoolColor.NATURE),
            slot(0, 4, "Rejuv", SpellGlyph.LEAF, SpellSchoolColor.NATURE),
            slot(0, 5, "Regrowth", SpellGlyph.HEART, SpellSchoolColor.NATURE),
            slot(0, 6, "Heal Touch", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE),
            slot(0, 7, "Roots", SpellGlyph.LEAF, SpellSchoolColor.NATURE),
            slot(0, 8, "Bear Form", SpellGlyph.PAW, SpellSchoolColor.BLOOD),
            slot(0, 9, "Cat Form", SpellGlyph.PAW, SpellSchoolColor.FIRE),
            slot(0, 10, "Travel", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE),
            slot(0, 11, "MotW", SpellGlyph.PAW, SpellSchoolColor.NATURE),
        )
    }

    private fun shiftBar(wowClass: WowClassPreset): List<SpellSlot> = listOf(
        slot(1, 0, "Shift 1", wowClass.emblem, SpellSchoolColor.FIRE),
        slot(1, 1, "Shift 2", SpellGlyph.STAR, SpellSchoolColor.ARCANE),
        slot(1, 2, "Shift 3", SpellGlyph.SHIELD, SpellSchoolColor.PHYSICAL),
        slot(1, 3, "Shift 4", SpellGlyph.LIGHTNING, SpellSchoolColor.FROST),
        slot(1, 4, "Shift 5", SpellGlyph.HEAL_CROSS, SpellSchoolColor.HOLY),
        slot(1, 5, "Shift 6", SpellGlyph.SHADOW_BOLT, SpellSchoolColor.SHADOW),
        slot(1, 6, "Trinket 1", SpellGlyph.STAR, SpellSchoolColor.HOLY, cd = 60f),
        slot(1, 7, "Trinket 2", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE, cd = 60f),
        slot(1, 8, "HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, cd = 60f),
        slot(1, 9, "Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, cd = 60f),
        slot(1, 10, "Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, cd = 60f),
        slot(1, 11, "Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, cd = 3f),
    )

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

    fun classAbilityCatalog(wowClass: WowClassPreset): List<SpellTemplate> {
        val baseFromMain = mainBar(wowClass).map {
            SpellTemplate(it.label, it.glyph, it.school, it.cooldownSeconds)
        }
        val extras = when (wowClass) {
            WowClassPreset.ROGUE -> listOf(
                SpellTemplate("Auto Atk", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, 0f),
                SpellTemplate("Ambush", SpellGlyph.DAGGER, SpellSchoolColor.BLOOD),
                SpellTemplate("Cheap Shot", SpellGlyph.FIST, SpellSchoolColor.BLOOD),
                SpellTemplate("Garrote", SpellGlyph.VENOM, SpellSchoolColor.BLOOD),
                SpellTemplate("Rupture", SpellGlyph.FLAME, SpellSchoolColor.BLOOD),
                SpellTemplate("Sap", SpellGlyph.STEALTH, SpellSchoolColor.SHADOW),
                SpellTemplate("Feint", SpellGlyph.WING_BLINK, SpellSchoolColor.PHYSICAL, 10f),
                SpellTemplate("Blade Flur", SpellGlyph.AXE, SpellSchoolColor.FIRE, 60f),
                SpellTemplate("Adrenaline", SpellGlyph.LIGHTNING, SpellSchoolColor.HOLY, 60f),
                SpellTemplate("Cold Blood", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, 60f),
                SpellTemplate("Pick Pckt", SpellGlyph.SCROLL, SpellSchoolColor.UTILITY, 0f),
                SpellTemplate("Throw", SpellGlyph.BOW, SpellSchoolColor.PHYSICAL, 0f),
            )
            WowClassPreset.WARRIOR -> listOf(
                SpellTemplate("Auto Atk", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, 0f),
                SpellTemplate("Taunt", SpellGlyph.SKULL, SpellSchoolColor.BLOOD, 8f),
                SpellTemplate("Sunder", SpellGlyph.AXE, SpellSchoolColor.PHYSICAL),
                SpellTemplate("Revenge", SpellGlyph.SHIELD, SpellSchoolColor.BLOOD, 5f),
                SpellTemplate("Cleave", SpellGlyph.AXE, SpellSchoolColor.FIRE),
                SpellTemplate("Bloodthrst", SpellGlyph.HEART, SpellSchoolColor.BLOOD, 6f),
                SpellTemplate("Intercept", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.FIRE, 30f),
                SpellTemplate("Demo Shout", SpellGlyph.DEMON_EYE, SpellSchoolColor.SHADOW),
                SpellTemplate("Battle St", SpellGlyph.SWORD, SpellSchoolColor.UTILITY),
                SpellTemplate("Def Stance", SpellGlyph.SHIELD, SpellSchoolColor.FROST),
                SpellTemplate("Zerk Stnc", SpellGlyph.FLAME, SpellSchoolColor.BLOOD),
            )
            WowClassPreset.MAGE -> listOf(
                SpellTemplate("Pyroblast", SpellGlyph.FIREBALL, SpellSchoolColor.FIRE),
                SpellTemplate("Scorch", SpellGlyph.FLAME, SpellSchoolColor.FIRE),
                SpellTemplate("Arc. Expl", SpellGlyph.ARCANE, SpellSchoolColor.ARCANE),
                SpellTemplate("Flamestrk", SpellGlyph.FLAME, SpellSchoolColor.FIRE),
                SpellTemplate("Ice Block", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, 60f),
                SpellTemplate("Cold Snap", SpellGlyph.FROSTBOLT, SpellSchoolColor.FROST, 60f),
                SpellTemplate("Evocation", SpellGlyph.STAR, SpellSchoolColor.ARCANE, 60f),
                SpellTemplate("Wand", SpellGlyph.STAR, SpellSchoolColor.UTILITY, 0f),
            )
            WowClassPreset.HUNTER -> listOf(
                SpellTemplate("Freeze Trp", SpellGlyph.ICE_BARRIER, SpellSchoolColor.FROST, 15f),
                SpellTemplate("Immo Trap", SpellGlyph.FLAME, SpellSchoolColor.FIRE, 15f),
                SpellTemplate("Scatter", SpellGlyph.TARGET, SpellSchoolColor.FIRE, 30f),
                SpellTemplate("Rapid Fire", SpellGlyph.BOW, SpellSchoolColor.FIRE, 60f),
                SpellTemplate("Aspect Hwk", SpellGlyph.WING_BLINK, SpellSchoolColor.NATURE),
                SpellTemplate("Cheetah", SpellGlyph.BOOT_SPRINT, SpellSchoolColor.NATURE),
                SpellTemplate("Call Pet", SpellGlyph.PAW, SpellSchoolColor.NATURE),
            )
            else -> listOf(
                SpellTemplate("Auto Atk", SpellGlyph.SWORD, SpellSchoolColor.PHYSICAL, 0f),
                SpellTemplate("Interact", SpellGlyph.TARGET, SpellSchoolColor.UTILITY, 0f),
                SpellTemplate("HP Potion", SpellGlyph.POTION, SpellSchoolColor.BLOOD, 60f),
                SpellTemplate("Mana Pot", SpellGlyph.POTION, SpellSchoolColor.FROST, 60f),
                SpellTemplate("Bandage", SpellGlyph.HEAL_CROSS, SpellSchoolColor.NATURE, 60f),
                SpellTemplate("Mount", SpellGlyph.MOUNT, SpellSchoolColor.UTILITY, 3f),
                SpellTemplate("Hearth", SpellGlyph.HOLY_LIGHT, SpellSchoolColor.HOLY, 60f),
            )
        }
        return (baseFromMain + extras).distinctBy { it.label }
    }
}
