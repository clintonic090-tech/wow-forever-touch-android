-- WoWForeverFishing: 100% Blizzard-legal fishing companion for WoW Forever Touch.
-- Uses standard Soft-Target Interact CVars and SecureActionButtonTemplate override bindings:
--   F9        : Smart Cast / Reel (casts Fishing when idle; reels via INTERACTTARGET while channeling)
--   F10       : Cast Fishing directly
--   F11       : Reel / Interact with Soft Target directly
--   F12       : Toggle Splash Audio Boost (cranks SFX, lowers Music/Ambience, restores cleanly)
--   SHIFT-F9  : Apply best Fishing Lure from bags to Main Hand pole (slot 16)
--   SHIFT-F10 : Swap Fishing Pole <-> saved Combat Weapons
--   SHIFT-F11 : Toggle Auto-Loot
--   SHIFT-F12 : Toggle In-Game Action Bars Hidden / Shown (keeps 1-= touch binds active!)

local ADDON_NAME = ...

local GetNumSlots = (C_Container and C_Container.GetContainerNumSlots) or GetContainerNumSlots
local GetItemID = (C_Container and C_Container.GetContainerItemID) or GetContainerItemID
local GetItemInfoInstantCompat = (C_Item and C_Item.GetItemInfoInstant) or GetItemInfoInstant
local EquipItemByNameCompat = (C_Item and C_Item.EquipItemByName) or EquipItemByName

local FISHING_SPELL_ID = 7620
local WEAPON_CLASS_ID = (Enum and Enum.ItemClass and Enum.ItemClass.Weapon) or 2
local FISHING_POLE_SUBCLASS_ID = (Enum and Enum.ItemWeaponSubclass and Enum.ItemWeaponSubclass.Fishingpole) or 20

-- Ranked strongest-first so SHIFT-F9 always applies your highest-skill lure in bags.
local KNOWN_LURE_IDS = {
    68049, -- Heat-Treated Spinning Lure (+150)
    46006, -- Glow Worm (+100)
    34861, -- Sharpened Fish Hook (+100)
    6533,  -- Aquadynamic Fish Attractor (+100)
    7307,  -- Flesh Eating Worm (+75)
    6532,  -- Bright Baubles (+75)
    6530,  -- Nightcrawlers (+50)
    6529,  -- Shiny Bauble (+25)
}

local function GetFishingSpellName()
    if C_Spell and C_Spell.GetSpellInfo then
        local info = C_Spell.GetSpellInfo(FISHING_SPELL_ID)
        if info and info.name then
            return info.name
        end
    end
    if GetSpellInfo then
        local name = GetSpellInfo(FISHING_SPELL_ID)
        if name then
            return name
        end
    end
    return "Fishing"
end

local function SafeSetCVar(name, value)
    if C_CVar and C_CVar.SetCVar then
        pcall(C_CVar.SetCVar, name, tostring(value))
    elseif SetCVar then
        pcall(SetCVar, name, tostring(value))
    end
end

local function SafeGetCVar(name)
    local ok, val
    if C_CVar and C_CVar.GetCVar then
        ok, val = pcall(C_CVar.GetCVar, name)
    elseif GetCVar then
        ok, val = pcall(GetCVar, name)
    end
    return ok and val or nil
end

local function PrintMsg(text)
    if DEFAULT_CHAT_FRAME then
        DEFAULT_CHAT_FRAME:AddMessage("|cFF38BDF8[WoW Forever Fishing]|r " .. tostring(text))
    end
end

local fishingSpellName = GetFishingSpellName()
local isChannelingFishing = false
local awaitingFishLoot = false
local sessionCatches = 0
local bindingsPending = false
local lureRefreshPending = false

local coreFrame = CreateFrame("Frame", "WFFishCoreFrame")
local bindingOwner = CreateFrame("Frame", "WFFishBindingOwner")
local uiBindingOwner = CreateFrame("Frame", "WFFishUiBindingOwner")

