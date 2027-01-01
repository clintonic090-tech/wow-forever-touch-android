# WoW Forever Touch — Universal Android Edition

Play **World of Warcraft: Forever** natively on **Snapdragon 8-series Android phones, tablets, and foldables** — with **no PC streaming**, and your choice of **Touchscreen Spell Deck**, **Controller / Gamepad**, **External Keyboard & Mouse**, or **Hybrid** controls.

This app runs Blizzard's own **Windows ARM64** client directly on your phone's ARM CPU using **Proton 11 ARM64EC**, **DXVK 2.4.1**, and patched **Mesa Turnip Vulkan drivers** (bundling both Adreno 740/750 and Turnip v32 for Snapdragon 8 Elite / Adreno 8xx), paired with a built-in **Universal Multi-Touch MMO Spell Deck**.

> **Unofficial free & open-source community project (GPL-3.0).** Not affiliated with or endorsed by Blizzard Entertainment. Requires your own Battle.net account with WoW Forever access. This repository contains **zero** Blizzard game files.

---

## Screenshots

<table>
  <tr>
    <td align="center" width="68%">
      <img src="screenshots/mobile-arc-clean-hud.jpg" alt="Mobile Arc Combat UI with 204 Custom Spell Icons, Independent CAM Pad, and Hidden In-Game WoW Action Bars" width="100%" /><br/>
      <b>Mobile Arc Combat UI + Clean Hidden WoW Bars (v2.4.8-touch12)</b><br/>
      <sub>229 hand-crafted custom spell icons, collapsed mini HUD pill, independent resizable CAM pad, and 1-tap hidden in-game WoW action bars</sub>
    </td>
    <td align="center" width="32%">
      <img src="screenshots/vertical-fishing-mode.jpg" alt="One-Handed Vertical Portrait Fishing Mode in Booty Bay" width="230" /><br/>
      <b>One-Handed Vertical Fishing</b><br/>
      <sub>Portrait Split with 16:9 top display, quick utilities, and full-width bottom thumb Cast/Reel ring</sub>
    </td>
  </tr>
  <tr>
    <td align="center" width="68%">
      <img src="screenshots/class-spec-picker.jpg" alt="WoW Forever Class and Specialization Rotation Picker" width="100%" /><br/>
      <b>28 WoW Forever Class &amp; Spec Rotation Presets</b><br/>
      <sub>1-tap rotation bars for all 9 classes &amp; 28 specializations with role tags, rotation summaries, and live icon previews</sub>
    </td>
    <td align="center" width="32%">
      <img src="screenshots/landscape-combat-overlay.jpg" alt="Classic 4x3 Grid Landscape MMO Overlay Mode running at 61 FPS on Android" width="100%" /><br/>
      <b>Classic 4×3 Grid Mode (61 FPS)</b><br/>
      <sub>Prefer a traditional 4×3 box layout? Switch between <code>STYLE: ARC</code> and <code>STYLE: GRID</code> anytime</sub>
    </td>
  </tr>
</table>

---

## Features

### Play Your Way — 4 Built-In Control Modes
Pick your style right on the launcher (`Controls:` menu) — the app automatically configures WoW's `Config.wtf`, mouse pointer capture, and screen layout for you:
- **Touchscreen (Spell Deck)** *(default)*: Forces PC mode (`GamePadEnable "0"`), visible mouse cursor, direct tap-to-click (`TAP`) or trackpad (`PAD`) toggle, long-press right-click, and the full customizable multi-touch MMO spell deck — no controller needed.
- **Controller (Gamepad)**: Automatically enables WoW's native controller UI (`GamePadEnable "1"`, `InputDeviceInterfaceStyle "1"`) in clean fullscreen for **Backbone, GameSir, Razer Kishi, Xbox, and PlayStation** controllers.
- **Keyboard & Mouse**: Clean fullscreen PC mode (`GamePadEnable "0"`) with automatic USB-C / Bluetooth mouse pointer capture, hardware keyboard passthrough, and zero on-screen clutter (great for phone stands, tablets, or Samsung DeX / external monitors).
- **Controller + Touch Helper (Hybrid)**: Keeps native WoW gamepad support enabled (`GamePadEnable "1"`) while giving you an optional toggleable touch spell deck for extra keybinds, bags, chat, and direct menu taps.

