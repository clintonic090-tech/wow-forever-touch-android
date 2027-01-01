package app.gamenative.ui.screen.wow.touch

import com.winlator.xserver.Pointer
import com.winlator.xserver.XKeycode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UniversalTouchDeckTest {

    private class RecordingSink : TouchInputSink {
        val events = mutableListOf<String>()

        override fun pressKey(key: XKeycode) {
            events.add("KD:${key.name}")
        }

        override fun releaseKey(key: XKeycode) {
            events.add("KU:${key.name}")
        }

        override fun pressPointerButton(button: Pointer.Button) {
            events.add("MD:${button.name}")
        }

        override fun releasePointerButton(button: Pointer.Button) {
            events.add("MU:${button.name}")
        }

        override fun movePointerDelta(dx: Int, dy: Int) {
            events.add("MM:$dx,$dy")
        }
    }

    @Test
    fun autoMode_barPhonePortrait_usesSplitWithExact16By9TopAndCutoutSpacer() {
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 1080,
            windowHeightPx = 2400,
            posture = DevicePostureState(),
        )
        assertEquals(ResolvedTouchPresentation.SPLIT_TOP_BOTTOM, presentation)

        val split = computeSplitDisplayLayout(
            totalWidthPx = 1080,
            totalHeightPx = 2400,
            topCutoutInsetPx = 88,
            minDividerHeightPx = 80,
            preferredTopRatio = 0.50f,
            fitPortraitTo16By9 = true,
            posture = DevicePostureState(),
        )
        assertFalse(split.alignedToHardwareHinge)
        assertEquals(88, split.topCutoutSpacerPx)
        // Exact 16:9 height for 1080px width = 608px, clamped cleanly above 30% of usable height (670px)
        assertTrue(split.topDisplayHeightPx in 608..700)
        assertEquals(2400, split.topCutoutSpacerPx + split.topDisplayHeightPx + split.dividerHeightPx + split.bottomDeckHeightPx)

        val res = fitUniversalScreenSize("1280x720", windowWidth = 1080, windowHeight = 2400, mode = TouchLayoutMode.AUTO)
        assertEquals("1280x720", res)
    }

    @Test
    fun autoMode_barPhoneLandscape_usesFloatingLandscapeOverlayAndWideRender() {
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 2400,
            windowHeightPx = 1080,
            posture = DevicePostureState(),
        )
        assertEquals(ResolvedTouchPresentation.LANDSCAPE_OVERLAY, presentation)

        val res = fitUniversalScreenSize("1280x720", windowWidth = 2400, windowHeight = 1080, mode = TouchLayoutMode.AUTO)
        val (w, h) = res.split("x").map { it.toInt() }
        assertTrue("Expected ~2.22:1 landscape aspect, got $w x $h", w.toFloat() / h in 2.15f..2.28f)
    }

    @Test
    fun autoMode_foldableFlexHinge_snapsToHardwareHingeInSplitMode() {
        val posture = DevicePostureState(
            hasHorizontalHinge = true,
            isHalfOpened = true,
            hingeTopPx = 960,
            hingeBottomPx = 1008,
        )
        val presentation = resolveTouchPresentation(
            mode = TouchLayoutMode.AUTO,
            windowWidthPx = 2184,
            windowHeightPx = 1968,
            posture = posture,
        )
        assertEquals(ResolvedTouchPresentation.SPLIT_TOP_BOTTOM, presentation)

        val split = computeSplitDisplayLayout(
            totalWidthPx = 2184,
            totalHeightPx = 1968,
            topCutoutInsetPx = 0,
            minDividerHeightPx = 80,
            preferredTopRatio = 0.50f,
            fitPortraitTo16By9 = true,
            posture = posture,
        )
        assertTrue(split.alignedToHardwareHinge)
        assertEquals(944, split.topDisplayHeightPx)
        assertEquals(944, split.bottomDeckHeightPx)
    }

    @Test
    fun spellTapAndModifiers_respectStickyShiftAnd75msMinHold() {
        val sink = RecordingSink()
        var nowMs = 500L
        var scheduledDelay: Long? = null
        var scheduledAction: (() -> Unit)? = null
        val controller = TouchX11Controller(
            sink = sink,
            minTapHoldMs = 75L,
            clockMs = { nowMs },
            scheduleDelayed = { d, action ->
                scheduledDelay = d
                scheduledAction = action
            },
        )
        val shiftSpell = SpellSlot(
            id = "p1_s0",
            label = "Kick",
            key = SpellKey.KEY_1,
            modifier = SpellModifier.SHIFT,
            glyph = SpellGlyph.FIST,
            school = SpellSchoolColor.BLOOD,
        )

        controller.setStickyModifier(SpellModifier.SHIFT, true)
        controller.pressSpellSlot(shiftSpell)
        nowMs += 25L
        controller.releaseSpellSlot(shiftSpell.id)

        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_1"), sink.events)
        assertEquals(50L, scheduledDelay)
        scheduledAction!!.invoke()
        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_1", "KU:KEY_1"), sink.events)

        controller.setStickyModifier(SpellModifier.SHIFT, false)
        assertEquals("KU:KEY_SHIFT_L", sink.events.last())
    }

    @Test
    fun allClassPresetsAndCatalogs_areComplete() {
        for (preset in WowClassPreset.entries) {
            val cfg = TouchDeckConfig(selectedClass = preset)
            for (page in 0..2) {
                val slots = cfg.resolvedSpellsForPage(page)
                assertEquals(12, slots.size)
                assertEquals(12, slots.map { it.id }.toSet().size)
            }
            assertTrue(TouchSpellPresets.classAbilityCatalog(preset).size >= 12)
        }
    }

    @Test
    fun inputPlayStyles_resolveLayoutGamepadAndOverlayFlagsCorrectly() {
        val touch = TouchDeckConfig(inputStyle = InputPlayStyle.TOUCH_DECK, layoutMode = TouchLayoutMode.AUTO)
        assertEquals(TouchLayoutMode.AUTO, touch.effectiveLayoutMode)
        assertTrue(touch.usesTouchControls)
        assertTrue(touch.usesDirectTouchMode)
        assertFalse(touch.enablesGamePad)
        assertTrue(touch.suppressesVirtualGamepadOverlay)

        val controller = TouchDeckConfig(inputStyle = InputPlayStyle.CONTROLLER, layoutMode = TouchLayoutMode.SPLIT_TOP_BOTTOM)
        assertEquals(TouchLayoutMode.FULLSCREEN_CLEAN, controller.effectiveLayoutMode)
        assertFalse(controller.usesTouchControls)
        assertFalse(controller.usesDirectTouchMode)
        assertTrue(controller.enablesGamePad)
        assertFalse(controller.suppressesVirtualGamepadOverlay)

        val kbMouse = TouchDeckConfig(inputStyle = InputPlayStyle.KEYBOARD_MOUSE, layoutMode = TouchLayoutMode.SPLIT_TOP_BOTTOM)
        assertEquals(TouchLayoutMode.FULLSCREEN_CLEAN, kbMouse.effectiveLayoutMode)
        assertFalse(kbMouse.usesTouchControls)
        assertFalse(kbMouse.usesDirectTouchMode)
        assertFalse(kbMouse.enablesGamePad)
        assertTrue(kbMouse.suppressesVirtualGamepadOverlay)

        val hybrid = TouchDeckConfig(inputStyle = InputPlayStyle.HYBRID_CONTROLLER_TOUCH, layoutMode = TouchLayoutMode.AUTO)
        assertEquals(TouchLayoutMode.AUTO, hybrid.effectiveLayoutMode)
        assertTrue(hybrid.usesTouchControls)
        assertTrue(hybrid.usesDirectTouchMode)
        assertTrue(hybrid.enablesGamePad)
        assertTrue(hybrid.suppressesVirtualGamepadOverlay)
    }

    @Test
    fun fishingDeckActions_dispatchExpectedFunctionKeyChordsToX11() {
        val sink = RecordingSink()
        val controller = TouchX11Controller(
            sink = sink,
            minTapHoldMs = 0L,
            clockMs = { 1000L },
        )

        // Smart Cast / Reel (F9)
        controller.pressSpellSlot(FishingDeckActions.CAST_OR_REEL)
        controller.releaseSpellSlot(FishingDeckActions.CAST_OR_REEL.id)
        assertEquals(listOf("KD:KEY_F9", "KU:KEY_F9"), sink.events)

        // Apply Best Lure (Shift+F9)
        sink.events.clear()
        controller.pressSpellSlot(FishingDeckActions.APPLY_LURE)
        controller.releaseSpellSlot(FishingDeckActions.APPLY_LURE.id)
        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_F9", "KU:KEY_F9", "KU:KEY_SHIFT_L"), sink.events)

        // Swap Pole (Shift+F10) & Splash Audio Boost (F12)
        sink.events.clear()
        controller.pressSpellSlot(FishingDeckActions.SWAP_POLE)
        controller.releaseSpellSlot(FishingDeckActions.SWAP_POLE.id)
        controller.pressSpellSlot(FishingDeckActions.SPLASH_AUDIO)
        controller.releaseSpellSlot(FishingDeckActions.SPLASH_AUDIO.id)
        assertEquals(
            listOf("KD:KEY_SHIFT_L", "KD:KEY_F10", "KU:KEY_F10", "KU:KEY_SHIFT_L", "KD:KEY_F12", "KU:KEY_F12"),
            sink.events,
        )

        val defaultConfig = TouchDeckConfig()
        assertTrue(defaultConfig.installFishingAddon)
        assertFalse(defaultConfig.fishingModeActive)
        assertFalse(defaultConfig.verticalFishingMode)
        assertFalse(defaultConfig.forcesPortraitForFishing)
    }

    @Test
    fun verticalFishingMode_forcesPortraitSplitAndCrisp16By9EvenFromLandscape() {
        val combatVertical = TouchDeckConfig(
            inputStyle = InputPlayStyle.TOUCH_DECK,
            layoutMode = TouchLayoutMode.LANDSCAPE_OVERLAY,
            fishingModeActive = false,
            verticalFishingMode = true,
        )
        assertFalse(combatVertical.forcesPortraitForFishing)

        val controllerVertical = TouchDeckConfig(
            inputStyle = InputPlayStyle.CONTROLLER,
            fishingModeActive = true,
            verticalFishingMode = true,
        )
        assertFalse(controllerVertical.forcesPortraitForFishing)

        val activeVertical = TouchDeckConfig(
            inputStyle = InputPlayStyle.TOUCH_DECK,
            layoutMode = TouchLayoutMode.LANDSCAPE_OVERLAY,
            fishingModeActive = true,
            verticalFishingMode = true,
        )
        assertTrue(activeVertical.forcesPortraitForFishing)

        // Even on landscape bounds with OVERLAY combat mode, vertical fishing forces SPLIT_TOP_BOTTOM
        val presentation = resolveTouchPresentation(
            mode = activeVertical.effectiveLayoutMode,
            windowWidthPx = 2400,
            windowHeightPx = 1080,
            posture = DevicePostureState(),
            forceVerticalSplit = activeVertical.forcesPortraitForFishing,
        )
        assertEquals(ResolvedTouchPresentation.SPLIT_TOP_BOTTOM, presentation)

        // Clean fullscreen mode stays clean even if forceVerticalSplit is passed
        assertEquals(
            ResolvedTouchPresentation.FULLSCREEN_CLEAN,
            resolveTouchPresentation(
                mode = TouchLayoutMode.FULLSCREEN_CLEAN,
                windowWidthPx = 2400,
                windowHeightPx = 1080,
                posture = DevicePostureState(),
                forceVerticalSplit = true,
            ),
        )

        // Launching vertical fishing while holding a 20:9 bar phone sideways still renders crisp 16:9
        val barPhoneRes = fitUniversalScreenSize(
            baseSize = "1280x720",
            windowWidth = 2400,
            windowHeight = 1080,
            mode = TouchLayoutMode.LANDSCAPE_OVERLAY,
            fitPortraitTo16By9 = true,
            forceVerticalSplit = true,
        )
        assertEquals("1280x720", barPhoneRes)

        // Near-square foldable launched sideways in vertical fishing fits portrait top half cleanly
        val foldableRes = fitUniversalScreenSize(
            baseSize = "1280x720",
            windowWidth = 2184,
            windowHeight = 1968,
            mode = TouchLayoutMode.AUTO,
            topRatio = 0.50f,
            fitPortraitTo16By9 = true,
            forceVerticalSplit = true,
        )
        val (fw, fh) = foldableRes.split("x").map { it.toInt() }
        assertTrue("Expected foldable portrait top aspect ~1.80, got $fw x $fh", fw.toFloat() / fh in 1.72f..1.88f)
    }

    @Test
    fun overlayPresetsAndDefaults_keepBagBarClearAndCustomizeScales() {
        val defaultConfig = TouchDeckConfig()
        // Default landscape spell deck is lifted above WoW's bottom-right Bag Bar
        assertTrue("Expected bag-safe negative Y lift by default", defaultConfig.overlaySpellOffsetY <= -30f)
        assertTrue(defaultConfig.overlaySpellScale in 0.70f..0.95f)
        assertTrue(defaultConfig.showOverlayCameraPad)

        val compact = defaultConfig.applyOverlayPreset(OverlayLayoutPreset.COMPACT)
        assertEquals(OverlayLayoutPreset.COMPACT.spellScale, compact.overlaySpellScale, 0.001f)
        assertEquals(OverlayLayoutPreset.COMPACT.moveScale, compact.overlayMoveScale, 0.001f)
        assertEquals(OverlayLayoutPreset.COMPACT.spellOffsetY, compact.overlaySpellOffsetY, 0.001f)

        val large = defaultConfig.applyOverlayPreset(OverlayLayoutPreset.LARGE)
        assertTrue(large.overlaySpellScale > 1.0f)
        assertTrue(large.overlayMoveScale > 1.0f)

        val customMoved = large.copy(overlayMoveOffsetX = 48f, overlaySpellOffsetX = -60f, overlayTopBarOffsetY = 24f)
        val reset = customMoved.resetOverlayLayout()
        assertEquals(0f, reset.overlayMoveOffsetX, 0.001f)
        assertEquals(0f, reset.overlaySpellOffsetX, 0.001f)
        assertEquals(0f, reset.overlayTopBarOffsetY, 0.001f)
        assertEquals(OverlayLayoutPreset.BAG_CLEAR.spellOffsetY, reset.overlaySpellOffsetY, 0.001f)

        // Verify Shift+B opens all bags cleanly
        val sink = RecordingSink()
        val controller = TouchX11Controller(sink = sink, minTapHoldMs = 0L)
        controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_B, "All Bags")
        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_B", "KU:KEY_B", "KU:KEY_SHIFT_L"), sink.events)
        assertEquals(SpellModifier.SHIFT, FishingDeckActions.OPEN_BAGS.modifier)
        assertEquals(SpellKey.KEY_B, FishingDeckActions.OPEN_BAGS.key)
    }

    @Test
    fun mobileArcPlacements_haveZeroOverlapAndStayWithinBoundsAcrossScalesAndMirroring() {
        val defaultConfig = TouchDeckConfig()
        assertEquals(OverlayCombatStyle.MOBILE_ARC, defaultConfig.combatStyle)
        assertFalse(defaultConfig.topBarCollapsed)

        for (scale in listOf(0.60f, 0.84f, 1.0f, 1.25f)) {
            for (mirror in listOf(false, true)) {
                val placements = computeMobileArcSlotPlacements(slotCount = 12, uiScale = scale, mirrorHorizontal = mirror)
                assertEquals(12, placements.size)
                assertEquals(0, placements[0].tier)
                assertTrue("Hero button must be larger than inner rotation buttons", placements[0].diameterDp > placements[1].diameterDp)
                assertTrue("Inner rotation buttons must be larger than outer arc buttons", placements[1].diameterDp > placements[5].diameterDp)

                val maxW = MOBILE_ARC_BASE_WIDTH_DP * scale
                val maxH = MOBILE_ARC_BASE_HEIGHT_DP * scale
                for (p in placements) {
                    val r = p.diameterDp / 2f
                    assertTrue("Button ${p.slotIndex} left out of bounds at scale=$scale", p.centerXDp - r >= -0.5f)
                    assertTrue("Button ${p.slotIndex} right out of bounds at scale=$scale", p.centerXDp + r <= maxW + 0.5f)
                    assertTrue("Button ${p.slotIndex} top out of bounds at scale=$scale", p.centerYDp - r >= -0.5f)
                    assertTrue("Button ${p.slotIndex} bottom out of bounds at scale=$scale", p.centerYDp + r <= maxH + 0.5f)
                }

                // Pairwise zero-overlap check across all 12 circular buttons
                for (i in placements.indices) {
                    for (j in i + 1 until placements.size) {
                        val a = placements[i]
                        val b = placements[j]
                        val dx = a.centerXDp - b.centerXDp
                        val dy = a.centerYDp - b.centerYDp
                        val dist = kotlin.math.hypot(dx.toDouble(), dy.toDouble()).toFloat()
                        val minDist = (a.diameterDp + b.diameterDp) / 2f + 2f * scale
                        assertTrue(
                            "Slots ${a.slotIndex} and ${b.slotIndex} overlap at scale=$scale mirror=$mirror (dist=$dist < min=$minDist)",
                            dist >= minDist,
                        )
                    }
                }
            }
        }
    }

    @Test
    fun all28WowForeverSpecsAndSpellbooks_areCompleteWithUniqueIconsAndSignatures() {
        assertEquals(29, WowSpecPreset.entries.size) // 1 Generic + 28 Class Specs (3x8 + 4 Druid)
        assertTrue("Expected 180+ custom SpellGlyph entries, got ${SpellGlyph.entries.size}", SpellGlyph.entries.size >= 180)

        for (spec in WowSpecPreset.entries) {
            val cfg = TouchDeckConfig().withClassAndSpec(spec.wowClass, spec)
            assertEquals(spec, cfg.resolvedSpec)
            for (page in 0..2) {
                val slots = cfg.resolvedSpellsForPage(page)
                assertEquals("Expected 12 slots on page $page for ${spec.name}", 12, slots.size)
                assertEquals("Duplicate slot ids on page $page for ${spec.name}", 12, slots.map { it.id }.toSet().size)
            }
            val bar1Glyphs = cfg.resolvedSpellsForPage(TouchSpellPresets.PAGE_MAIN).map { it.glyph }.toSet()
            assertEquals("Expected 12 unique icons on Bar 1 for ${spec.name}", 12, bar1Glyphs.size)

            val specBook = TouchSpellPresets.specAbilityCatalog(spec)
            assertTrue("Expected >= 20 spells in spec catalog for ${spec.name}, got ${specBook.size}", specBook.size >= 20)
        }

        // Verify authentic WoW Forever abilities exist in each class spellbook
        fun labelsOf(cls: WowClassPreset): Set<String> =
            TouchSpellPresets.classAbilityCatalog(cls).map { it.label }.toSet()

        assertTrue(labelsOf(WowClassPreset.ROGUE).containsAll(listOf("Sinister", "Slice Dice", "Eviscerate", "Mutilate", "Death Mark", "Shank", "Hemorrhage", "Ghostly")))
        assertFalse("Envenom does not exist in WoW Forever", labelsOf(WowClassPreset.ROGUE).contains("Envenom"))
        assertTrue(labelsOf(WowClassPreset.WARRIOR).containsAll(listOf("Mortal Str", "Bloodthrst", "Shield Slm", "Victory R", "Slam", "Death Wish", "Conc Blow")))
        assertTrue(labelsOf(WowClassPreset.MAGE).containsAll(listOf("Arc Blast", "Arc Wrath", "Frostfire", "Ice Lance", "Decipher")))
        assertTrue(labelsOf(WowClassPreset.PALADIN).containsAll(listOf("Holy Strk", "Seal Cmd", "Seal Right", "Seal Fury", "Right Fury", "Lgt Vigil", "Consecrate")))
        assertTrue(labelsOf(WowClassPreset.HUNTER).containsAll(listOf("Summ Hawk", "Sniper Sht", "Aimed Shot", "Intimidate", "Raptor Str", "Mongoose")))
        assertTrue(labelsOf(WowClassPreset.PRIEST).containsAll(listOf("Penance", "Pr Mending", "Dev Plague", "SW: Death", "Vamp Emb", "Holy Fire", "Shadowform")))
        assertFalse("Vampiric Touch does not exist in WoW Forever", labelsOf(WowClassPreset.PRIEST).contains("Vamp Touch"))
        assertTrue(labelsOf(WowClassPreset.SHAMAN).containsAll(listOf("Stormstrk", "Rage Fars", "Elem Mast", "Fire Nova", "Riptide", "Water Shld", "Call Elem", "Chain Heal")))
        assertFalse("Lava Burst was removed in WoW Forever", labelsOf(WowClassPreset.SHAMAN).contains("Lava Burst"))
        assertFalse("Lava Lash is not in WoW Forever", labelsOf(WowClassPreset.SHAMAN).contains("Lava Lash"))
        assertTrue(labelsOf(WowClassPreset.WARLOCK).containsAll(listOf("Wrack", "Incinerate", "Conflag", "Shadowburn", "Soul Fire", "Rain Fire", "Demon Sac", "Soul Link")))
        assertFalse("Chaos Bolt does not exist in WoW Forever", labelsOf(WowClassPreset.WARLOCK).contains("Chaos Bolt"))
        assertTrue(labelsOf(WowClassPreset.DRUID).containsAll(listOf("Shred", "Rake", "Rip", "Feroc Bite", "Shift Pwr", "Primal Bt", "Lacerate", "Swipe", "Wild Grwth", "Starfire")))

        // Spec-exclusivity regression guards (Wowhead WoW Forever audit)
        fun bar1Labels(spec: WowSpecPreset): Set<String> =
            TouchDeckConfig().withClassAndSpec(spec.wowClass, spec).resolvedSpellsForPage(0).map { it.label }.toSet()

        // Rogue: Death Mark is Subtlety-only; Mutilate is Assassination-only; Shank is on all 3 specs
        assertFalse("Death Mark must NOT be in Assassination", bar1Labels(WowSpecPreset.ROGUE_ASSASSINATION).contains("Death Mark"))
        assertTrue("Death Mark must be in Subtlety", bar1Labels(WowSpecPreset.ROGUE_SUBTLETY).contains("Death Mark"))
        assertTrue("Mutilate must be in Assassination", bar1Labels(WowSpecPreset.ROGUE_ASSASSINATION).contains("Mutilate"))
        assertTrue("Shank must be in Combat", bar1Labels(WowSpecPreset.ROGUE_COMBAT).contains("Shank"))
        assertTrue("Shank must be in Assassination", bar1Labels(WowSpecPreset.ROGUE_ASSASSINATION).contains("Shank"))
        assertTrue("Shank must be in Subtlety", bar1Labels(WowSpecPreset.ROGUE_SUBTLETY).contains("Shank"))

        // Mage: Fire-only Pyroblast must NOT be in Arcane Bar 1
        assertFalse("Pyroblast must NOT be in Arcane", bar1Labels(WowSpecPreset.MAGE_ARCANE).contains("Pyroblast"))

        // Druid: Primal Bite is Bear-only; Cat uses Ferocious Bite + Rake + Shifting Power; Restoration has no passive Bloom button
        assertFalse("Primal Bite is Bear-only, not Cat", bar1Labels(WowSpecPreset.DRUID_FERAL_CAT).contains("Primal Bt"))
        assertTrue("Primal Bite must be in Feral Bear", bar1Labels(WowSpecPreset.DRUID_FERAL_BEAR).contains("Primal Bt"))
        assertTrue("Ferocious Bite must be in Feral Cat", bar1Labels(WowSpecPreset.DRUID_FERAL_CAT).contains("Feroc Bite"))
        assertFalse("Bloom is a passive talent, not an active Resto button", bar1Labels(WowSpecPreset.DRUID_RESTORATION).contains("Bloom"))

        // Verify Combat Rogue default Bar 1 puts Sinister Strike on Hero Slot 1 + Slice & Dice + Eviscerate + Shank + Kick + Kidney + Evasion
        val combatBar1 = TouchDeckConfig().withClassAndSpec(WowClassPreset.ROGUE, WowSpecPreset.ROGUE_COMBAT).resolvedSpellsForPage(0)
        assertEquals("Sinister", combatBar1[0].label)
        assertEquals("Slice Dice", combatBar1[1].label)
        assertEquals("Eviscerate", combatBar1[2].label)
        assertEquals("Shank", combatBar1[3].label)
        assertTrue(combatBar1.any { it.label == "Kick" })
        assertTrue(combatBar1.any { it.label == "Kidney" })
        assertTrue(combatBar1.any { it.label == "Evasion" })
    }

    @Test
    fun independentArcAndCamScalingAndPositioning_doNotAffectEachOther() {
        val base = TouchDeckConfig()
        val resizedCamOnly = base.copy(overlayCamScale = 1.30f, overlayCamOffsetX = -42f, overlayCamOffsetY = -90f)
        assertEquals(base.overlaySpellScale, resizedCamOnly.overlaySpellScale, 0.001f)
        assertEquals(base.overlaySpellOffsetX, resizedCamOnly.overlaySpellOffsetX, 0.001f)
        assertEquals(base.overlaySpellOffsetY, resizedCamOnly.overlaySpellOffsetY, 0.001f)

        val resizedArcOnly = base.copy(overlaySpellScale = 1.18f, overlaySpellOffsetX = -85f, overlaySpellOffsetY = -12f)
        assertEquals(base.overlayCamScale, resizedArcOnly.overlayCamScale, 0.001f)
        assertEquals(base.overlayCamOffsetX, resizedArcOnly.overlayCamOffsetX, 0.001f)
        assertEquals(base.overlayCamOffsetY, resizedArcOnly.overlayCamOffsetY, 0.001f)

        val reset = resizedCamOnly.resetOverlayLayout()
        assertEquals(OverlayLayoutPreset.BAG_CLEAR.camScale, reset.overlayCamScale, 0.001f)
        assertEquals(OverlayLayoutPreset.BAG_CLEAR.camOffsetX, reset.overlayCamOffsetX, 0.001f)
        assertEquals(OverlayLayoutPreset.BAG_CLEAR.camOffsetY, reset.overlayCamOffsetY, 0.001f)
    }

    @Test
    fun hideWowActionBarsToggle_dispatchesShiftF12ChordCleanly() {
        val sink = RecordingSink()
        val controller = TouchX11Controller(sink = sink, minTapHoldMs = 0L)
        val cfg = TouchDeckConfig()
        assertFalse(cfg.hideGameActionBars)
        assertEquals(SpellModifier.SHIFT, FishingDeckActions.TOGGLE_WOW_ACTION_BARS.modifier)
        assertEquals(SpellKey.KEY_F12, FishingDeckActions.TOGGLE_WOW_ACTION_BARS.key)

        controller.tapChord(SpellModifier.SHIFT, XKeycode.KEY_F12, "Hide WoW Bars")
        assertEquals(listOf("KD:KEY_SHIFT_L", "KD:KEY_F12", "KU:KEY_F12", "KU:KEY_SHIFT_L"), sink.events)
    }
}
