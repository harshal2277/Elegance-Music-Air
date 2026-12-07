# Elegance Air (Alpha 1)

An ultra-lightweight, zero-lag Android music client (`com.elegance.music.air`, Kotlin + Jetpack Compose) built specifically for low-end 7-year-old hardware (Samsung Galaxy J6 baseline, 2–3 GB RAM, `armeabi-v7a` / `arm64-v8a`).

> **Looking for the full-featured flagship app?**  
> See **[Elegance Music (Main — Alpha v1.3.0)](https://github.com/harshal2277/Elegance-Music)** for the Apple-inspired glass UI, onboarding tour, Top Charts, category favorites, and animated synced lyrics.
>
> **Elegance Air** is a separate, stripped-down companion edition that installs **side-by-side** with the main Elegance app (`com.elegance.music.air` vs `com.elegance.music`).

## What Is Stripped Down in Elegance Air
- **Distinct Matte Charcoal & Paper Aesthetic:** Opaque matte charcoal (`#121417`) / bone-paper (`#F4F4F0`) palette, squared `3dp`–`4dp` corners, flat edge-to-edge 3-tab bottom bar (`Home` | `Search` | `Library`), and an inverted light launcher icon — zero glass alpha refraction, zero floating capsules, zero drop shadows, and zero offscreen layer compositing.
- **Zero Startup Friction:** Opens directly into the Home feed with no splash delay, no onboarding wizard, and no quick-tip overlay.
- **Flat, Animation-Free Layout:** Single flat vertical feed (no nested horizontal carousels, no GPU shimmers, no charts or genre category strips) while keeping crisp square song/album thumbnails (`w180` in lists, `w400` in player, `RGB_565` decode, `FilterQuality.Low`).
- **Lean Runtime Footprint:**
  - `10%` Coil RAM cache + `48 MB` disk cache + `128 MB` ExoPlayer `SimpleCache`.
  - Tight `DefaultLoadControl` audio buffers (`15s`–`30s`) and no automatic QuickJS startup prewarm.
  - On-demand lyrics only (`Tap Lyrics` in the player; zero automatic LRCLIB requests or background SQLite listening-tracker writes).
- **Audio-Only Offline Downloads:** Saves compact `M4A` / `Opus` audio streams directly to disk alongside built-in queue and playlist playback.

## Setup & Build Requirements
1. Install **Android Studio** (or **JDK 21** + **Android SDK** with platform API 37).
2. Copy `local.properties.template` to `local.properties` and set `sdk.dir` to your Android SDK path.
3. Run `./gradlew assembleRelease` (`.\gradlew.bat assembleRelease` on Windows) using the included Gradle 9.8.2 wrapper.

## Architecture & Credits
Built using open-source GPL-3.0 projects as architectural references:
- **[Elegance Music (Main)](https://github.com/harshal2277/Elegance-Music)** — Full-featured primary Edition.
- **[Echo Music](https://github.com/EchoMusicApp/Echo-Music)** — InnerTube architecture, WebView login flow, PoToken & client header patterns.
- **[InnerTubeX](https://github.com/MetrolistGroup/innertubex)** — Live client catalog & cipher deobfuscation.
- **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)** — Fallback stream extraction & JS signature deobfuscation.
- **[LRCLIB](https://lrclib.net)** — Synchronized lyrics API (on-demand in Air).
