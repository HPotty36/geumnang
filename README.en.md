<div align="center">

<picture>
  <source media="(prefers-color-scheme: dark)" srcset=".github/assets/banner-en-dark.png">
  <source media="(prefers-color-scheme: light)" srcset=".github/assets/banner-en-light.png">
  <img alt="Geumnang — Zhuge Liang's silk pouches for hard days" src=".github/assets/banner-en-light.png" width="100%">
</picture>

<br>

**An offline Android companion inspired by Zhuge Liang's sealed silk pouches (錦囊妙計)**<br>
Untie a situational silk pouch when life gets overwhelming to reveal a grounded tactic and one concrete next step — or seal advice in advance for your future self.

[![Android](https://img.shields.io/badge/Android-8.0%2B-2B3E34?style=flat-square&logo=android&logoColor=white)](#build--install)
[![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-233443?style=flat-square&logo=kotlin&logoColor=white)](#build--install)
[![Tactics](https://img.shields.io/badge/tactics-30%20slips%20%C2%B7%205%20pouches-A42B24?style=flat-square)](#features)
[![Offline](https://img.shields.io/badge/storage-offline%20local-6B4F34?style=flat-square)](#features)
[![Korean UI](https://img.shields.io/badge/UI-Korean-282725?style=flat-square)](README.md)

[Features](#features) · [Design](DESIGN.md) · [Build & Install](#build--install) · [한국어](README.md)

</div>

<br>

![Pouches · Unseal · Strategy Slip · Drawer](.github/assets/gallery-en.png)

![Night sumi-ink mode: Pouches · Unseal · Strategy Slip · Tie a Pouch](.github/assets/gallery-dark-en.png)

## Features

- **5 Curated Crisis Pouches (30 Tactics)** — Dyed in traditional Korean natural silk colors (Indigo, Pine, Ochre, Plum, Charcoal) for moments of failure, interpersonal conflict, decision paralysis, self-doubt, and 2 AM insomnia. Slips cycle without repeats until every tactic in a pouch has been read.
- **Tactile Unsealing Ritual** — Press and hold or pull down the silk drawstring cord to progressively untie the knot with layered haptics as the folded Hanji slip emerges.
- **Strategy Slip & 1-Minute Action** — Each unfolded letterpress slip pairs a concise aphorism and calm perspective with one immediately checkable physical step and an inline reflection memo.
- **Self-Sealed Future Pouches** — Write calm counsel for a specific future crisis, pick a silk dye, and tie it shut. The contents remain hidden behind the seal until you untie it when needed, and can be re-sealed afterward.
- **Quiet Drawer Timeline** — Chronological archive of every opened slip and memo with All / Bookmarked / Personal filters, stored locally on-device as JSON with zero network calls or accounts.
- **Day Hanji & Night Sumi Themes** — Unbleached paper (`#F4F2EC`) for daytime reading and low-glare charcoal (`#141413`) for late-night use.

## Build & Install

Requires Android Studio (JDK 17+) and Android SDK. Runs on Android 8.0 (API 26) and higher.

```bash
git clone https://github.com/HPotty36/geumnang.git
cd geumnang
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Notes

Personal project — completely offline, no telemetry, and no external servers. Bundled fonts are [Gowun Batang (OFL)](https://github.com/google/fonts/tree/main/ofl/gowunbatang) and [Pretendard (OFL)](https://github.com/orioncactus/pretendard). The in-app UI and curated tactics are written in Korean.
