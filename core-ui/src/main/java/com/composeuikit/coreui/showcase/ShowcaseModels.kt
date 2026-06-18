package com.composeuikit.coreui.showcase

import androidx.compose.ui.graphics.Color
import com.composeuikit.coreui.theme.AccentOrange
import com.composeuikit.coreui.theme.AccentPink
import com.composeuikit.coreui.theme.AccentPurple
import com.composeuikit.coreui.theme.GradientEnd
import com.composeuikit.coreui.theme.GradientStart
import com.composeuikit.coreui.theme.PrimaryBlue
import com.composeuikit.coreui.theme.SecondaryTeal
import com.composeuikit.coreui.theme.SuccessGreen

/**
 * Represents a navigable item in a showcase hub screen.
 */
data class ShowcaseEntry(
    val id: String,
    val title: String,
    val description: String,
    val route: String,
    val emoji: String = "",
)

/**
 * Color palettes for chart demonstrations.
 */
enum class ChartPalette(val label: String, val colors: List<Color>) {
    MaterialYou("Material You", listOf(PrimaryBlue, AccentPurple, SecondaryTeal, AccentPink, AccentOrange)),
    Finance("Finance", listOf(SuccessGreen, PrimaryBlue, Color(0xFF059669), Color(0xFF0EA5E9), Color(0xFF6366F1))),
    Neon("Neon", listOf(Color(0xFF00F5D4), Color(0xFFFF006E), Color(0xFF8338EC), Color(0xFFFB5607), Color(0xFF3A86FF))),
    Ocean("Ocean", listOf(Color(0xFF0077B6), Color(0xFF00B4D8), Color(0xFF90E0EF), Color(0xFF03045E), Color(0xFF48CAE4))),
    Sunset("Sunset", listOf(GradientStart, GradientEnd, AccentOrange, AccentPink, Color(0xFFFBBF24))),
}

enum class ShowcaseThemeMode(val label: String) {
    Light("Light"),
    Dark("Dark"),
    Dynamic("Dynamic"),
    Amoled("AMOLED"),
}
