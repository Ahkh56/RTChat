# RT Chat - Real-Time Chat Application

RT Chat is a modern Android application built with **Jetpack Compose** and **Firebase**, following **Clean Architecture** principles. It enables users to authenticate, view active users, and chat in real-time.

## 📱 Features

### 🔐 Authentication
*   **Sign Up:** Create a new account with email, password, and confirm password. Includes input validation.
*   **Login:** Secure login with email and password.
*   **Auto-Login:** Persists user session so you don't have to log in every time you open the app.
*   **Logout:** Secure logout with a confirmation dialog.

### 🏠 Home & Users
*   **Active User List:** Displays a real-time list of registered users.
*   **Online Status:** Shows whether a user is "Online" or "Offline" based on their login status.
*   **Self-Exclusion:** The currently logged-in user is filtered out from the list.
*   **Pull-to-Refresh:** UI support for refreshing the user list.

### 💬 Real-Time Chat
*   **Instant Messaging:** Send and receive messages instantly using Firestore real-time updates.
*   **Chat History:** Conversation history is preserved.
*   **Dynamic UI:** Messages are styled differently for sender (right aligned) and receiver (left aligned).

### 🔔 Notifications
*   **Push Notifications:** Integrated with Firebase Cloud Messaging (FCM) to receive notifications.
*   **Permission Handling:** Supports Android 13+ notification permission requests.

### 🌐 Connectivity
*   **Global Network Monitoring:** The app monitors internet connectivity in real-time.
*   **Offline Alert:** A blocking dialog appears if the internet connection is lost, prompting the user to check their connection, and dismisses automatically when connectivity is restored.

## 🛠 Tech Stack

*   **Language:** [Kotlin](https://kotlinlang.org/)
*   **UI Toolkit:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material3)
*   **Architecture:** Clean Architecture with MVVM (Model-View-ViewModel)
*   **Dependency Injection:** [Koin](https://insert-koin.io/)
*   **Asynchronous Programming:** Coroutines & Flow
*   **Navigation:** Jetpack Navigation Compose (Type-safe navigation)
*   **Backend-as-a-Service:** Firebase
    *   **Authentication:** Email/Password login.
    *   **Firestore:** NoSQL database for storing users and chat messages.
    *   **Cloud Messaging (FCM):** For push notifications.

## 📂 Project Structure

The project is modularized to enforce separation of concerns:

*   **:app** - The main Android application module, containing the UI entry point and global configurations.
*   **:feature-auth** - UI and logic for Login and Registration.
*   **:feature-home** - UI and logic for the Home screen and Chat functionality.
*   **:domain** - Pure Kotlin module containing Entities (Models), Use Cases, and Repository Interfaces.
*   **:data** - Implementation of Repositories, data sources (Firebase), and Mappers.
*   **:core** - Common utility classes and extensions (e.g., Validation logic).

## 🚀 Setup & Installation

1.  **Clone the repository.**
2.  **Firebase Setup:**
    *   Create a project in the [Firebase Console](https://console.firebase.google.com/).
    *   Add an Android app with package name `com.genesis.rtchat`.
    *   Download `google-services.json` and place it in the `app/` directory.
    *   Enable **Authentication** (Email/Password provider).
    *   Enable **Firestore Database** and set appropriate security rules.
3.  **Build and Run:** Open the project in Android Studio and run it on an emulator or physical device.

## 📸 Screenshots

*(Add screenshots here)*
