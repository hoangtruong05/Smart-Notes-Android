# Smart Notes Android (AI Notes App)

An intelligent Android note-taking and task management application with AI-assisted text processing, weather awareness, and automated reminders. Built with Kotlin and Jetpack Compose (MVVM + Clean Architecture), integrated with a separate Node.js/TypeScript backend microservice (`Smart-Notes-Backend-AI`) for AI capabilities.

**Repositories:**
* **Android App:** [Smart-Notes-Android](https://github.com/hoangtruong05/Smart-Notes-Android)
* **Backend AI Service:** [Smart-Notes-Backend-AI](https://github.com/hoangtruong05/Smart-Notes-Backend-AI)

## Overview

Smart Notes Android is a personal productivity application designed to simplify note-taking and daily schedule organization. Built with an offline-first architecture using Room Database, it combines core note management with smart AI summarization, key-point extraction, weather-aware outdoor suggestions, and reliable background alarms.

The Android application communicates with a separately running Node.js backend service ([Smart-Notes-Backend-AI](https://github.com/hoangtruong05/Smart-Notes-Backend-AI)) powered by Google Gemini API for AI-related features.

## Features

* **Note Management (CRUD):** Create, view, edit, and organize notes locally with offline-first support.

* **Undo / Redo History:** Automatic state history stack allowing users to revert or redo text changes effortlessly while editing.

* **Smart Search & Sorting:** Instant accent-insensitive Vietnamese/English search across titles and content, plus flexible sorting (Custom, Newest, A–Z, Upcoming Reminders).

* **AI Assistant:** Summarize notes, extract key points, get reminder suggestions, and rewrite content cleanly via the AI backend service.

* **Weather-Aware Suggestions:** Automatically detect outdoor intents in notes and fetch local weather forecasts via Open-Meteo API based on user location.

* **Alarm & Reminder Management:** Schedule one-time or weekly notifications and alarms using `AlarmManager` and `WorkManager`.

* **Trash Bin (Soft Delete):** Safely move deleted notes to Trash, restore them with active reminders, or permanently delete them.

> **Backend Note:** AI-assisted features depend on the separate Node.js/Express backend service (`Smart-Notes-Backend-AI`) running on port `11434`. Core offline note, search, alarm, and trash features work independently even when the backend service is offline.

## Tech Stack

### Android

* **Language:** Kotlin

* **UI:** Jetpack Compose & Material 3

* **Architecture:** MVVM + Clean Architecture (Data, Domain, Presentation)

* **Asynchronous:** Kotlin Coroutines & StateFlow

* **Local Storage:** Room Database (SQLite) & Jetpack DataStore

* **Dependency Injection:** Dagger Hilt

* **Networking:** Retrofit & OkHttp (with custom Cleartext Network Security Config)

* **Background Tasks & Location:** WorkManager, AlarmManager, Google Play Services Location

### Backend ([Smart-Notes-Backend-AI](https://github.com/hoangtruong05/Smart-Notes-Backend-AI))

* **Runtime & Language:** Node.js, TypeScript, Express

* **AI Integration:** Google Generative AI SDK (`gemini-3.5-flash-lite`) & OpenRouter fallback

* **API Docs:** Swagger UI (`/api-docs`)

## Requirements

* Android Studio (supporting Android Gradle Plugin in `gradle/libs.versions.toml`)

* JDK 17

* Android SDK 36

* Minimum Android version: Android 7.0 (API 24)

* An Android emulator or physical Android device

> Gradle and plugin versions are defined in the project-level Gradle files and `gradle/libs.versions.toml`. Use the included Gradle wrapper (`gradlew` / `gradlew.bat`) rather than installing a separate Gradle version.

## Getting Started

### 1. Clone the repositories

```bash
# Clone the Android application
git clone https://github.com/hoangtruong05/Smart-Notes-Android.git
cd Smart-Notes-Android

# Clone the Backend AI service (in a separate directory)
git clone https://github.com/hoangtruong05/Smart-Notes-Backend-AI.git
```

### 2. Open the Android project

1. Launch Android Studio.

2. Select **Open** and choose the cloned `Smart-Notes-Android` folder.

3. Allow Android Studio to sync the Gradle project.

4. Install any Android SDK components requested by Android Studio.

### 3. Configure & run the backend (`Smart-Notes-Backend-AI`)

1. Navigate to the `Smart-Notes-Backend-AI` folder, install dependencies (`npm install`), configure `GEMINI_API_KEY` in `.env`, and start the server (`npm run dev`, default port `11434`).

2. Update the backend base URL in `app/src/main/java/com/example/simplenotes/data/remote/ai/RetrofitClient.kt`:

   * For **Android Emulator**: use `http://10.0.2.2:11434/`

   * For **Physical Device** (same Wi-Fi network): use your computer's LAN IPv4 address, e.g., `http://192.168.0.102:11434/`

3. Ensure your LAN IP is permitted in `app/src/main/res/xml/network_security_config.xml` for local HTTP traffic.

**Important:** `localhost` inside an Android emulator refers to the emulator itself, not the host computer. For a physical device, use the computer's reachable LAN IP address and ensure both devices are connected to the same network.

> **Security Reminder:** Never commit `.env` files, API keys, passwords, or private credentials to GitHub.

### 4. Build and run the Android app

1. Select an emulator or connect an Android device with USB debugging enabled.

2. Choose the `app` run configuration in Android Studio and click **Run**.

You can also build a debug APK from the project root using the Gradle wrapper:

**Windows PowerShell**

```powershell
.\gradlew.bat assembleDebug
```

**macOS / Linux**

```bash
./gradlew assembleDebug
```

The generated debug APK will be located at:

```text
app/build/outputs/apk/debug/
```

## Repository Structure

```text
Smart-Notes-Android/
├── app/                    # Android application source code and resources
├── gradle/                 # Gradle wrapper and version catalog
├── build.gradle.kts        # Root Gradle build configuration
├── settings.gradle.kts     # Gradle project settings
├── gradle.properties       # Gradle properties
├── gradlew                 # Gradle wrapper (macOS/Linux)
└── gradlew.bat             # Gradle wrapper (Windows)
```

## Current Project Status

The Android application includes note management, Undo/Redo history, smart search, sorting, trash bin, alarm scheduling, weather integration, and AI-assisted note processing. AI functionality communicates with the separately maintained Node.js backend service ([Smart-Notes-Backend-AI](https://github.com/hoangtruong05/Smart-Notes-Backend-AI)).

## Authors

- **Hoàng Trường** – GitHub: [@hoangtruong05](https://github.com/hoangtruong05)
- **Phát Nguyễn**
- **Văn Tiệp**
- **Anh Tuấn**

### Repositories
- **Android App:** [Smart-Notes-Android](https://github.com/hoangtruong05/Smart-Notes-Android)
- **Backend AI Service:** [Smart-Notes-Backend-AI](https://github.com/hoangtruong05/Smart-Notes-Backend-AI)

---

*This project was developed as a team mobile application development project to practice Android development, Kotlin, Jetpack Compose, local data management, and REST API integration.*