-- Secure buttons executed via override keybindings.
-- Syncs click registration to ActionButtonUseKeyDown ("AnyDown" vs "AnyUp") so each
-- keypress fires exactly once on both Classic and modern WoW Forever (1.60.1+) clients.
local castBtn = CreateFrame("Button", "WFFishCastBtn", UIParent, "SecureActionButtonTemplate")
castBtn:SetAttribute("type", "macro")
castBtn:SetAttribute("macrotext", "/cast " .. fishingSpellName)

local lureBtn = CreateFrame("Button", "WFFishLureBtn", UIParent, "SecureActionButtonTemplate")
lureBtn:SetAttribute("type", "macro")
lureBtn:SetAttribute("macrotext", "")

local poleBtn = CreateFrame("Button", "WFFishPoleBtn", UIParent)
local audioBtn = CreateFrame("Button", "WFFishAudioBtn", UIParent)
local lootBtn = CreateFrame("Button", "WFFishLootBtn", UIParent)
local hideBarsBtn = CreateFrame("Button", "WFFishHideBarsBtn", UIParent)

local allActionButtons = { castBtn, lureBtn, poleBtn, audioBtn, lootBtn, hideBarsBtn }

local function SyncClickRegistration()
    if InCombatLockdown() then return end
    local useKeyDown = true
    if GetCVarBool then
        local ok, val = pcall(GetCVarBool, "ActionButtonUseKeyDown")
        if ok and val ~= nil then
            useKeyDown = val
        end
    end
    local clickType = useKeyDown and "AnyDown" or "AnyUp"
    for _, btn in ipairs(allActionButtons) do
        btn:RegisterForClicks(clickType)
    end
end
SyncClickRegistration()

local hudFrame = nil
local hudStatusText = nil
local hudCatchText = nil
local hudAudioTag = nil

local function InitDB()
    if type(WoWForeverFishingDB) ~= "table" then
        WoWForeverFishingDB = {}
    end
    if WoWForeverFishingDB.showHud == nil then
        WoWForeverFishingDB.showHud = false
    end
    if WoWForeverFishingDB.audioBoosted == nil then
        WoWForeverFishingDB.audioBoosted = false
    end
    if WoWForeverFishingDB.savedVolumes == nil then
        WoWForeverFishingDB.savedVolumes = nil
    end
    if WoWForeverFishingDB.savedMainHand == nil then
        WoWForeverFishingDB.savedMainHand = nil
    end
    if WoWForeverFishingDB.savedOffHand == nil then
        WoWForeverFishingDB.savedOffHand = nil
    end
    if WoWForeverFishingDB.hideActionBars == nil then
        WoWForeverFishingDB.hideActionBars = false
    end
end

