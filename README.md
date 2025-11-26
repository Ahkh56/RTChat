# 📱 RT Chat

RT Chat is a modern Android application built with Jetpack Compose and Firebase, following a clean, multi-module architecture. It enables users to authenticate, view active users, and chat in real-time, demonstrating best practices for building scalable and responsive chat applications.

# 🚀 Features

- **🔐 Authentication:** Sign up, login, and secure logout with input validation and auto-login support.
- **🏠 Home & Users:** Real-time list of active users showing online/offline status.
- **💬 Real-Time Chat:** Instant messaging using Firestore with conversation history.
- **🔔 Notifications:** Integrated push notifications using Firebase Cloud Messaging (FCM).
- **🌐 Connectivity:** Global network monitoring with offline alerts and auto-recovery.
- **🎨 Jetpack Compose UI:** Fully built with Jetpack Compose and Material 3 design components.
- **📦 Modular Architecture:** Separation of concerns into `app`, `core`, `data`, `domain`, and feature modules.
- **🧠 State Management:** Reactive UI using `ViewModel`, `StateFlow`, and Kotlin Coroutines.

# ✨ Recent Changes

- **🔐 Authentication Feature:** Enhanced login and registration screens with updated navigation (`AuthNavigation`) and ViewModel logic.
- **🏠 Home Navigation:** Refined navigation structure within the `feature-home` module.
- **📦 Dependency Injection:** Updated Koin modules (`AuthModule`, `DomainModule`) for better dependency management.
- **🛠 App Entry Point:** Refactored `RTChatApp` to streamline the main application flow.
- **⚙️ Configuration:** Updated project dependencies and version catalogs in `libs.versions.toml`.

# 🏗️ Project Structure

```
RTChat/
│
├── app/                 # Main application module (DI, entry point)
├── core/                # Common utility classes, extensions, and base components
├── data/                # Data layer implementation (Repositories, Firebase sources)
├── domain/              # Domain layer (Entities, Use Cases, Repository Interfaces)
├── feature-auth/        # Self-contained authentication feature (Login, Register)
└── feature-home/        # Self-contained home and chat feature
```

# 💡 Tech Stack

| Category | Technology |
| --- | --- |
| **Language** | Kotlin |
| **UI Toolkit** | Jetpack Compose (Material 3) |
| **Architecture** | Clean Architecture + MVVM (Multi-Module) |
| **Navigation** | Jetpack Navigation Compose |
| **Dependency Injection** | Koin |
| **Async / Reactive** | Kotlin Coroutines + StateFlow |
| **Backend** | Firebase Auth, Firestore, FCM |
| **Connectivity** | Network Monitoring |

# 🧩 Setup Instructions

1️⃣ **Clone the repository**

```bash
git clone https://github.com/your-username/RTChat.git
cd RTChat
```

2️⃣ **Open in Android Studio**

-   Use a recent version of Android Studio.
-   Ensure you have a `google-services.json` file from your Firebase project placed in the `app/` directory.

3️⃣ **Build the project**

```bash
./gradlew assembleDebug
```

# 🪪 License

Copyright (c) 2025 Abdul Hanan Khan
Licensed under the MIT License. You may use, copy, modify, and distribute this software for any purpose, provided that the above copyright notice and this permission notice are included in all copies or substantial portions of the Software.

# 💬 Contact

Author: Abdul Hanan Khan
📧 Email: ahkhan622@gmail.com
🌐 GitHub: @Ahkh56
