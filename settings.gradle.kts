pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Compose-UI-Kit"
include(":app")
include(":core")
include(":core-ui")
include(":feature-auth")
include(":feature-profile")
include(":feature-dashboard")
include(":feature-components")
include(":feature-charts")
include(":feature-charts-showcase")
include(":feature-bottomsheets-showcase")
include(":feature-material3-showcase")
include(":feature-dialogs-showcase")
include(":feature-navigation-showcase")