-- In-game bottom & side action bar frames hidden via alpha=0 (keeps all 1-= & Shift+1-=
-- touch keybinds working, works mid-combat without taint, and leaves Unit Frames, Minimap,
-- Chat, Buffs, Quests, Cast Bar, and Open Bags 100% visible).
local ACTION_BAR_FRAME_NAMES = {
    -- Classic / WoW Forever (1.60.1) bottom bar, gryphons, XP/Rep, bags bar, micro menu & side bars
    "MainMenuBar",
    "MainMenuBarArtFrame",
    "MainMenuBarArtFrameBackground",
    "MainMenuBarOverlayFrame",
    "MainMenuBarLeftEndCap",
    "MainMenuBarRightEndCap",
    "MainMenuExpBar",
    "ReputationWatchBar",
    "ExhaustionTick",
    "MainMenuMaxLevelBar0",
    "MainMenuMaxLevelBar1",
    "MainMenuMaxLevelBar2",
    "MainMenuMaxLevelBar3",
    "MainMenuBarPerformanceBarFrame",
    "MainMenuBarBackpackButton",
    "KeyRingButton",
    "CharacterBag0Slot",
    "CharacterBag1Slot",
    "CharacterBag2Slot",
    "CharacterBag3Slot",
    "ActionBarUpButton",
    "ActionBarDownButton",
    "MainMenuBarPageNumber",
    "BonusActionBarFrame",
    "MultiBarBottomLeft",
    "MultiBarBottomRight",
    "MultiBarRight",
    "MultiBarLeft",
    "VerticalMultiBarsContainer",
    "StanceBarFrame",
    "ShapeshiftBarFrame",
    "PetActionBarFrame",
    "PossessBarFrame",
    "SlidingActionBarTexture0",
    "SlidingActionBarTexture1",
    -- Micro menu buttons (in case detached from MainMenuBar)
    "CharacterMicroButton",
    "SpellbookMicroButton",
    "TalentMicroButton",
    "QuestLogMicroButton",
    "SocialsMicroButton",
    "WorldMapMicroButton",
    "MainMenuMicroButton",
    "HelpMicroButton",
    "LFGMicroButton",
    "CollectionsMicroButton",
    "StoreMicroButton",
    "AchievementMicroButton",
    "GuildMicroButton",
    "EJMicroButton",
    "PVPMicroButton",
    -- Modern Edit Mode fallback names
    "MainActionBar",
    "StatusTrackingBarManager",
    "BagsBar",
    "MicroMenuContainer",
    "MicroButtonAndBagsBar",
    "MultiBar5",
    "MultiBar6",
    "MultiBar7",
    "StanceBar",
    "PetActionBar",
    "PossessActionBar",
    "MainMenuBarVehicleLeaveButton",
}

local ACTION_BAR_BUTTON_PREFIXES = {
    { prefix = "ActionButton", count = 12 },
    { prefix = "MultiBarBottomLeftButton", count = 12 },
    { prefix = "MultiBarBottomRightButton", count = 12 },
    { prefix = "MultiBarRightButton", count = 12 },
    { prefix = "MultiBarLeftButton", count = 12 },
    { prefix = "MultiBar5Button", count = 12 },
    { prefix = "MultiBar6Button", count = 12 },
    { prefix = "MultiBar7Button", count = 12 },
    { prefix = "StanceButton", count = 10 },
    { prefix = "PetActionButton", count = 10 },
}

local hookedAlphaFrames = {}
local savedMouseEnabled = {}
local applyingBarAlpha = false
local mousePassThroughPending = false
local uiBindingsPending = false
local lastHideBarsToggleAt = 0

local function EnsureAlphaGuard(frame)
    if not frame or hookedAlphaFrames[frame] or not hooksecurefunc then
        return
    end
    hookedAlphaFrames[frame] = true
    pcall(hooksecurefunc, frame, "SetAlpha", function(self, alpha)
        if not applyingBarAlpha and WoWForeverFishingDB and WoWForeverFishingDB.hideActionBars and alpha and alpha > 0 then
            applyingBarAlpha = true
            pcall(self.SetAlpha, self, 0)
            applyingBarAlpha = false
        end
    end)
end

local function SetFrameMouseSafe(frame, hide)
    if not frame or not frame.EnableMouse then
        return
    end
    if hide then
        if savedMouseEnabled[frame] == nil and frame.IsMouseEnabled then
            local ok, wasEnabled = pcall(frame.IsMouseEnabled, frame)
            savedMouseEnabled[frame] = ok and wasEnabled or false
        end
        pcall(frame.EnableMouse, frame, false)
    else
        local orig = savedMouseEnabled[frame]
        if orig ~= nil then
            pcall(frame.EnableMouse, frame, orig)
            savedMouseEnabled[frame] = nil
        end
    end
end

