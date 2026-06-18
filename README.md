# Compose-UI-Kit Showcase

<p align="center">
  <strong>A premium Jetpack Compose UI component library, Material 3 catalog, and interactive showcase for modern Android applications.</strong>
</p>

<p align="center">
  <a href="https://opensource.org/licenses/MIT"><img src="https://img.shields.io/badge/License-MIT-blue.svg" alt="License: MIT"/></a>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"/></a>
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.02.01-4285F4?logo=jetpackcompose&logoColor=white" alt="Compose"/>
  <img src="https://img.shields.io/badge/Material%203-Enabled-6750A4" alt="Material 3"/>
  <img src="https://img.shields.io/badge/Min%20SDK-24-green" alt="Min SDK"/>
  <img src="https://img.shields.io/badge/Architecture-MVVM%20%2B%20Clean-orange" alt="Architecture"/>
  <img src="https://img.shields.io/badge/Showcase%20Screens-100%2B-brightgreen" alt="Screens"/>
</p>

---

## Compose UI Kit V2

V2 transforms the project into a **complete Jetpack Compose Showcase Repository** — a one-stop reference for Material 3, charts, dialogs, bottom sheets, and navigation patterns used by professional Android teams.

### Showcase Inventory

| Category | Count | Module |
|----------|------:|--------|
| Reusable Components | 40+ | `:core-ui` |
| Chart Screens | 31 | `:feature-charts-showcase` |
| Chart Dashboards | 4 | `:feature-charts-showcase` |
| Material 3 Demos | 18+ | `:feature-material3-showcase` |
| Dialog Variations | 14 | `:feature-dialogs-showcase` |
| Bottom Sheet Types | 11 | `:feature-bottomsheets-showcase` |
| Navigation Patterns | 5 | `:feature-navigation-showcase` |
| Auth & Profile Screens | 10 | `:feature-auth`, `:feature-profile` |
| Premium App Screens | 11+ | `:feature-dashboard` |

| Chart Types | Variations |
|-------------|------------|
| Bar Charts | Vertical, Horizontal, Grouped, Stacked, Rounded, Animated, Gradient |
| Pie Charts | Basic, Animated, Donut, Interactive, Gradient, Revenue |
| Line Charts | Single, Multi, Curved, Animated, Stock, Weather |
| Area Charts | Basic, Gradient, Multi, Animated |
| Column Charts | Basic, Multi, Animated, Rounded |

| Dialog Types | Variations |
|--------------|------------|
| Standard | Success, Error, Warning, Info |
| Advanced | Delete, Exit, Logout, Payment, Rating, Feedback |
| Custom | Glassmorphism, Animated, Lottie, Full Screen |

| Bottom Sheet Types | Variations |
|--------------------|------------|
| Modal | Confirmation, Action, Profile, Filter, Sort |
| Persistent | Music Player, Shopping Cart, Chat Actions |
| Draggable | Maps Style, Delivery Tracking, Ride Booking |

---

## Architecture

```
Compose-UI-Kit/
├── app/                           # Shell, navigation, Hilt entry
├── core/                          # Domain, repos, Room demo, DI
├── core-ui/                       # Design system + reusable components
├── feature-auth/                  # Auth flow screens
├── feature-profile/               # Profile & settings
├── feature-dashboard/             # Premium app screens
├── feature-components/            # Component library showcase
├── feature-charts/                # Base chart primitives
├── feature-charts-showcase/       # 📊 Full chart catalog (V2)
├── feature-bottomsheets-showcase/ # 📋 Bottom sheet catalog (V2)
├── feature-material3-showcase/      # 🎨 Material 3 catalog (V2)
├── feature-dialogs-showcase/      # 💬 Dialog catalog (V2)
└── feature-navigation-showcase/   # 🧭 Navigation patterns (V2)
```

```mermaid
graph TB
    subgraph App
        APP[app]
    end
    subgraph Showcases V2
        CS[feature-charts-showcase]
        BS[feature-bottomsheets-showcase]
        M3[feature-material3-showcase]
        DL[feature-dialogs-showcase]
        NV[feature-navigation-showcase]
    end
    subgraph Features
        FA[feature-auth]
        FD[feature-dashboard]
        FC[feature-components]
    end
    subgraph Foundation
        CUI[core-ui]
        CORE[core]
    end
    APP --> Showcases V2 & Features
    Showcases V2 --> CUI --> CORE
    Features --> CUI
```

Each showcase module exposes a `NavGraphBuilder` extension (`chartsShowcaseGraph`, `material3ShowcaseGraph`, etc.) composed into the app `NavHost`.

---

## Getting Started

```bash
git clone https://github.com/yourusername/Compose-UI-Kit.git
cd Compose-UI-Kit
./gradlew assembleDebug
```

Open in Android Studio → Run `:app` on API 24+.

### Explore the Showcase

After auth/onboarding, the **Showcase Home** landing page provides access to:

- **Charts** — 31 individual chart screens with 5 color palettes
- **Material 3** — TopAppBars, FABs, NavigationBar, theme tokens
- **Dialogs** — 14 dialog variations with glass & animation effects
- **Bottom Sheets** — Modal, persistent & draggable patterns
- **Navigation** — Nested graphs, drawer, multi-module routing
- **Components** — 40+ reusable composables

---

## Component Gallery

<details>
<summary><strong>Buttons & Inputs</strong></summary>

`PrimaryButton` · `GradientButton` · `LoadingButton` · `AnimatedButton` · `SearchField` · `PasswordField` · `OtpField` · `ValidationField`

</details>

<details>
<summary><strong>Cards & Effects</strong></summary>

`StatsCard` · `GlassmorphismCard` · `NeumorphismCard` · `DashboardCard` · `ProductCard` · Shimmer · Skeleton loaders

</details>

<details>
<summary><strong>Charts (Canvas API)</strong></summary>

Animated bar/line/pie/area charts with Material You, Finance, Neon, Ocean & Sunset palettes. Tap-to-select tooltips on line charts.

</details>

---

## Tech Stack

Kotlin · Jetpack Compose · Material 3 · Compose BOM · Navigation Compose · Hilt · Coroutines · StateFlow · Coil · Lottie · Room · Detekt · Ktlint · GitHub Actions CI

---

## Screenshots & GIFs

> Add captures to `docs/assets/` after running the app.

| Home | Charts | Material 3 | Dialogs |
|------|--------|------------|---------|
| `docs/assets/screenshots/home.png` | `docs/assets/screenshots/charts.png` | `docs/assets/screenshots/material3.png` | `docs/assets/screenshots/dialogs.png` |

| GIF: Splash | GIF: Chart Animation | GIF: Bottom Sheet |
|-------------|---------------------|-------------------|
| `docs/assets/gifs/splash.gif` | `docs/assets/gifs/charts.gif` | `docs/assets/gifs/sheet.gif` |

---

## Testing & Quality

```bash
./gradlew test                    # Unit tests
./gradlew connectedAndroidTest    # Compose UI tests
./gradlew detekt ktlintCheck      # Static analysis
./gradlew assembleDebug           # Build
```

---

## Roadmap

- [ ] Maven Central publish for `:core-ui`
- [ ] Paparazzi screenshot tests
- [ ] Compose Multiplatform shared components
- [ ] Interactive Storybook-style catalog
- [ ] Figma design kit

---

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). PRs welcome for new showcase screens and components.

---

## License

[MIT License](LICENSE)

---

<p align="center">
  Built with Jetpack Compose · Designed as a Material 3 learning hub & recruiter portfolio showcase
</p>
