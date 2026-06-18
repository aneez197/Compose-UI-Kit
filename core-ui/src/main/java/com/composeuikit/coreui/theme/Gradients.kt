package com.composeuikit.coreui.theme

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object AppGradients {
    val primary = Brush.linearGradient(
        colors = listOf(GradientStart, GradientMid, GradientEnd),
        start = Offset.Zero,
        end = Offset(800f, 800f),
    )

    val sunset = Brush.linearGradient(
        colors = listOf(AccentOrange, AccentPink, AccentPurple),
    )

    val ocean = Brush.linearGradient(
        colors = listOf(PrimaryBlue, SecondaryTeal),
    )

    val darkSurface = Brush.verticalGradient(
        colors = listOf(Neutral900, Neutral950),
    )

    fun radial(center: Color, edge: Color) = Brush.radialGradient(
        colors = listOf(center, edge),
    )
}

/**
 * Animated gradient brush that shifts colors over time.
 */
@Composable
fun rememberAnimatedGradientBrush(
    colors: List<Color> = listOf(GradientStart, GradientMid, GradientEnd),
    durationMillis: Int = 3000,
): Brush {
    val transition = rememberInfiniteTransition(label = "gradient")
    val offset by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "gradientOffset",
    )
    return Brush.linearGradient(
        colors = colors,
        start = Offset(offset, 0f),
        end = Offset(offset + 500f, 500f),
    )
}
