package com.composeuikit.coreui.animation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import kotlinx.coroutines.launch

/**
 * Applies a spring-based press scale animation to interactive elements.
 */
fun Modifier.pressScaleEffect(
    pressedScale: Float = 0.96f,
): Modifier = composed {
    val scale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()
    graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }.pointerInput(Unit) {
        detectTapGestures(
            onPress = {
                scope.launch { scale.animateTo(pressedScale, spring(stiffness = Spring.StiffnessHigh)) }
                tryAwaitRelease()
                scope.launch { scale.animateTo(1f, spring(stiffness = Spring.StiffnessMedium)) }
            },
        )
    }
}

object AppAnimationSpecs {
    val defaultSpring = spring<Float>(dampingRatio = 0.8f, stiffness = Spring.StiffnessMedium)
    val bouncySpring = spring<Float>(dampingRatio = 0.6f, stiffness = Spring.StiffnessLow)
}