local function ApplyActionBarVisibility()
    InitDB()
    local hide = WoWForeverFishingDB.hideActionBars == true
    local targetAlpha = hide and 0 or 1
    local canToggleMouse = not InCombatLockdown()
    if not canToggleMouse then
        mousePassThroughPending = true
    else
        mousePassThroughPending = false
    end

    applyingBarAlpha = true
    for _, name in ipairs(ACTION_BAR_FRAME_NAMES) do
        local frame = _G[name]
        if frame and frame.SetAlpha then
            EnsureAlphaGuard(frame)
            pcall(frame.SetAlpha, frame, targetAlpha)
            if canToggleMouse then
                SetFrameMouseSafe(frame, hide)
            end
        end
    end
    for _, spec in ipairs(ACTION_BAR_BUTTON_PREFIXES) do
        for idx = 1, spec.count do
            local btn = _G[spec.prefix .. tostring(idx)]
            if btn and btn.SetAlpha then
                EnsureAlphaGuard(btn)
                pcall(btn.SetAlpha, btn, targetAlpha)
                if canToggleMouse then
                    SetFrameMouseSafe(btn, hide)
                end
            end
        end
    end
    applyingBarAlpha = false
end

local function ToggleHideActionBars()
    local now = GetTime and GetTime() or 0
    if (now - lastHideBarsToggleAt) < 0.35 then return end
    lastHideBarsToggleAt = now
    InitDB()
    WoWForeverFishingDB.hideActionBars = not WoWForeverFishingDB.hideActionBars
    ApplyActionBarVisibility()
    if WoWForeverFishingDB.hideActionBars then
        PrintMsg("In-game Action Bars |cFF38BDF8HIDDEN|r (touch 1-= spells & Shift+B bags remain active; tap WOW BAR or /wff bars to restore).")
    else
        PrintMsg("In-game Action Bars |cFF34D399SHOWN|r.")
    end
end

local function ApplyUiBindings()
    if InCombatLockdown() then
        uiBindingsPending = true
        return
    end
    uiBindingsPending = false
    ClearOverrideBindings(uiBindingOwner)
    SetOverrideBindingClick(uiBindingOwner, true, "SHIFT-F12", "WFFishHideBarsBtn", "LeftButton")
end

local function IsItemFishingPole(itemID)
    if not itemID or not GetItemInfoInstantCompat then
        return false
    end
    local _, _, _, _, _, classID, subClassID = GetItemInfoInstantCompat(itemID)
    return classID == WEAPON_CLASS_ID and subClassID == FISHING_POLE_SUBCLASS_ID
end

local function IsFishingPoleEquipped()
    local mainHandID = GetInventoryItemID("player", 16)
    return IsItemFishingPole(mainHandID)
end

local function FindFishingPoleInBags()
    if not GetNumSlots or not GetItemID then
        return nil
    end
    for bag = 0, 4 do
        local slots = GetNumSlots(bag) or 0
        for slot = 1, slots do
            local itemID = GetItemID(bag, slot)
            if IsItemFishingPole(itemID) then
                return itemID
            end
        end
    end
    return nil
end

local function FindBestLureInBags()
    if not GetNumSlots or not GetItemID then
        return nil
    end
    local owned = {}
    for bag = 0, 4 do
        local slots = GetNumSlots(bag) or 0
        for slot = 1, slots do
            local itemID = GetItemID(bag, slot)
            if itemID then
                owned[itemID] = true
            end
        end
    end
    for _, lureID in ipairs(KNOWN_LURE_IDS) do
        if owned[lureID] then
            return lureID
        end
    end
    return nil
end

local function RefreshLureMacro()
    if InCombatLockdown() then
        lureRefreshPending = true
        return
    end
    lureRefreshPending = false
    local lureID = FindBestLureInBags()
    if lureID then
        lureBtn:SetAttribute("macrotext", "/use item:" .. lureID .. "\n/use 16")
    else
        lureBtn:SetAttribute("macrotext", "/run if DEFAULT_CHAT_FRAME then DEFAULT_CHAT_FRAME:AddMessage('|cFF38BDF8[WoW Forever Fishing]|r No fishing lures found in your bags.') end")
    end
end

