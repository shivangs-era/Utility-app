# 🚀 Smart Utility Dashboard
### *An All-in-One Native Android Super App built with Java & Android SDK*

[![Build Status](https://img.shields.io/badge/Build-Passing-brightgreen)](#)
[![Java](https://img.shields.io/badge/Java-17-orange)](#)
[![Android](https://img.shields.io/badge/Android-SDK-green)](#)
[![Room Database](https://img.shields.io/badge/Room-Database-blue)](#)
[![Platform](https://img.shields.io/badge/Platform-Android-lightgrey)](#)
[![License](https://img.shields.io/badge/License-MIT-blue)](#)

> **Smart Utility Dashboard** is a feature-rich Android application that combines multiple everyday utilities into a single native Android experience. Built entirely using **Java, XML, Android SDK, and Room Database**, this project demonstrates practical knowledge of Android fundamentals including local authentication, background services, native hardware APIs, local databases, OCR, multimedia, and lifecycle management.

Designed as a comprehensive portfolio project, this application showcases the ability to build scalable Android applications while minimizing third-party dependencies and leveraging Android's native APIs.

---

# ✨ Features

### 🔐 Local Authentication
- User Login & Signup
- Room Database powered authentication
- Session persistence
- Auto-login if user is already authenticated
- Fully offline (No Firebase)

---

### ⚙️ Smart System Hub
Control commonly used hardware directly from the dashboard.

- 🔦 Flashlight Toggle (CameraManager API)
- 📶 Wi-Fi Settings Shortcut
- 📡 Bluetooth Settings Shortcut

---

### 🧮 Talking Calculator
A fully functional calculator featuring:

- 20-button responsive grid
- Basic arithmetic operations
- Clean modern UI
- **Android TextToSpeech Integration**
- Speaks calculation results aloud

---

### 🎵 Background Music Player
- Background playback using Android Services
- Local audio support
- MediaPlayer API
- Service lifecycle handling
- Continue music while navigating between screens

---

### 🎮 Tic-Tac-Toe
Classic game built from scratch.

Features include:

- Two-player gameplay
- Win detection
- Draw detection
- Game reset
- Matrix-based game logic

---

### 📸 Camera & Video Capture
Native Android camera integration.

- Capture Photos
- Record Videos
- Save directly to local storage
- Uses MediaStore Intents

---

### 🔋 Hardware & Battery Monitor
Monitor important device information in real-time.

Displays:

- Battery Percentage
- Charging Status
- Battery Temperature
- Battery Voltage
- Available Internal Storage
- Total Storage

Powered by:

- BroadcastReceivers
- BatteryManager
- StatFs API

---

### 📝 Smart OCR Text Scanner
Extract text directly from images.

Features:

- Google ML Kit Vision
- Image Processing
- OCR Recognition
- Instant Text Extraction

---

### ✅ Habit & Task Tracker
Productivity module built using Room Database.

Features:

- Add Habits
- Delete Habits
- Local CRUD Operations
- RecyclerView
- Persistent Offline Storage

---

### ⏱ Stopwatch
High precision stopwatch using:

- Handler
- Runnable
- Millisecond Accuracy

---

# 🛠 Tech Stack & Architecture

## Language

- Java

## UI

- XML
- Material Components
- Modern Dark Theme

## Database

- Room Database
- SQLite

## Android Components

- Activities
- Services
- RecyclerView
- BroadcastReceivers
- Intents
- Handlers
- Runnable
- MediaPlayer
- CameraManager
- BatteryManager
- TextToSpeech
- MediaStore
- StatFs API

## Machine Learning

- Google ML Kit Vision OCR

---

# 📱 Screenshots

> *(Replace these placeholders with actual screenshots.)*

### Dashboard

```md
![Dashboard](images/dashboard.png)
```

### Login

```md
![Login](images/login.png)
```

### Calculator

```md
![Calculator](images/calculator.png)
```

### OCR Scanner

```md
![OCR](images/ocr.png)
```

### Habit Tracker

```md
![Habit Tracker](images/habit.png)
```

### Music Player

```md
![Music Player](images/music.png)
```

### Hardware Monitor

```md
![Hardware](images/hardware.png)
```

### Stopwatch

```md
![Stopwatch](images/stopwatch.png)
```

---

# 🏗 Project Architecture

```
Smart Utility Dashboard
│
├── Authentication
│     └── Room Database
│
├── Dashboard
│     ├── Calculator
│     ├── Music Player
│     ├── OCR Scanner
│     ├── Camera
│     ├── Hardware Monitor
│     ├── Habit Tracker
│     ├── Stopwatch
│     └── Tic Tac Toe
│
├── Services
│     └── Background Music
│
├── Database
│     ├── User
│     ├── Habit
│     └── DAO
│
└── Native Android APIs
      ├── CameraManager
      ├── MediaStore
      ├── BatteryManager
      ├── TextToSpeech
      ├── BroadcastReceiver
      └── StatFs
```

---

# 🚀 Getting Started

## Prerequisites

- Android Studio Hedgehog or newer
- Android SDK
- Java 17+
- Gradle

---

## Clone the Repository

```bash
git clone https://github.com/shivangs-era/Utility-app.git
```

Open the project in Android Studio.

---

## Build the Project

1. Sync Gradle
2. Build the project
3. Run on an Android Emulator or Physical Device

---

# 📚 Lessons Learned & Technical Highlights

This project was developed to strengthen my understanding of Android application development by focusing on native platform capabilities rather than relying heavily on cloud-based services or external frameworks.

Throughout development I gained practical experience with:

- Designing scalable multi-activity Android applications
- Implementing offline-first authentication using Room Database
- Creating persistent local storage with SQLite
- Working with Android Background Services
- Managing Activity lifecycle effectively
- Using Android BroadcastReceivers
- Integrating Google ML Kit OCR
- Building reusable RecyclerView CRUD interfaces
- Accessing device hardware through native Android APIs
- Implementing MediaPlayer and TextToSpeech
- Working with Camera Intents and MediaStore
- Developing clean UI using XML and Material Components
- Writing modular, maintainable Java code

This application demonstrates strong knowledge of Android fundamentals while showcasing practical implementation of system APIs, local persistence, multimedia handling, and hardware integration.

---

# 🎯 Future Improvements

- Material You (Material 3) UI
- Jetpack Navigation
- MVVM Architecture
- WorkManager integration
- Dark/Light Theme toggle
- Unit Testing
- Settings module
- Data Export & Backup
- Home Screen Widgets

---

# 🤝 Contributing

Contributions, feature requests, and suggestions are welcome.

1. Fork the repository
2. Create a feature branch

```bash
git checkout -b feature/AmazingFeature
```

3. Commit your changes

```bash
git commit -m "Add AmazingFeature"
```

4. Push to your branch

```bash
git push origin feature/AmazingFeature
```

5. Open a Pull Request

---

# 👨‍💻 Author

**Shivang Singh**

🎓 B.Tech Computer Science Engineering Student

- GitHub: https://github.com/shivangs-era

---

## ⭐ If you found this project interesting, consider giving the repository a Star!

Your support helps motivate future open-source projects and Android development work.