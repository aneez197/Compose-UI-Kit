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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewContainer
import com.composeuikit.coreui.theme.AppDimens

@Composable
fun LineChart(
    data: List<ChartDataPoint>,
    modifier: Modifier = Modifier,
    animate: Boolean = true,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        if (animate) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(1200))
        } else {
            progress.snapTo(1f)
        }
    }

    val primaryColor = MaterialTheme.colorScheme.primary
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)

    Canvas(modifier = modifier.fillMaxWidth().height(200.dp)) {
        if (data.isEmpty()) return@Canvas
        val maxValue = data.maxOf { it.value }
        val stepX = size.width / (data.size - 1).coerceAtLeast(1)
        val path = Path()

        data.forEachIndexed { index, point ->
            val x = index * stepX
            val y = size.height - (point.value / maxValue) * size.height * 0.85f
            if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }

        val animatedPath = Path()
        data.forEachIndexed { index, point ->
            if (index / data.size.toFloat() <= progress.value) {
                val x = index * stepX
                val y = size.height - (point.value / maxValue) * size.height * 0.85f
                if (animatedPath.isEmpty) animatedPath.moveTo(x, y) else animatedPath.lineTo(x, y)
            }
        }

        drawPath(animatedPath, primaryColor, style = Stroke(width = 4f, cap = StrokeCap.Round))
        data.forEachIndexed { index, point ->
            val x = index * stepX
            val y = size.height - (point.value / maxValue) * size.height * 0.85f
            if (index / data.size.toFloat() <= progress.value) {
                drawCircle(primaryColor, radius = 6f, center = Offset(x, y))
            }
        }
        repeat(4) { i ->
            val y = size.height * i / 3f
            drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
        }
    }
}

@AppPreview
@Composable
private fun LineChartPreview() {
    PreviewContainer {
        LineChart(
            data = listOf(
                ChartDataPoint("Mon", 40f),
                ChartDataPoint("Tue", 65f),
                ChartDataPoint("Wed", 55f),
                ChartDataPoint("Thu", 80f),
                ChartDataPoint("Fri", 70f),
            ),
            modifier = Modifier.height(200.dp).fillMaxWidth(),
        )
    }
}
