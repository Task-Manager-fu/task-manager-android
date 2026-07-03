# task-manager-android
📌 Task Manager App (Android)

A modern Task Management Android application built with Kotlin, following Clean Architecture, MVVM, and industry best practices.
The project is designed as a production-ready template for scalable Android applications.

🚀 Tech Stack
🧠 Kotlin 2.x
🎨 Jetpack Compose (UI)
🏗 Clean Architecture (Data / Domain / Presentation)
⚡ MVVM + State Management
🔐 Hilt (Dependency Injection)
🌐 Retrofit + OkHttp (Networking)
🗄 Room (Local Database)
💾 DataStore (Preferences & Token storage)
🧩 Coroutines + Flow
🧪 Kapt (Annotation Processing)
📐 Architecture Overview

The project is structured using Clean Architecture + Feature-based modular design:

feature/
    auth/
        data/
        domain/
        presentation/

    task/
        data/
        domain/
        presentation/

    user/
        data/
        domain/
        presentation/

core/
    network/
    database/
    datastore/
    utils/
🧠 Key Principles
Separation of concerns
Single Responsibility Principle (SRP)
Testable architecture
Scalable feature-based structure
Offline-first approach (Room + Network sync ready)
🔐 Authentication Flow
Login / Register via API
Token stored securely in DataStore
Automatic token injection via OkHttp Interceptor
Optional refresh token support (future enhancement)
🌐 Networking
Retrofit used as HTTP client
OkHttp interceptors:
AuthInterceptor (adds Bearer token)
LoggingInterceptor (debug network calls)
Safe API Call wrapper for error handling
Centralized error mapping system
🗄 Local Storage
Room database for offline data persistence
DataStore for lightweight key-value storage (tokens, settings)
Feature-based DAO and Entity separation
📊 State Management
BaseUiState for UI state handling:
sealed class BaseUiState<out T> {
    object Loading : BaseUiState<Nothing>()
    data class Success<T>(val data: T) : BaseUiState<T>()
    data class Error(val message: String) : BaseUiState<Nothing>()
}
🔄 Data Flow
API Response
   ↓
DTO
   ↓
Mapper
   ↓
Repository
   ↓
UseCase (Domain)
   ↓
ViewModel
   ↓
UI (Compose)
🧩 Core Modules
Network Module → Retrofit, OkHttp, Interceptors
Database Module → Room configuration
DataStore Module → Token & preferences storage
DI Module → Hilt dependency injection
Utils → DispatcherProvider, extensions, helpers
📱 Features (Planned / In Progress)
 Project architecture setup
 Networking layer
 Dependency injection (Hilt)
 Local database (Room)
 Authentication (Login/Register)
 Task management (CRUD)
 Team management
 Offline sync
 Notifications
🧪 Testing (Planned)
Unit Tests (ViewModel, UseCases)
Repository tests
UI tests with Compose
⚙️ Setup Instructions
Clone repository
git clone https://github.com/your-repo/task-manager.git
Open in Android Studio
Sync Gradle dependencies
Run project on emulator or device
🔐 Build Config

Set your API base URL in:

This project is for educational and portfolio purposes.