local function ApplySoftTargetFishingCVars()
    SafeSetCVar("SoftTargetInteract", "3")
    SafeSetCVar("SoftTargetInteractArc", "2")
    SafeSetCVar("SoftTargetInteractRange", "45")
    SafeSetCVar("SoftTargetIconInteract", "1")
    SafeSetCVar("SoftTargetIconGameObject", "1")
    SafeSetCVar("SoftTargetWithLocked", "2")
end

local function RestoreAudioVolumes(silent)
    InitDB()
    local saved = WoWForeverFishingDB.savedVolumes
    if type(saved) == "table" then
        if saved.sfx then SafeSetCVar("Sound_SFXVolume", saved.sfx) end
        if saved.music then SafeSetCVar("Sound_MusicVolume", saved.music) end
        if saved.ambience then SafeSetCVar("Sound_AmbienceVolume", saved.ambience) end
        if saved.master then SafeSetCVar("Sound_MasterVolume", saved.master) end
    end
    WoWForeverFishingDB.audioBoosted = false
    WoWForeverFishingDB.savedVolumes = nil
    if not silent then
        PrintMsg("Splash Audio Boost |cFF94A3B8OFF|r (volumes restored).")
    end
end

local lastAudioToggleAt = 0
local lastPoleSwapAt = 0
local lastLootToggleAt = 0

local function ToggleAudioBoost()
    local now = GetTime and GetTime() or 0
    if (now - lastAudioToggleAt) < 0.35 then return end
    lastAudioToggleAt = now
    InitDB()
    if WoWForeverFishingDB.audioBoosted then
        RestoreAudioVolumes(false)
    else
        WoWForeverFishingDB.savedVolumes = {
            sfx = SafeGetCVar("Sound_SFXVolume") or "0.8",
            music = SafeGetCVar("Sound_MusicVolume") or "0.4",
            ambience = SafeGetCVar("Sound_AmbienceVolume") or "0.4",
            master = SafeGetCVar("Sound_MasterVolume") or "0.8",
        }
        SafeSetCVar("Sound_MasterVolume", "1.0")
        SafeSetCVar("Sound_SFXVolume", "1.0")
        SafeSetCVar("Sound_MusicVolume", "0.08")
        SafeSetCVar("Sound_AmbienceVolume", "0.10")
        WoWForeverFishingDB.audioBoosted = true
        PrintMsg("Splash Audio Boost |cFF34D399ON|r — SFX 100%, Music & Ambience lowered.")
    end
    if hudAudioTag then
        hudAudioTag:SetText(WoWForeverFishingDB.audioBoosted and "|cFF34D399SFX+|r" or "|cFF94A3B8SFX|r")
    end
end

local function SwapFishingPole()
    local now = GetTime and GetTime() or 0
    if (now - lastPoleSwapAt) < 0.35 then return end
    lastPoleSwapAt = now
    if InCombatLockdown() then
        PrintMsg("Cannot swap fishing pole while in combat.")
        return
    end
    InitDB()
    if IsFishingPoleEquipped() then
        local mh = WoWForeverFishingDB.savedMainHand
        local oh = WoWForeverFishingDB.savedOffHand
        if mh and EquipItemByNameCompat then
            EquipItemByNameCompat(mh, 16)
            if oh then
                EquipItemByNameCompat(oh, 17)
            end
            PrintMsg("Re-equipped your combat weapons.")
        else
            PrintMsg("Fishing pole equipped (no previous combat weapon saved yet).")
        end
    else
        local poleID = FindFishingPoleInBags()
        if not poleID then
            PrintMsg("No fishing pole found in your bags.")
            return
        end
        WoWForeverFishingDB.savedMainHand = GetInventoryItemID("player", 16)
        WoWForeverFishingDB.savedOffHand = GetInventoryItemID("player", 17)
        if EquipItemByNameCompat then
            EquipItemByNameCompat(poleID, 16)
            PrintMsg("Equipped fishing pole! Tap Pole again to swap back to combat weapons.")
        end
    end
