# Architecture Guide

## Overview

Compose UI Kit follows **Clean Architecture-inspired** layering with a pragmatic, portfolio-friendly structure optimized for modular Compose development.

## Layers

### 1. Domain (`:core`)

- **Models** — Immutable data classes (`User`, `DashboardMetric`, `ChartDataPoint`)
- **Repositories** — Interfaces with fake implementations for demo data
- **Sample Data** — `SampleDataGenerator` for previews and prototyping
- **Local Storage** — Room demo (`RecentSearchEntity`) showing persistence patterns
- **DI** — Hilt modules binding repositories and database

### 2. UI Foundation (`:core-ui`)

- **Theme Engine** — `AppTheme` with dynamic color, typography, shapes, dimens
- **Components** — Stateless, reusable composables with preview support
- **Animations** — Press effects, shimmer, animated gradients
- **Preview Utils** — `@AppPreview` annotation for light/dark/device previews

### 3. Features (`:feature-*`)

Each feature module owns its screens and ViewModels:

```
feature-auth/
  ├── AuthViewModel.kt      # StateFlow UI state
  ├── AuthScreens.kt        # Composable screens
  └── AuthNavigation.kt     # Nav graph extension
```

**MVVM Pattern:**

```kotlin
// ViewModel exposes immutable state
data class AuthUiState(val email: String, val isLoading: Boolean, ...)

// Screen collects state
val state by viewModel.uiState.collectAsState()
```

### 4. Application (`:app`)

- `@HiltAndroidApp` Application class
- `MainActivity` with `AppTheme` wrapper
- Root `NavHost` connecting auth flow → main app
- Bottom navigation scaffold for primary destinations

## Navigation

```
auth (nested)
  splash → onboarding → login ↔ register
                    ↓
              forgot_password
                    ↓
                   otp → main/home

main
  home | dashboards | components | profile
  + deep links to individual showcase screens
```

## Dependency Rules

```
app → feature-* → core-ui → core
feature-charts → core-ui → core
```

Features must not depend on each other. Shared UI goes in `core-ui`, shared logic in `core`.

## State Management

- **UI State** — Immutable data classes per screen
- **StateFlow** — Single source of truth in ViewModels
- **collectAsState()** — Compose integration
- **LaunchedEffect** — One-time loads and side effects

## Testing Strategy

| Layer | Test Type |
|-------|-----------|
| core | Unit tests for data generators |
| core-ui | Compose preview-driven development |
| features | ViewModel unit tests (extensible) |
| app | Compose UI instrumented tests |

## Scalability

Adding a new feature:

1. Create `:feature-new` module
2. Add to `settings.gradle.kts`
3. Implement screens + ViewModel
4. Register routes in `AppNavigation`
5. Add bottom nav or hub entry if needed
