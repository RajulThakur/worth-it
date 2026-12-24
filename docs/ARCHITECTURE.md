# Worth It — Architecture Overview

This document defines the package boundaries and engineering conventions for the **Worth It** Android application (`com.example.worthit`).

## Tech Stack

- **Language:** Kotlin 2.3.20 (JVM 17 toolchain)
- **Build:** Gradle 9.1.0, Android Gradle Plugin 9.0.1, Version Catalog (`gradle/libs.versions.toml`)
- **SDK:** `minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`
- **UI & Navigation:** Jetpack Compose (Material 3), Navigation 3 (`androidx.navigation3`), Lifecycle ViewModel Compose
- **Testing:** JUnit 4, `kotlinx-coroutines-test`, Compose UI Test (instrumented)

## Layered Package Structure

| Layer | Package | Responsibility | Allowed Dependencies | Forbidden Dependencies |
| :--- | :--- | :--- | :--- | :--- |
| **Presentation** | `com.example.worthit.ui` | Compose screens, Material 3 theme, ViewModels, UI state | ViewModels, domain models, Compose UI, Android resources | Direct file/DB mutations, business calculation logic |
| **Navigation** | `com.example.worthit` | `MainActivity`, `MainNavigation`, `NavigationKeys` | Presentation screens, Navigation 3 runtime/UI | Business engine internals, persistence internals |
| **Domain / Engine** | `com.example.worthit.engine` *(planned)* | Pure Kotlin business logic and calculations | Kotlin stdlib, pure domain models | **Any `android.*` imports**, Compose, persistence APIs |
| **Data & Repository** | `com.example.worthit.data` | `DataRepository` interface and implementations | Engines, domain models, storage/network sources | Compose UI, `Activity`/`View` references |

## Engineering Rules

1. **Pure Kotlin Business Logic**: Keep domain calculation and validation logic in `com.example.worthit.engine` with zero `android.*` imports so it remains fast and deterministic to unit test.
2. **Safe Persistence**: When adding local file persistence, write to a temporary file and rename atomically rather than mutating state files in-place.
3. **Verification**: Run `./gradlew testDebugUnitTest` after every change and cover valid inputs, invalid/error paths, and state invariants.

## Feature & Component Index

- [App Scaffold](features/APP_SCAFFOLD.md)
