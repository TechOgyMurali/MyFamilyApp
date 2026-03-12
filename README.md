# My Family App – Kotlin Compose Multiplatform (KMP)

A Kotlin Multiplatform Mobile (KMP) app with Compose Multiplatform, Clean Architecture, and MVVM.

## Features

- **Clean Architecture**: Domain, data, and presentation layers
- **MVVM**: ViewModels with `StateFlow` for UI state
- **REST API**: Ktor HTTP client (shared); replace `ApiService.BASE_URL` with your backend
- **Screens**: Login, Task list, Create task
- **Navigation**: Custom `NavController` with type-safe routes
- **DI**: Koin for dependency injection
- **Targets**: Android (app module), iOS (composeApp framework)

## Project Structure

```
MyFamilyApp/
├── app/                          # Android application (launcher)
│   └── src/main/kotlin/.../MainActivity.kt, MyFamilyApplication.kt
├── composeApp/                   # Shared KMP + Compose module
│   └── src/
│       ├── commonMain/kotlin/com/myfamily/app/
│       │   ├── data/             # Data layer
│       │   │   ├── remote/       # API, DTOs, HttpClient (expect/actual)
│       │   │   └── repository/   # Repository implementations
│       │   ├── domain/           # Domain layer
│       │   │   ├── model/       # User, Task
│       │   │   ├── repository/  # Repository interfaces
│       │   │   └── usecase/     # Login, GetTasks, CreateTask
│       │   ├── presentation/    # Presentation layer (MVVM)
│       │   │   ├── login/       # LoginScreen, LoginViewModel
│       │   │   ├── tasklist/    # TaskListScreen, TaskListViewModel
│       │   │   ├── createtask/  # CreateTaskScreen, CreateTaskViewModel
│       │   │   └── navigation/  # Screen, NavController
│       │   ├── di/              # Koin AppModule
│       │   ├── ui/theme/        # Material theme
│       │   └── App.kt           # Root composable
│       ├── androidMain/          # Android-specific (HttpClient, etc.)
│       └── iosSimulatorArm64Main/ # iOS entry (MainViewController)
└── build.gradle.kts, settings.gradle.kts
```

## Requirements

- Android Studio Ladybug (2024.2.1) or newer (or IDE with Kotlin 2.0 + Compose Multiplatform)
- JDK 17
- For iOS: Xcode and CocoaPods (if using the iOS app)

## Running the app

### Android

1. Open the project in Android Studio.
2. Set **app** as the run configuration and run on an emulator or device.

The app will use the REST API base URL defined in `composeApp` → `ApiService.BASE_URL`. Replace it with your backend or run a local mock (e.g. [json-server](https://github.com/typicode/json-server)) and set:

```kotlin
const val BASE_URL = "http://10.0.2.2:3000"  // Android emulator → host machine
```

### iOS

1. Build the `composeApp` framework (e.g. run the iOS target or `:composeApp:linkReleaseFrameworkIosSimulatorArm64`).
2. Use the generated framework from your Xcode project and call `MainViewController()` from Swift/SwiftUI.

## API contract (for your backend)

- **POST** `/auth/login`  
  Body: `{ "email": string, "password": string }`  
  Response: `{ "token": string, "user": { "id", "email", "display_name" } }`

- **GET** `/tasks`  
  Header: `Authorization: Bearer <token>`  
  Response: array of `{ "id", "title", "description", "completed", "created_at" }`

- **POST** `/tasks`  
  Header: `Authorization: Bearer <token>`  
  Body: `{ "title": string, "description": string }`  
  Response: single task object as above.

## Tech stack

- **UI**: Compose Multiplatform (Material 3)
- **Networking**: Ktor Client (OkHttp engine on Android, Darwin on iOS)
- **DI**: Koin Core + Koin Compose
- **Serialization**: kotlinx.serialization (JSON)
- **Concurrency**: Kotlin Coroutines + Flow

## Notes

- **Retrofit**: This project uses **Ktor** for networking because it supports Kotlin Multiplatform. Retrofit is JVM/Android-only; Ktor is the standard choice for shared KMP networking.
- **ViewModels**: Shared ViewModels are plain classes using `StateFlow` and `CoroutineScope`; they are created in the UI layer and injected with use cases from Koin.
