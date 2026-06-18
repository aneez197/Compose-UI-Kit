# Compose-UI-Kit

<p align="center">
  <img src="docs/assets/banner.png" alt="Compose UI Kit Banner" width="800"/>
</p>

<p align="center">
  <strong>A premium Jetpack Compose UI component library and screen showcase for modern Android applications.</strong>
</p>

<p align="center">
  <a href="https://opensource.org/licenses/MIT"><img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT"/></a>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"/></a>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.02.01-4285F4?logo=jetpackcompose&logoColor=white" alt="Compose"/>
  <img src="https://img.shields.io/badge/Material%203-Enabled-6750A4" alt="Material 3"/>
  <img src="https://img.shields.io/badge/Min%20SDK-24-green" alt="Min SDK"/>
  <img src="https://img.shields.io/badge/Architecture-MVVM%20%2B%20Clean-orange" alt="Architecture"/>
</p>

---

## ✨ Features

| Category | Highlights |
|----------|------------|
| **Design System** | Typography, spacing, elevation, shapes, gradients, dynamic color |
| **Components** | 40+ polished composables — buttons, fields, cards, loaders, sheets, dialogs |
| **Screens** | Auth flow, profiles, 4 dashboards, chat, banking, crypto, food delivery & more |
| **Charts** | Animated line, bar, pie charts with Canvas APIs |
| **Architecture** | Multi-module, MVVM, Hilt DI, StateFlow, fake repositories |
| **Quality** | Detekt, Ktlint, Compose UI tests, GitHub Actions CI |
| **Theming** | Light/Dark mode, Material You dynamic color, responsive layouts |
| **Accessibility** | Semantic descriptions, proper touch targets, readable contrast |

---

## 📸 Screenshots

> Replace placeholders with your own captures after running the app.

<p align="center">
  <img src="docs/assets/screenshots/home.png" alt="Home Screen" width="200"/>
  <img src="docs/assets/screenshots/dashboard.png" alt="Dashboard" width="200"/>
  <img src="docs/assets/screenshots/components.png" alt="Components" width="200"/>
  <img src="docs/assets/screenshots/auth.png" alt="Auth" width="200"/>
</p>

### GIF Demos

| Splash & Onboarding | Finance Dashboard | Component Library |
|---------------------|-------------------|-------------------|
| `docs/assets/gifs/splash.gif` | `docs/assets/gifs/finance.gif` | `docs/assets/gifs/components.gif` |

---

## 🏗 Architecture

```
Compose-UI-Kit/
├── app/                    # Application shell, navigation, Hilt entry point
├── core/                   # Domain models, fake repos, Room demo, DI modules
├── core-ui/                # Design system + reusable composables
├── feature-auth/           # Splash, onboarding, login, register, OTP
├── feature-profile/        # Profile, edit, settings, activity
├── feature-dashboard/      # Dashboard & showcase screens
├── feature-components/     # Component library showcase
└── feature-charts/         # Canvas-based chart components
```

```mermaid
graph TB
    subgraph Presentation
        APP[app]
        FA[feature-auth]
        FP[feature-profile]
        FD[feature-dashboard]
        FC[feature-components]
        FCH[feature-charts]
    end
    subgraph UI
        CUI[core-ui]
    end
    subgraph Domain
        CORE[core]
    end
    APP --> FA & FP & FD & FC
    FA & FP & FD & FC & FCH --> CUI
    FA & FP & FD --> CORE
    FCH --> CUI & CORE
    CUI --> CORE
```

### Tech Stack

- **Kotlin** · **Jetpack Compose** · **Material 3** · **Compose BOM**
- **Navigation Compose** · **Hilt** · **Coroutines** · **StateFlow**
- **Coil 3** · **Lottie** · **Room** (demo) · **DataStore-ready**

---

## 🚀 Getting Started

### Prerequisites

- Android Studio Ladybug (2024.2.1) or newer
- JDK 17+
- Android SDK 36

### Installation

```bash
git clone https://github.com/yourusername/Compose-UI-Kit.git
cd Compose-UI-Kit
./gradlew assembleDebug
```

Open in Android Studio → Run `:app` on an emulator or device (API 24+).

### Dependency Setup

To use components in your own project, publish modules locally:

```bash
./gradlew :core-ui:publishToMavenLocal
```

Then add to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.composeuikit:core-ui:1.0.0")
}
```

---

## 📦 Module Overview

### `:core-ui` — Design System

```kotlin
AppTheme(darkTheme = isSystemInDarkTheme(), dynamicColor = true) {
    PrimaryButton("Get Started", onClick = { })
    StatsCard("Revenue", "$12,400", change = 15.3f)
    GlassmorphismCard { /* content */ }
}
```

**Theme files:** `AppTheme.kt` · `Color.kt` · `Type.kt` · `Shapes.kt` · `Dimens.kt` · `Gradients.kt`

### `:feature-auth` — Authentication Flow

Complete auth journey with MVVM:

- Splash → Onboarding → Login → Register → Forgot Password → OTP

### `:feature-charts` — Data Visualization

```kotlin
LineChart(data = chartPoints, animate = true)
BarChart(data = chartPoints)
PieChartWithLegend(data = segments)
AnimatedStatistic(label = "Users", targetValue = 12840)
```

---

## 🧩 Component Catalog

<details>
<summary><strong>Buttons</strong></summary>

- `PrimaryButton` · `SecondaryButton` · `GradientButton` · `LoadingButton`
- `AppIconButton` · `SocialLoginButton` · `OutlineButton` · `AnimatedButton`

</details>

<details>
<summary><strong>Text Fields</strong></summary>

- `SearchField` · `PasswordField` · `OtpField` · `ValidationField` · `ExpandableField`

</details>

<details>
<summary><strong>Cards & Effects</strong></summary>

- `ProfileCard` · `StatsCard` · `GlassmorphismCard` · `DashboardCard` · `ProductCard`
- `NeumorphismCard` · Animated gradients · Shimmer loading

</details>

<details>
<summary><strong>Navigation & Lists</strong></summary>

- `AppBottomNavigation` · `AnimatedTabLayout` · `ExpandableListItem`
- `SwipeActionListItem` · `ProductGrid` · `ChatList`

</details>

---

## 🧪 Testing

```bash
# Unit tests
./gradlew test

# Compose UI tests
./gradlew connectedAndroidTest

# Static analysis
./gradlew detekt ktlintCheck
```

---

## 🗺 Roadmap

- [ ] Publish `:core-ui` to Maven Central
- [ ] Add Compose Multiplatform shared components
- [ ] Widget samples (Glance)
- [ ] Screenshot testing with Paparazzi
- [ ] Storybook-style interactive catalog
- [ ] Figma design kit export

---

## 🤝 Contributing

We welcome contributions! See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

1. Fork the repo
2. Create your feature branch
3. Run `./gradlew detekt ktlintCheck test assembleDebug`
4. Submit a pull request

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

<p align="center">
  Built with ❤️ using Jetpack Compose · Designed for teams who ship beautiful Android apps
</p>
