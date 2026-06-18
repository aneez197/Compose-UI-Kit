package com.composeuikit.feature.charts

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewContainer
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AccentOrange
import com.composeuikit.coreui.theme.AccentPink
import com.composeuikit.coreui.theme.AccentPurple
import com.composeuikit.coreui.theme.PrimaryBlue

@Composable
fun PieChart(
    data: List<ChartDataPoint>,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1400))
    }

    val colors = listOf(PrimaryBlue, AccentPurple, AccentPink, AccentOrange)
    val total = data.sumOf { it.value.toDouble() }.toFloat()

    Canvas(modifier = modifier.size(180.dp)) {
        var startAngle = -90f
        data.forEachIndexed { index, point ->
            val sweep = (point.value / total) * 360f * progress.value
            drawArc(
                color = colors[index % colors.size],
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = true,
            )
            startAngle += sweep
        }
    }
}

@Composable
fun AnalyticsCard(
    title: String,
    value: String,
    change: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier.padding(AppDimens.spaceLg)) {
        Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.headlineMedium)
        Text(change, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun AnimatedStatistic(
    label: String,
    targetValue: Int,
    modifier: Modifier = Modifier,
) {
    val animated = remember { Animatable(0f) }
    LaunchedEffect(targetValue) {
        animated.snapTo(0f)
        animated.animateTo(targetValue.toFloat(), tween(1500))
    }
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(animated.value.toInt().toString(), style = MaterialTheme.typography.displaySmall)
    }
}

@Composable
fun PieChartWithLegend(
    data: List<ChartDataPoint>,
    modifier: Modifier = Modifier,
) {
    val colors = listOf(PrimaryBlue, AccentPurple, AccentPink, AccentOrange)
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        PieChart(data)
        Column(verticalArrangement = Arrangement.spacedBy(AppDimens.spaceSm)) {
            data.forEachIndexed { index, point ->
                Row(horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceSm)) {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(colors[index % colors.size]),
                    )
                    Text("${point.label}: ${point.value.toInt()}%", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@AppPreview
@Composable
private fun PieChartPreview() {
    PreviewContainer {
        PieChart(
            data = listOf(
                ChartDataPoint("Mobile", 45f),
                ChartDataPoint("Desktop", 30f),
                ChartDataPoint("Tablet", 15f),
                ChartDataPoint("Other", 10f),
            ),
        )
    }
}
