package com.composeuikit.feature.charts

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.dp
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewContainer

@Composable
fun BarChart(
    data: List<ChartDataPoint>,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1000))
    }

    val barColor = MaterialTheme.colorScheme.primary
    val secondaryBar = MaterialTheme.colorScheme.secondary

    Canvas(modifier = modifier.fillMaxWidth().height(200.dp)) {
        if (data.isEmpty()) return@Canvas
        val maxValue = data.maxOf { it.value }
        val barWidth = size.width / data.size * 0.6f
        val spacing = size.width / data.size

        data.forEachIndexed { index, point ->
            val barHeight = (point.value / maxValue) * size.height * 0.85f * progress.value
            val left = index * spacing + (spacing - barWidth) / 2f
            val top = size.height - barHeight
            drawRoundRect(
                color = if (index % 2 == 0) barColor else secondaryBar,
                topLeft = Offset(left, top),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(8f, 8f),
            )
        }
    }
}

@AppPreview
@Composable
private fun BarChartPreview() {
    PreviewContainer {
        BarChart(
            data = listOf(
                ChartDataPoint("Jan", 30f),
                ChartDataPoint("Feb", 55f),
                ChartDataPoint("Mar", 45f),
                ChartDataPoint("Apr", 70f),
            ),
        )
    }
}
