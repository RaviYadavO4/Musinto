<div align="center">

  <img src="screenshots/banner.png" alt="Musinto Banner" width="100%" />

# 🎵 Musinto — Music & Podcast Streaming App

**Listen to your heart** — A modern, feature-rich Android Music & Podcast streaming application built with **Kotlin** and **Jetpack Compose (Material 3)**.

[![Developer](https://shields.io)](https://github.com/RaviYadavO4)
[![Kotlin](https://shields.io)](https://kotlinlang.org)
[![Jetpack Compose](https://shields.io)](https://android.com)
[![Media3 ExoPlayer](https://shields.io)](https://android.com)
[![DataStore](https://shields.io)](https://android.com)

</div>

---

## ✨ Key Features

- **🎨 Dual Theme Support (Light & Dark Mode):** Instant live theme switching with persistent state saved via Jetpack DataStore.
- **🎧 Interactive Full Music Player:**
    - Animated rotating black vinyl record with album artwork.
    - Real-time **Media3 ExoPlayer** audio playback & live seekbar.
    - Toggleable **Synced Lyrics** view, **Up Next Queue** bottom sheet, and **Sleep Timer**.
- **🤖 Musinto AI Mix Generator:** Custom mood tags and prompt-based playlist curation.
- **🎙️ Dedicated Podcasts & Search:** Browse trending searches, genre cards, top podcast shows, and latest episodes.
- **📚 Personal Library:** Manage saved playlists, liked tracks, and offline audio synthesis.
- **🔐 Complete Onboarding & Auth Flow:** Splash screen, onboarding, Email/Mobile OTP login, profile setup, and multi-language music selection.

---

## 🛠️ Tech Stack & Architecture

| Category | Technology |
| :--- | :--- |
| **Language** | Kotlin |
| **UI Toolkit** | Jetpack Compose (Material 3) |
| **Audio Engine** | AndroidX Media3 (`ExoPlayer`) + Offline WAV Audio Synthesizer |
| **Local Persistence** | Jetpack Preferences `DataStore` |
| **Package Name** | `com.dev.musinto` |

---

## 📂 Project Structure

```text
com.dev.musinto
├── data/
│   └── MusintoPreferences.kt       # DataStore persistence for theme & likes
├── model/
│   └── MusicModels.kt              # Song, Playlist & Sample Data models
├── player/
│   ├── MusintoAudioPlayer.kt       # Media3 ExoPlayer lifecycle & seekbar state
│   └── OfflineAudioGenerator.kt    # Built-in offline melodic audio generator
├── ui/
│   ├── components/                 # VinylRecordView, MiniPlayer, BottomSheets, Icons
│   ├── screens/                    # All 14 UI Screens (Home, Player, AI Mix, Search, etc.)
│   └── theme/                      # Color.kt, Theme.kt, Type.kt
├── MusintoApp.kt                   # Central Navigation & Global Player State
└── MainActivity.kt                 # Edge-to-Edge Activity Entry Point
```

---

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/RaviYadavO4/Musinto.git
   ```
2. **Open in Android Studio:** Open the cloned folder in Android Studio (Ladybug or newer recommended).
3. **Sync & Run:** Let Gradle sync dependencies (`Media3`, `DataStore`, `Material Icons Extended`) and run on an Android emulator or physical device (Android 8.0+).

---

## 👨‍💻 Author

**Ravi Yadav**
- GitHub: [@RaviYadavO4](https://github.com/RaviYadavO4)

---

<div align="center">
  Developed with ❤️ by <b>Ravi Yadav</b> using Kotlin & Jetpack Compose
</div>
