# Contributing to Compose UI Kit

Thank you for your interest in contributing! This project aims to be a premium, production-quality Jetpack Compose design system showcase.

## Getting Started

1. Fork the repository
2. Clone your fork locally
3. Open the project in Android Studio (Ladybug or newer recommended)
4. Sync Gradle and run the `:app` module

## Development Guidelines

### Architecture

- Follow **MVVM** with unidirectional data flow
- Place domain logic in `:core`
- Place reusable UI in `:core-ui`
- Feature screens live in `:feature-*` modules
- Use **Hilt** for dependency injection
- Expose UI state via **StateFlow**

### Code Style

- Run `./gradlew ktlintFormat` before committing
- Run `./gradlew detekt` to catch static analysis issues
- Add `@AppPreview` annotations with light/dark/device previews
- Avoid hardcoded values — use `AppDimens`, `AppTheme`, and design tokens
- Write KDoc for public APIs

### Adding Components

1. Create composable in `core-ui/src/main/java/.../components/`
2. Add previews using `PreviewContainer` or `PreviewScreen`
3. Showcase the component in `ComponentsShowcaseScreen`
4. Update README feature table

### Adding Screens

1. Create screen + ViewModel in appropriate `feature-*` module
2. Register route in `AppRoutes` and `AppNavigation`
3. Add preview composable

## Pull Request Process

1. Create a feature branch from `main`
2. Ensure CI passes locally: `./gradlew detekt ktlintCheck test assembleDebug`
3. Write a clear PR description with screenshots for UI changes
4. Request review

## Code of Conduct

Be respectful, constructive, and collaborative. We're building something recruiters and teams will be proud to showcase.
