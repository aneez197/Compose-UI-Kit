package com.composeuikit.coreui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Neutral50,
    primaryContainer = ColorTokens.primaryContainerLight,
    onPrimaryContainer = PrimaryBlueDark,
    secondary = SecondaryTeal,
    onSecondary = Neutral50,
    tertiary = AccentPurple,
    background = Neutral50,
    onBackground = Neutral900,
    surface = Neutral50,
    onSurface = Neutral900,
    surfaceVariant = Neutral100,
    onSurfaceVariant = Neutral600,
    error = ErrorRed,
    onError = Neutral50,
    outline = Neutral300,
)

private val DarkColorScheme = darkColorScheme(
    primary = ColorTokens.primaryDark,
    onPrimary = Neutral900,
    primaryContainer = PrimaryBlueDark,
    onPrimaryContainer = ColorTokens.primaryContainerDark,
    secondary = SecondaryTeal,
    onSecondary = Neutral900,
    tertiary = AccentPurple,
    background = Neutral950,
    onBackground = Neutral100,
    surface = Neutral900,
    onSurface = Neutral100,
    surfaceVariant = Neutral800,
    onSurfaceVariant = Neutral400,
    error = ErrorRed,
    onError = Neutral50,
    outline = Neutral700,
)

private object ColorTokens {
    val primaryContainerLight = androidx.compose.ui.graphics.Color(0xFFE0E7FF)
    val primaryDark = androidx.compose.ui.graphics.Color(0xFF818CF8)
    val primaryContainerDark = androidx.compose.ui.graphics.Color(0xFF312E81)
}

data class AppThemeConfig(
    val useDynamicColor: Boolean = true,
    val isDark: Boolean = false,
)

val LocalAppThemeConfig = staticCompositionLocalOf { AppThemeConfig() }

/**
 * Root theme composable with Material 3, dynamic color, and design tokens.
 */
@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(
        LocalAppThemeConfig provides AppThemeConfig(
            useDynamicColor = dynamicColor,
            isDark = darkTheme,
        ),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}