end

local function ToggleAutoLoot()
    local now = GetTime and GetTime() or 0
    if (now - lastLootToggleAt) < 0.35 then return end
    lastLootToggleAt = now
    local cur = SafeGetCVar("autoLootDefault")
    local nextVal = (cur == "1") and "0" or "1"
    SafeSetCVar("autoLootDefault", nextVal)
    PrintMsg("Auto-Loot " .. (nextVal == "1" and "|cFF34D399ON|r" or "|cFFF87171OFF|r"))
end

local function UpdateHudDisplay()
    if not hudFrame then return end
    if InCombatLockdown() or not (WoWForeverFishingDB and WoWForeverFishingDB.showHud) then
        hudFrame:Hide()
        return
    end
    hudFrame:Show()
    if hudStatusText then
        if isChannelingFishing then
            hudStatusText:SetText("|cFF38BDF8LINE OUT — TAP REEL (F9) ON SPLASH!|r")
        else
            hudStatusText:SetText("|cFFE2C08DREADY — TAP CAST (F9)|r")
        end
    end
    if hudCatchText then
        hudCatchText:SetText("Catches: |cFFFFFFFF" .. tostring(sessionCatches) .. "|r")
    end
    if hudAudioTag then
        hudAudioTag:SetText((WoWForeverFishingDB and WoWForeverFishingDB.audioBoosted) and "|cFF34D399SFX+|r" or "|cFF94A3B8SFX|r")
    end
end

local function ApplyFishingBindings(channelingNow)
    if InCombatLockdown() then
        bindingsPending = true
        return
    end
    bindingsPending = false
    ClearOverrideBindings(bindingOwner)
    if channelingNow then
        -- While line is in the water, F9 interacts with the soft-targeted bobber!
        SetOverrideBinding(bindingOwner, true, "F9", "INTERACTTARGET")
    else
        SetOverrideBindingClick(bindingOwner, true, "F9", "WFFishCastBtn", "LeftButton")
    end
    SetOverrideBindingClick(bindingOwner, true, "F10", "WFFishCastBtn", "LeftButton")
    SetOverrideBinding(bindingOwner, true, "F11", "INTERACTTARGET")
    SetOverrideBindingClick(bindingOwner, true, "F12", "WFFishAudioBtn", "LeftButton")
    SetOverrideBindingClick(bindingOwner, true, "SHIFT-F9", "WFFishLureBtn", "LeftButton")
    SetOverrideBindingClick(bindingOwner, true, "SHIFT-F10", "WFFishPoleBtn", "LeftButton")
    SetOverrideBindingClick(bindingOwner, true, "SHIFT-F11", "WFFishLootBtn", "LeftButton")
end