### Easy One-Thumb & Vertical Portrait Fishing Mode + Built-In `WoWForeverFishing` Addon
Walk up to any river or lake and tap **`FISH`** on the control bar (or pick **`Fishing: Vertical`** / **`Fishing: Fish Mode`** on the launcher) — no PC, no extra addon zip, and **100% Blizzard-legal** (zero botting; uses WoW's native Soft-Target Interact + standard Lua `SecureActionButtonTemplate` hotkeys):
- **Dedicated One-Handed Vertical Fishing Mode (`VERT LOCK`):** Tap **`VERT`** on the fishing bar (or choose **`Fishing: Launch in Vertical Fishing (1-Hand Portrait)`** on the launcher) to immediately rotate & lock your phone vertically in Portrait — even if Android Auto-Rotate is off or you tilt your phone while relaxing on the couch! The top half displays crisp 16:9 WoW cleanly below the camera cutout (with 1-tap `ZOOM 2.5×/3.5×` for the bobber), while the bottom half features a compact utility strip, square step/camera controls, and a **giant full-width bottom thumb pad** so you can cast and reel one-handed without ever looking down.
- **Auto-Installed `WoWForeverFishing` Lua Addon:** Automatically synced into `_forever_/Interface/AddOns/WoWForeverFishing/` (toggleable on the launcher or in Deck Settings).
- **Giant One-Button `CAST LINE` / `REEL IN!` Orb (`F9`):** Tap once to cast your line with a 30-second countdown ring synced to WoW's in-game Fishing cast bar; when you hear or see the splash, tap the exact same giant button to reel in & auto-loot without ever trying to aim at a tiny bobber on your phone screen!
- **One-Tap Fishing Utilities:**
  - **`LURE` (`Shift+F9`)** — automatically scans your bags and applies your highest-skill fishing lure to your fishing pole.
  - **`POLE` (`Shift+F10`)** — equips your fishing pole from bags and remembers your combat weapons so tapping again swaps them right back on.
  - **`SPLASH SFX` (`F12`)** — boosts SFX to 100% and lowers Music/Ambience so the splash is crystal clear on phone speakers (restores exact volumes when toggled off or on logout).
  - **`LOOT` (`Shift+F11`)**, **`RECAST` (`F10`)**, **`REEL` (`F11`)**, **`BAGS` (`Shift+B` — All Bags)**, compact step/camera controls, and a crimson **`COMBAT`** button to snap straight back to your 36-spell combat deck in one tap if a mob attacks.
  - Also supports `/wff` in chat (including `/wff hud` for a movable in-game catch counter HUD).

### Adaptive Touch Controls for Every Android Phone
- **Portrait Split Mode (Standard Phones & Foldables):**
  - Top display renders crisp widescreen WoW cleanly **below your phone's camera punch-hole cutout** (`16:9` exact fit on tall 20:9/21:9 phones, or `50/50` on foldables/tablets).
  - Bottom half becomes a dedicated **Multi-Touch Spell & Movement Deck** — no fingers blocking the game!
- **Landscape MMO Overlay Mode (Standard Slabphones Turned Sideways):**
  - **Mobile Arc Combat UI (Default for Slabphones):** Inspired by native mobile ARPGs/MOBAs — zero bulky rectangular walls! Anchors a **giant circular Primary Attack medallion (`Slot 1`)** right under your right thumb, framed by **4 Inner Core-Rotation medallions (`2–5`)** and **7 Outer Cooldown medallions (`6–=`)**, paired with an **open floating circular Left Thumbstick** (`TAB`, `AUTO`, `Q/E`, circular `JUMP`, and `ENT` satellites) that keeps chat and game terrain wide open. Prefer a traditional 4×3 box? Switch between **`STYLE: ARC`** and **`STYLE: GRID`** in 1 tap anytime!
  - **Collapsible Mini Top Bar:** Tap **`‹`** on the top bar to collapse it into a tiny `[CLASS ▸] [BAGS] [FISH] [☰]` pill clear of the FPS HUD, buffs, and minimap.
  - **Live Move & Resize Overlay (`LAYOUT` Mode) — Fully Independent ARC & CAM:** Tap the 4-way Move/Resize icon on the top bar (or open Deck Settings) to **drag any control cluster anywhere on screen** and **independently resize** the **Mobile Arc / Spell Deck (`60%–125%`)**, **Camera Pad (`55%–135%` — completely detached from ARC/Spells!)**, **Move Stick (`60%–125%`)**, **Top Control Bar (`75%–115%`)**, **Fishing Overlay (`65%–125%`)**, and opacity (`25%–98%`), or switch 1-tap presets (**Bag Clear**, **Compact**, **Classic**, **Large**) and toggle the Camera Pad on/off.
  - **1-Tap Hide In-Game WoW Action Bars (`WOW BAR` / `Shift+F12`):** Tap **`WOW BAR`** on the top bar (or type `/wff bars` in chat) to hide WoW's entire bottom and side action bar area for a super-clean mobile viewport — while keeping Player/Target health frames, Minimap, Chat, Buffs, Quest Tracker, Cast Bar, open Bags (`Shift+B`), and all `1–=` / `Shift+1–=` touch keybinds 100% active (even mid-combat!).
  - **Bag-Safe UX:** Defaults to **Bag Clear** lift so WoW's bottom-right Bag Bar & Micro Menu stay visible underneath, PLUS a 1-tap **`BAGS`** button (and Spell Deck tuck handle) that opens **all your bags (`Shift+B`)** and slides the right-side Spell Deck out of the way so open bag panels are 100% unobstructed and tappable!
- **Foldable Flex Mode Support:**
  - Automatically detects horizontal hardware hinges (`androidx.window` `FoldingFeature`) on foldables like the Samsung Galaxy Z Fold series, Pixel Fold, and OnePlus Open so controls never sit on the crease.
- **Zero Controller Required & Hardware Screen Zoom:**
  - Automatically configures WoW into **PC Mouse & Keyboard Mode** (`GamePadEnable "0"`, `InputDeviceInterfaceStyle "0"`, `HardwareCursor "0"`) with a visible mouse cursor, direct tap-to-click (`TAP`) or trackpad glide (`PAD`) toggle, **1-tap `ZOOM` (`1× → 2.5× → 3.5×`) Vulkan hardware magnifier** for reading login dialogs, CAPTCHAs, quest text, or tiny UI elements right above the keyboard, long-press right-click, and a quick `ENT` button for menus.
- **WoW Forever Class & Spec Rotation Bars (28 Specs + 229 Custom Spell Icons):**
  - Audited against **World of Warcraft: Forever (`1.60.1`)** Wowhead class & spec guides across all **9 classes and 28 specialization presets** (e.g. Rogue *Combat / Assassination / Subtlety*, Warrior *Arms / Fury / Protection*, Mage *Frost / Fire / Arcane*, Paladin *Retribution / Protection / Holy*, Hunter *Beast Mastery / Marksmanship / Survival*, Priest *Shadow / Holy / Discipline*, Shaman *Enhancement / Elemental / Restoration*, Warlock *Affliction / Destruction / Demonology*, Druid *Feral Cat / Feral Bear / Balance / Restoration*, plus `Bar 1-=`).
  - **Rotation-Ordered Action Bars (Bar 1 + Bar 2 `Shift+1–=` + Utility):** Picking your class & spec instantly populates Bar 1 with your real WoW Forever rotation ordered for Mobile Arc ergonomics (primary filler on the giant Hero medallion, core spenders & procs on the inner arc, interrupts/defensives on the outer arc) — including authentic WoW Forever abilities like *Shank*, *Mutilate* (Assassination), *Death Mark* (Subtlety), *Victory Rush*, *Slam*, *Arcane Blast*, *Arcane Wrath*, *Frostfire Bolt*, *Ice Lance*, *Holy Strike*, *Seal of Fury*, *Light's Vigil*, *Summon Hawk*, *Sniper Shot*, *Penance*, *Prayer of Mending*, *Devouring Plague*, *Stormstrike*, *Rage of the Farseer*, *Riptide*, *Call of the Elements*, *Wrack*, *Incinerate*, *Shifting Power*, *Primal Bite* (Bear), *Lacerate*, and *Wild Growth*.
  - **229 Hand-Crafted Custom Vector Spell Icons + Searchable Spellbook Editor:** Every ability has its own distinct custom-painted icon! Tap the **Edit** pencil on the bar, tap any spell medallion, and search your full WoW Forever class spellbook (or all 9 classes & 229 icons) to match any keybind (`1`–`=`, `Q/E/R/F`, `F1`–`F12`, `Shift`/`Ctrl`/`Alt`) in 1 tap.
  - **Simultaneous Multi-Touch**: Run with your left thumb on the 8-way virtual joystick (`W/S` + `Q/E` strafe or `A/D` turn) while casting spells and rotating the camera with your right thumb.
  - **Direct Blizzard CDN Installer & Updater**: Download the ARM64 client directly over Wi-Fi or point the app to an existing PC/Mac `WoW Forever` folder (`.build.info` + `Data/`).

---

## Supported Devices

| Device Class | Chipset / GPU | Notes |
| :--- | :--- | :--- |
| Samsung Galaxy S25 / Z Fold 7 / OnePlus 13 / RedMagic 10-11 / Odin Portal | Snapdragon 8 Elite (Adreno 830/840) | Supported via bundled Turnip v32 driver + Samsung UBWC tuning |
| Samsung Galaxy S24 Ultra / Z Fold 6 / OnePlus 12 / Legion Y700 Gen 3 | Snapdragon 8 Gen 3 (Adreno 750) | Defaults to 900p |
| Samsung Galaxy S23 / Z Fold 5 / AYN Odin 2 / Thor / Retroid Pocket 6 | Snapdragon 8 Gen 2 (Adreno 740) | Defaults to 1080p |
| Poco F7 / Snapdragon 8s Gen 4 / 8 Gen 5 phones | Adreno 825 / 829 | Supported via bundled Adreno 8xx driver |

**Requirements:**
- Snapdragon 8-series Android device (Adreno 740, 750, or 8xx; non-Adreno GPUs like MediaTek/Exynos/Tensor/Mali are not supported by Turnip)
- Android 10 or newer (64-bit `arm64-v8a`)
- ~60 GB free storage for WoW game data (internal storage or SD card) + ~4 GB internal storage for the app & Proton prefix

---

## Quick Start

1. Download **`WoW-Forever-Touch.apk`** from the [Releases](../../releases) page and install it on your phone.
2. Open **WoW Forever Touch** and grant **All files access** when prompted.
3. Tap **Download & Install** (downloads ~250 MB client + indexes from Blizzard's CDN; world data streams as you play) or **Locate Existing Files** if you copied `.build.info` and `Data/` from a PC/Mac.
4. Pick your **Controls** mode (`Touch`, `Controller`, `KB & Mouse`, or `Hybrid`). For Touch/Hybrid, pick your **Layout** (`AUTO`, `SPLIT`, `OVERLAY`, or `CLEAN`), pick your **Class** (or `Bar 1-=`), and optionally tap **Customize Spell Deck** to preview and tune your buttons before launching.
5. Configure **Password login** or **Browser login**, then tap **PLAY WORLD OF WARCRAFT**.

### Switching from ConsolePort / Controller Setups
If you previously played with the **ConsolePort** addon installed, tap **AddOns** on the Character Select screen and uncheck **ConsolePort** so WoW's clean PC `1–=` action bars appear and match your touch spell deck.

---

## Building From Source

Requirements: **JDK 17 or 21** and the **Android SDK** (`platforms;android-36`, `build-tools;35.0.0` or `36.x`).

### macOS / Linux
```bash
tools/fetch_components.sh            # Downloads & SHA-256 verifies Proton, DXVK & Turnip (~130 MB)
./gradlew assembleModernRelease      # Output: app/build/outputs/apk/modern/release/app-modern-release.apk
./gradlew testModernDebugUnitTest
```

### Windows (PowerShell)
```powershell
.\tools\fetch_components.ps1         # Downloads & SHA-256 verifies Proton, DXVK & Turnip (~130 MB)
.\gradlew.bat assembleModernRelease  # Output: app\build\outputs\apk\modern\release\app-modern-release.apk
```

Release builds automatically sign with `app/keystores/keystore.properties` if present, or fall back to the local debug key. Pushing a `v*` tag (or running the **Build Universal APK** workflow in GitHub Actions) builds and publishes `WoW-Forever-Touch.apk` automatically.

---

## Credits & License

Built on [**jaredgei/wow-forever-android**](https://github.com/jaredgei/wow-forever-android) (GPL-3.0), which builds on:
- [**GameNative**](https://github.com/utkarshdalal/GameNative), [**Pluvia**](https://github.com/oxters168/Pluvia), [**Winlator**](https://github.com/brunodev85/winlator), and [**Bionic Vulkan wrapper**](https://github.com/leegao/bionic-vulkan-wrapper)
- **Proton 11 ARM64EC** ([The412Banner/proton-wine](https://github.com/The412Banner/proton-wine)), **DXVK 2.4.1 aarch64** ([doitsujin/dxvk](https://github.com/doitsujin/dxvk)), and **Mesa Turnip** (Adreno 740/750 & [arusiasotto/wow-forever-a840](https://github.com/arusiasotto/wow-forever-a840) Turnip v32 for Adreno 8xx)
- [**Wine**](https://www.winehq.org/), [**Mesa**](https://mesa3d.org/), [**FEX-Emu**](https://github.com/FEX-Emu/FEX), [**box64**](https://github.com/ptitSeb/box64), and [**PulseAudio**](https://www.freedesktop.org/wiki/Software/PulseAudio/)

Licensed under **GNU General Public License v3.0 (GPL-3.0)** — see [`LICENSE`](LICENSE) and [`THIRD_PARTY_NOTICES`](THIRD_PARTY_NOTICES).
