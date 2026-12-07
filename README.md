# Elegance Air (Alpha 1)

An ultra-lightweight, zero-bloat monochrome black-and-white Android music client (Kotlin + Jetpack Compose) tuned for low-end 2018-era hardware (Samsung Galaxy J6 baseline, 2–3 GB RAM, 32-bit `armeabi-v7a` / `arm64-v8a`), built using [Echo Music](https://github.com/EchoMusicApp/Echo-Music) as architectural reference.

## Key Features & Low-End Optimizations
- **Built for Low-End Hardware (`Elegance Air · Alpha 1`):**
  - Zero infinite GPU shimmers, zero `Offscreen` Canvas overlays, zero drop shadows, and zero heavy route/player transition animations.
  - Artwork URLs capped (`w180` lists / `w400` player) with `RGB_565` decoding, `10%` Coil RAM cache, and `48 MB` disk cache.
  - Lean `ExoPlayer` `DefaultLoadControl` (`15s/30s/1.5s` audio buffers), `128 MB` media cache, `800ms` UI ticker, deferred QuickJS prewarm, and sequential Home/Charts fetching.
  - `armeabi-v7a` + `arm64-v8a` ABI packaging (`extractNativeLibs = true`, V1+V2+V3 signed Release APK).
- **No Google Cloud YouTube API Key or Paid Subscription Required:** Uses YouTube Music's InnerTube endpoints (`:innertube`), `InnerTubeX` cipher/client resolver, `NewPipeExtractor` fallback, and an embedded BotGuard WebView PoToken generator.
- **Fast 3-Step Setup + Flat Home Quick Tips (`OnboardingScreen.kt`, `HomeScreen.kt`):**
  1. **Get Started (Skippable):** Enter your name or optionally sign in with Google/YouTube (`LoginScreen.kt` + `SAPISIDHASH`).
  2. **Music Taste & Category Distribution:** Pick starter genres and view your category-wise listening breakdown (`HomeViewModel.kt`, `CategoryDistribution`), **Top Charts** (`FEmusic_charts`), and **Your Favourites** from listening time (`Room v3`).
  3. **Customise Your App:** Choose **Pure Black** or **Crisp White** mode and live UI & Font Scale (`0.85x–1.35x`).
- **Apple-Style Lyrics (`PlayerSheet.kt`):** High-contrast active lyric highlighting with dimmed surrounding lines, tap-to-seek, and automatic 10-second switch from artwork while playing.
- **Always-Visible Apple Bottom Bar & Smooth Loading (`AppleBottomBar.kt`):** Persistent bottom tabs (`Home`, `Library`, `Playlists`) paired with a detached `Search` button, pure-Compose shimmer skeletons (`HomeLoadingSkeleton`, `TrackListSkeleton`), and high-resolution artwork upscaling (`highResArtworkUrl`) for crisp full-screen viewing.
- **Bottom Music Dock & Enhanced Playlists (`BottomMusicDock.kt`, `BottomPlaylistSheet.kt`):** Persistent mini-player above the bottom bar, Queue/Playlists/Downloads sheet with `48.dp` thumbnails, inline Play-All actions, and `Local` / `YouTube` badges.
- **Audio-Only Offline Downloads (`DownloadRepository.kt`, `MusicService.kt`):** Downloads audio-only streams (`M4A Audio` / `Opus Audio` — never heavy full MP4 video files) with format + MB badges and automatic offline playback.
- **Media3 Playback & Synced Lyrics:** Background ExoPlayer service (`MusicService.kt`) with caching, skip silence, and synced lyrics via LRCLIB + YouTube Music fallback (`LyricsRepository.kt`).

## Setup & Build Requirements
1. Install **Android Studio** (or **JDK 21** + **Android SDK** with platform API 37).
2. Copy `local.properties.template` to `local.properties` and set `sdk.dir` to your Android SDK path.
3. Open the folder in **Android Studio** or run `./gradlew assembleRelease` / `./gradlew assembleDebug` (`gradlew.bat` on Windows) using the included Gradle 9.8.2 wrapper.

## Architecture & Credits
Inspired by and referencing open-source GPL-3.0 projects:
- **[Echo Music](https://github.com/EchoMusicApp/Echo-Music)** — InnerTube architecture, WebView login flow, PoToken & client header patterns.
- **[InnerTubeX](https://github.com/MetrolistGroup/innertubex)** — Live client catalog & cipher deobfuscation.
- **[NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)** — Fallback stream extraction & JS signature deobfuscation.
- **[LRCLIB](https://lrclib.net)** — Synchronized lyrics API.