local function CreateMiniHud()
    if hudFrame then return end
    local ok, frame = pcall(CreateFrame, "Frame", "WFFishMiniHud", UIParent, "BackdropTemplate")
    hudFrame = (ok and frame) or CreateFrame("Frame", "WFFishMiniHud", UIParent)
    hudFrame:SetSize(270, 56)
    hudFrame:SetPoint("TOP", UIParent, "TOP", 0, -28)
    hudFrame:SetMovable(true)
    hudFrame:EnableMouse(true)
    hudFrame:RegisterForDrag("LeftButton")
    hudFrame:SetScript("OnDragStart", hudFrame.StartMoving)
    hudFrame:SetScript("OnDragStop", hudFrame.StopMovingOrSizing)
    if hudFrame.SetBackdrop then
        hudFrame:SetBackdrop({
            bgFile = "Interface\\Tooltips\\UI-Tooltip-Background",
            edgeFile = "Interface\\Tooltips\\UI-Tooltip-Border",
            tile = true, tileSize = 16, edgeSize = 12,
            insets = { left = 3, right = 3, top = 3, bottom = 3 },
        })
        hudFrame:SetBackdropColor(0.05, 0.09, 0.16, 0.88)
        hudFrame:SetBackdropBorderColor(0.82, 0.68, 0.38, 0.85)
    end

    hudStatusText = hudFrame:CreateFontString(nil, "OVERLAY", "GameFontNormalSmall")
    hudStatusText:SetPoint("TOPLEFT", hudFrame, "TOPLEFT", 10, -8)
    hudStatusText:SetText("|cFFE2C08DREADY — TAP CAST (F9)|r")

    hudCatchText = hudFrame:CreateFontString(nil, "OVERLAY", "GameFontHighlightSmall")
    hudCatchText:SetPoint("BOTTOMLEFT", hudFrame, "BOTTOMLEFT", 10, 9)
    hudCatchText:SetText("Catches: 0")

    hudAudioTag = hudFrame:CreateFontString(nil, "OVERLAY", "GameFontHighlightSmall")
    hudAudioTag:SetPoint("BOTTOMRIGHT", hudFrame, "BOTTOMRIGHT", -10, 9)
    hudAudioTag:SetText("|cFF94A3B8SFX|r")

    hudFrame:Hide()
end

poleBtn:SetScript("OnClick", SwapFishingPole)
audioBtn:SetScript("OnClick", ToggleAudioBoost)
lootBtn:SetScript("OnClick", ToggleAutoLoot)
hideBarsBtn:SetScript("OnClick", ToggleHideActionBars)

local function IsPlayerChannelingFishing()
    local name = UnitChannelInfo("player")
    if not name then return false end
    return name == fishingSpellName
end

coreFrame:RegisterEvent("PLAYER_LOGIN")
coreFrame:RegisterEvent("PLAYER_ENTERING_WORLD")
coreFrame:RegisterEvent("PLAYER_LOGOUT")
coreFrame:RegisterEvent("PLAYER_REGEN_DISABLED")
coreFrame:RegisterEvent("PLAYER_REGEN_ENABLED")
coreFrame:RegisterEvent("UNIT_SPELLCAST_CHANNEL_START")
coreFrame:RegisterEvent("UNIT_SPELLCAST_CHANNEL_STOP")
coreFrame:RegisterEvent("BAG_UPDATE_DELAYED")
coreFrame:RegisterEvent("LOOT_READY")
coreFrame:RegisterEvent("LOOT_OPENED")
coreFrame:RegisterEvent("CVAR_UPDATE")
coreFrame:RegisterEvent("UPDATE_SHAPESHIFT_FORM")
coreFrame:RegisterEvent("UPDATE_BONUS_ACTIONBAR")
coreFrame:RegisterEvent("ACTIONBAR_PAGE_CHANGED")
coreFrame:RegisterEvent("PET_BAR_UPDATE")

