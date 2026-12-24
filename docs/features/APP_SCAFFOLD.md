# App Scaffold

## Purpose
Initializes the Worth It Android application with a Jetpack Compose UI shell, Navigation 3 back-stack routing, and a repository-backed `MainScreenViewModel` following reactive `StateFlow` state management.

---

## 1. What It Gets (Inputs & Dependencies)

### Inputs & Parameters
- `MainActivity.onCreate(savedInstanceState: Bundle?)`: Android activity lifecycle entry point enabling edge-to-edge rendering.
- `MainScreen(onItemClick: (NavKey) -> Unit, modifier: Modifier, viewModel: MainScreenViewModel)`: Screen composable driven by `MainScreenViewModel`.

### Injected Dependencies & Services
- `DataRepository` (default implementation: `DefaultDataRepository`) exposing `val data: Flow<List<String>>`.
- `rememberNavBackStack(Main)` from `androidx.navigation3.runtime` for type-safe navigation state.

### State Preconditions
- None; `MainScreenViewModel.uiState` starts in `MainScreenUiState.Loading` and collects `DataRepository.data` while subscribed.

### Configuration
- `gradle/libs.versions.toml`: Central dependency and plugin version catalog (AGP `9.0.1`, Kotlin `2.3.20`, Compose BOM `2026.03.01`, Navigation 3 `1.0.1`).
- `app/build.gradle.kts`: App module configuration (`applicationId = "com.example.worthit"`, `minSdk = 24`, `compileSdk = 37`, `targetSdk = 37`, JVM 17).

---

## 2. Expected Behavior (Contracts & Side Effects)

### Execution Logic
1. `MainActivity` applies `WorthItTheme` and renders `MainNavigation()`.
2. `MainNavigation` initializes a Navigation 3 back stack at `Main` and routes to `MainScreen`.
3. `MainScreenViewModel` maps `DataRepository.data` to `MainScreenUiState.Success`, catches upstream exceptions into `MainScreenUiState.Error`, and exposes a `StateFlow<MainScreenUiState>` with `SharingStarted.WhileSubscribed(5000)`.
4. `MainScreen` renders a centered `CircularProgressIndicator` during `Loading`, displays greeting items and action button during `Success`, or renders the error message on `Error`.

### State Mutations & Persistence
- None in the baseline scaffold (`DefaultDataRepository` emits an in-memory list).

### Return Values & Output
- `MainScreenViewModel.uiState: StateFlow<MainScreenUiState>` emitting `Loading`, `Success(data)`, or `Error(throwable)`.

### Side Effects
- Edge-to-edge window configuration via `enableEdgeToEdge()`.

### Error Handling & Edge Cases
- Upstream `Flow` exceptions in `DataRepository.data` are caught in `MainScreenViewModel` and surfaced as `MainScreenUiState.Error(throwable)` instead of crashing the collector.

---

## 3. Tests Needed to Perform (Verification Suite)

### Unit Tests (`app/src/test/kotlin/com/example/worthit/ui/main/MainScreenViewModelTest.kt`)
- [x] Verify initial `uiState` is `MainScreenUiState.Loading`.
- [x] Verify `uiState` transitions from `Loading` to `Success` when `DataRepository` emits data.
- [x] Verify `uiState` transitions from `Loading` to `Error` when `DataRepository` throws an exception.

### UI / Instrumented Tests (`app/src/androidTest/kotlin/com/example/worthit/ui/main/MainScreenTest.kt`)
- [ ] Verify `MainScreen` renders `"Hello <item>!"` for each item in `FAKE_DATA` on an Android device/emulator.
