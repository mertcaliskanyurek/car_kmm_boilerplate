# 🚗 Car KMM Template

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.1.0-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin Version">
  <img src="https://img.shields.io/badge/Platform-Android%20%7C%20iOS-green" alt="Platforms">
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="License">
  <img src="https://img.shields.io/badge/Android%20Car%20App-1.4.0-3DDC84?logo=android&logoColor=white" alt="Car App Library">
</p>

A **Kotlin Multiplatform** boilerplate project designed for building automotive applications targeting both **Android** and **iOS** car platforms. Share your business logic across all platforms while building native car experiences.

---

## 📋 Table of Contents

- [Overview](#-overview)
- [Supported Platforms](#-supported-platforms)
- [Project Structure](#-project-structure)
- [Technologies](#-technologies)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [Building & Running](#-building--running)
- [Architecture](#-architecture)
- [Contributing](#-contributing)
- [License](#-license)

---

## 🎯 Overview

This template provides a solid foundation for developing cross-platform automotive applications. It leverages Kotlin Multiplatform to share common code between Android and iOS while maintaining native platform-specific implementations for car interfaces.

### Key Features

- ✅ **Shared Business Logic** - Write once, use everywhere with Kotlin Multiplatform
- ✅ **Android Automotive OS** - Native embedded car head unit support
- ✅ **Android Auto** - Projected experience from mobile devices
- ✅ **Apple CarPlay** - iOS car projection support
- ✅ **Modern Tech Stack** - Kotlin 2.1, Jetpack Compose, Car App Library 1.4.0
- ✅ **Clean Architecture** - Well-organized modular project structure

---

## 🚘 Supported Platforms

| Platform | Type | Description |
|----------|------|-------------|
| **Android Automotive OS** | Native | Runs directly on car's embedded system |
| **Android Auto** | Projected | Projects from phone to car display |
| **Apple CarPlay** | Projected | iOS app projection to car display |

---

## 📁 Project Structure

```
Car_KMM/
├── 📂 shared/                      # Kotlin Multiplatform shared module
│   └── src/
│       ├── commonMain/             # Common code for all platforms
│       ├── commonTest/             # Common tests
│       ├── androidMain/            # Android-specific implementations
│       ├── androidUnitTest/        # Android unit tests
│       ├── iosMain/                # iOS-specific implementations
│       └── iosTest/                # iOS tests
│
├── 📂 androidAutomotive/           # Android Automotive OS app
│   └── src/main/                   # AAOS-specific code & resources
│
├── 📂 androidMobile/               # Android Mobile app (Android Auto host)
│   └── src/main/                   # Mobile app with Compose UI
│
├── 📂 androidCarCommon/            # Shared Android car components
│   └── car-app-service/            # Car App Service implementation
│
├── 📂 iosMobile/                   # iOS Mobile app (CarPlay host)
│   └── iosMobile/                  # Xcode project files
│
├── 📂 gradle/                      # Gradle configuration
│   └── libs.versions.toml          # Version catalog
│
└── 📄 build.gradle.kts             # Root build configuration
```

---

## 🛠 Technologies

### Core

| Technology | Version | Purpose |
|------------|---------|---------|
| [Kotlin](https://kotlinlang.org/) | 2.1.0 | Programming language |
| [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html) | 2.1.0 | Cross-platform development |
| [Gradle](https://gradle.org/) | 8.5.2 (AGP) | Build system |

### Android

| Technology | Version | Purpose |
|------------|---------|---------|
| [Android Car App Library](https://developer.android.com/training/cars) | 1.4.0 | Car app development |
| [Jetpack Compose](https://developer.android.com/jetpack/compose) | 2024.01.00 BOM | Modern UI toolkit |
| [Activity Compose](https://developer.android.com/jetpack/androidx/releases/activity) | 1.8.2 | Compose integration |
| [Material3](https://m3.material.io/) | BOM managed | Material Design 3 |

### iOS

| Technology | Purpose |
|------------|---------|
| [Swift](https://swift.org/) | iOS development |
| [CarPlay Framework](https://developer.apple.com/carplay/) | CarPlay integration |

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

### Required Tools

| Tool | Minimum Version | Installation |
|------|-----------------|--------------|
| **Android Studio** | Hedgehog+ | [Download](https://developer.android.com/studio/install) |
| **Xcode** | 15.0+ | [Mac App Store](https://developer.apple.com/xcode/) |
| **JDK** | 17+ | Bundled with Android Studio |
| **Kotlin Multiplatform Plugin** | Latest | [Setup Guide](https://www.jetbrains.com/help/kotlin-multiplatform-dev/multiplatform-setup.html) |

### Environment Setup

1. **Verify KMP Environment**
   ```bash
   kdoctor
   ```
   
2. **Install KDoctor** (if not available)
   ```bash
   brew install kdoctor
   ```

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/mertcaliskanyurek/car_kmm_boilerplate.git
cd car_kmm_boilerplate
```

### 2. Open in IDE

**For Android Development:**
```bash
# Open in Android Studio
open -a "Android Studio" .
```

**For iOS Development:**
```bash
# Open Xcode project
open iosMobile/iosMobile.xcodeproj
```

### 3. Sync Dependencies

In Android Studio, click **"Sync Project with Gradle Files"** or run:
```bash
./gradlew build
```

---

## 🔨 Building & Running

### Android Targets

| Target | Command | Description |
|--------|---------|-------------|
| **Android Automotive** | `./gradlew :androidAutomotive:installDebug` | Install on Automotive emulator |
| **Android Mobile** | `./gradlew :androidMobile:installDebug` | Install on phone/tablet |

#### Running Android Automotive Emulator

1. Open **AVD Manager** in Android Studio
2. Create a new **Automotive** device (e.g., Automotive (1024p landscape))
3. Select a system image with **Android Automotive** support
4. Run the `androidAutomotive` configuration

#### Running Android Auto (DHU)

1. Install the app on a connected device: `./gradlew :androidMobile:installDebug`
2. Start the [Desktop Head Unit (DHU)](https://developer.android.com/training/cars/testing#dhu)
3. Connect your phone via USB and launch the DHU

### iOS Target

1. Open `iosMobile/iosMobile.xcodeproj` in Xcode
2. Select a simulator or connected device
3. Press **⌘+R** to build and run

#### Testing CarPlay

1. Open **Simulator** → **I/O** → **External Displays** → **CarPlay**
2. Run the app and interact via the CarPlay window

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                        Applications                          │
├──────────────┬──────────────┬──────────────┬────────────────┤
│   Android    │   Android    │     iOS      │    CarPlay     │
│  Automotive  │    Auto      │    Mobile    │   Extension    │
├──────────────┴──────────────┴──────────────┴────────────────┤
│                  Car App Service Layer                       │
│              (androidCarCommon/car-app-service)              │
├─────────────────────────────────────────────────────────────┤
│                     Shared Module                            │
│                 (Business Logic, Models)                     │
│    ┌─────────────┬─────────────┬─────────────┐              │
│    │ commonMain  │ androidMain │   iosMain   │              │
│    └─────────────┴─────────────┴─────────────┘              │
└─────────────────────────────────────────────────────────────┘
```

### Module Responsibilities

| Module | Responsibility |
|--------|----------------|
| `shared` | Platform-agnostic business logic, data models, utilities |
| `androidCarCommon/car-app-service` | Android Car App Service implementation shared between Automotive & Auto |
| `androidAutomotive` | Android Automotive OS specific app shell |
| `androidMobile` | Android mobile app with Jetpack Compose UI + Android Auto host |
| `iosMobile` | iOS mobile app with CarPlay support |

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Style

- Follow [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful commit messages
- Add tests for new features

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

---

## 📚 Resources

- [Kotlin Multiplatform Documentation](https://kotlinlang.org/docs/multiplatform.html)
- [Android for Cars Developer Guide](https://developer.android.com/training/cars)
- [Android Car App Library](https://developer.android.com/reference/androidx/car/app/package-summary)
- [Apple CarPlay Documentation](https://developer.apple.com/carplay/)
- [Desktop Head Unit (DHU) Testing](https://developer.android.com/training/cars/testing)

---

<p align="center">
  Made with ❤️ for the automotive developer community
</p>