coreFrame:SetScript("OnEvent", function(_, event, arg1)
    if event == "PLAYER_LOGIN" then
        InitDB()
        fishingSpellName = GetFishingSpellName()
        SyncClickRegistration()
        if not InCombatLockdown() then
            castBtn:SetAttribute("type", "macro")
            castBtn:SetAttribute("macrotext", "/cast " .. fishingSpellName)
        end
        ApplySoftTargetFishingCVars()
        RefreshLureMacro()
        ApplyFishingBindings(false)
        ApplyUiBindings()
        ApplyActionBarVisibility()
        CreateMiniHud()
        UpdateHudDisplay()
        PrintMsg("Loaded! Press |cFFE2C08DF9|r (Cast/Reel), |cFFE2C08DShift+F9|r (Lure), |cFFE2C08DShift+F10|r (Pole), |cFFE2C08DF12|r (Splash SFX), |cFFE2C08DShift+F12|r (Hide/Show WoW Bars). Type |cFFE2C08D/wff|r for options.")
    elseif event == "PLAYER_ENTERING_WORLD" then
        ApplyUiBindings()
        if WoWForeverFishingDB and WoWForeverFishingDB.hideActionBars then
            ApplyActionBarVisibility()
        end
    elseif event == "UPDATE_SHAPESHIFT_FORM" or event == "UPDATE_BONUS_ACTIONBAR" or event == "ACTIONBAR_PAGE_CHANGED" or event == "PET_BAR_UPDATE" then
        if WoWForeverFishingDB and WoWForeverFishingDB.hideActionBars then
            ApplyActionBarVisibility()
        end
    elseif event == "CVAR_UPDATE" and arg1 == "ActionButtonUseKeyDown" then
        SyncClickRegistration()
    elseif event == "PLAYER_LOGOUT" then
        if WoWForeverFishingDB and WoWForeverFishingDB.audioBoosted then
            RestoreAudioVolumes(true)
        end
    elseif event == "PLAYER_REGEN_DISABLED" then
        isChannelingFishing = false
        awaitingFishLoot = false
        if not InCombatLockdown() then
            ClearOverrideBindings(bindingOwner)
        end
        UpdateHudDisplay()
    elseif event == "PLAYER_REGEN_ENABLED" then
        if lureRefreshPending then
            RefreshLureMacro()
        end
        if uiBindingsPending then
            ApplyUiBindings()
        end
        if mousePassThroughPending then
            ApplyActionBarVisibility()
        end
        ApplyFishingBindings(IsPlayerChannelingFishing())
        UpdateHudDisplay()
    elseif event == "BAG_UPDATE_DELAYED" then
        RefreshLureMacro()
    elseif event == "UNIT_SPELLCAST_CHANNEL_START" and arg1 == "player" then
        if IsPlayerChannelingFishing() then
            isChannelingFishing = true
            awaitingFishLoot = true
            ApplySoftTargetFishingCVars()
            ApplyFishingBindings(true)
            UpdateHudDisplay()
        end
    elseif event == "UNIT_SPELLCAST_CHANNEL_STOP" and arg1 == "player" then
        if isChannelingFishing then
            isChannelingFishing = false
            ApplyFishingBindings(false)
            UpdateHudDisplay()
        end
    elseif (event == "LOOT_READY" or event == "LOOT_OPENED") and awaitingFishLoot then
        awaitingFishLoot = false
        sessionCatches = sessionCatches + 1
        UpdateHudDisplay()
    end
end)

SLASH_WOWFOREVERFISHING1 = "/wff"
SLASH_WOWFOREVERFISHING2 = "/wffish"
SlashCmdList["WOWFOREVERFISHING"] = function(msg)
    InitDB()
    local cmd = string.lower((msg or ""):match("^%s*(.-)%s*$"))
    if cmd == "hud" then
        WoWForeverFishingDB.showHud = not WoWForeverFishingDB.showHud
        UpdateHudDisplay()
        PrintMsg("Mini Fishing HUD " .. (WoWForeverFishingDB.showHud and "|cFF34D399ON|r" or "|cFF94A3B8OFF|r"))
    elseif cmd == "audio" or cmd == "sfx" then
        ToggleAudioBoost()
    elseif cmd == "pole" then
        SwapFishingPole()
    elseif cmd == "loot" then
        ToggleAutoLoot()
    elseif cmd == "bars" or cmd == "bar" or cmd == "hidebars" or cmd == "actionbar" then
        ToggleHideActionBars()
    elseif cmd == "reset" then
        sessionCatches = 0
        UpdateHudDisplay()
        PrintMsg("Session catch counter reset to 0.")
    else
        PrintMsg("Commands: /wff bars | /wff hud | /wff audio | /wff pole | /wff loot | /wff reset")
        PrintMsg("Hotkeys: F9=Cast/Reel, F10=Cast, F11=Reel, F12=Splash SFX, Shift+F9=Best Lure, Shift+F10=Swap Pole, Shift+F11=Auto-Loot, Shift+F12=Hide/Show WoW Action Bars")
    end
end
