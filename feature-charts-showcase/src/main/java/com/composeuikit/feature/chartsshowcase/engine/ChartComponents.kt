package com.composeuikit.feature.chartsshowcase.engine

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.composeuikit.core.model.ChartDataPoint
import com.composeuikit.coreui.showcase.ChartPalette

@Composable
fun VerticalBarChart(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    animate: Boolean = true,
    rounded: Boolean = true,
) {
    val progress = remember { Animatable(0f) }
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
    LaunchedEffect(data, animate) {
        if (animate) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(1000))
        } else {
            progress.snapTo(1f)
        }
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        drawGridLines(gridColor)
        drawVerticalBars(data, palette.colors, progress.value, rounded = rounded)
    }
}

@Composable
fun HorizontalBarChart(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    animate: Boolean = true,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data, animate) {
        if (animate) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(1000))
        } else {
            progress.snapTo(1f)
        }
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        drawHorizontalBars(data, palette.colors, progress.value)
    }
}

@Composable
fun GroupedBarChart(
    series: List<List<ChartDataPoint>>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(series) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1200))
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        val count = series.firstOrNull()?.size ?: return@Canvas
        val max = series.flatten().maxOfOrNull { it.value }?.coerceAtLeast(1f) ?: 1f
        val groupWidth = size.width / count
        series.forEachIndexed { sIndex, group ->
            val barWidth = groupWidth * 0.25f
            group.forEachIndexed { index, point ->
                val barHeight = (point.value / max) * size.height * 0.85f * progress.value
                val left = index * groupWidth + sIndex * barWidth + groupWidth * 0.15f
                drawRoundRect(
                    color = palette.colors[sIndex % palette.colors.size],
                    topLeft = Offset(left, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(6f, 6f),
                )
            }
        }
    }
}

@Composable
fun StackedBarChart(
    series: List<List<ChartDataPoint>>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(series) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1200))
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        val count = series.firstOrNull()?.size ?: return@Canvas
        val totals = (0 until count).map { i ->
            series.sumOf { it.getOrNull(i)?.value?.toDouble() ?: 0.0 }.toFloat()
        }
        val max = totals.maxOrNull()?.coerceAtLeast(1f) ?: 1f
        val barWidth = size.width / count * 0.5f
        (0 until count).forEach { index ->
            var yOffset = size.height
            series.forEachIndexed { sIndex, group ->
                val value = group.getOrNull(index)?.value ?: 0f
                val h = (value / max) * size.height * 0.85f * progress.value
                yOffset -= h
                drawRect(
                    palette.colors[sIndex % palette.colors.size],
                    topLeft = Offset(index * size.width / count + barWidth * 0.25f, yOffset),
                    size = Size(barWidth, h),
                )
            }
        }
    }
}

@Composable
fun GradientBarChart(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1000))
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        drawGradientBars(data, palette.colors, progress.value)
    }
}

@Composable
fun PieChartWithLegend(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    donut: Boolean = false,
    interactive: Boolean = false,
    animate: Boolean = true,
) {
    var selected by remember { mutableIntStateOf(-1) }
    val progress = remember { Animatable(0f) }
    val surfaceColor = MaterialTheme.colorScheme.surface
    LaunchedEffect(data) {
        if (animate) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(1400))
        } else {
            progress.snapTo(1f)
        }
    }
    val total = data.sumOf { it.value.toDouble() }.toFloat().coerceAtLeast(1f)
    Column(modifier) {
        Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
            Canvas(
                Modifier
                    .size(180.dp)
                    .then(
                        if (interactive) {
                            Modifier.pointerInput(data) {
                                detectTapGestures { selected = (selected + 1) % data.size }
                            }
                        } else {
                            Modifier
                        },
                    ),
            ) {
                if (donut) {
                    drawDonutChart(data, palette.colors, surfaceColor, progress.value, selected)
                } else {
                    drawPieSlices(data, palette.colors, progress.value, selectedIndex = selected)
                }
            }
        }
        data.forEachIndexed { index, point ->
            Row(
                Modifier.padding(vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(palette.colors[index % palette.colors.size]),
                )
                Text(
                    " ${point.label}: ${"%.0f".format(point.value / total * 100)}%",
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(start = 8.dp),
                )
            }
        }
    }
}

@Composable
fun LineChartAdvanced(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    curved: Boolean = false,
    animate: Boolean = true,
    showPoints: Boolean = true,
) {
    val progress = remember { Animatable(0f) }
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
    LaunchedEffect(data) {
        if (animate) {
            progress.snapTo(0f)
            progress.animateTo(1f, tween(1200))
        } else {
            progress.snapTo(1f)
        }
    }
    var tooltipIndex by remember { mutableIntStateOf(-1) }
    Box(modifier.fillMaxWidth().height(220.dp)) {
        Canvas(
            Modifier
                .fillMaxWidth()
                .height(220.dp)
                .pointerInput(data) {
                    detectTapGestures { offset ->
                        val step = size.width.toFloat() / (data.size - 1).coerceAtLeast(1)
                        tooltipIndex = (offset.x / step).toInt().coerceIn(0, data.lastIndex)
                    }
                },
        ) {
            drawGridLines(gridColor)
            val path = buildLinePath(data, size.width, size.height, progress.value, curved)
            drawPath(path, palette.colors.first(), style = Stroke(4f, cap = StrokeCap.Round))
            if (showPoints) {
                val max = data.maxOf { it.value }.coerceAtLeast(1f)
                val stepX = size.width / (data.size - 1).coerceAtLeast(1)
                data.forEachIndexed { i, p ->
                    if (i / data.size.toFloat() <= progress.value) {
                        val x = i * stepX
                        val y = size.height - (p.value / max) * size.height * 0.85f
                        drawCircle(palette.colors.first(), 6f, Offset(x, y))
                    }
                }
            }
        }
        if (tooltipIndex in data.indices) {
            Text(
                "${data[tooltipIndex].label}: ${data[tooltipIndex].value.toInt()}",
                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
                style = MaterialTheme.typography.labelMedium,
                color = palette.colors.first(),
            )
        }
    }
}

@Composable
fun MultiLineChart(
    series: List<List<ChartDataPoint>>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
) {
    val progress = remember { Animatable(0f) }
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
    LaunchedEffect(series) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1200))
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        drawGridLines(gridColor)
        val max = series.flatten().maxOfOrNull { it.value }?.coerceAtLeast(1f) ?: 1f
        series.forEachIndexed { sIndex, data ->
            val path = Path()
            val stepX = size.width / (data.size - 1).coerceAtLeast(1)
            data.forEachIndexed { i, p ->
                val x = i * stepX
                val y = size.height - (p.value / max) * size.height * 0.85f
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(path, palette.colors[sIndex % palette.colors.size], style = Stroke(3f, cap = StrokeCap.Round))
        }
    }
}

@Composable
fun AreaChartView(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    curved: Boolean = false,
) {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(1200))
    }
    Canvas(modifier.fillMaxWidth().height(220.dp)) {
        drawAreaChart(data, palette.colors.first(), progress.value, curved)
    }
}

@Composable
fun ColumnChartView(
    data: List<ChartDataPoint>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
    rounded: Boolean = true,
) {
    VerticalBarChart(data, palette, modifier, rounded = rounded)
}

@Composable
fun MultiAreaChart(
    series: List<List<ChartDataPoint>>,
    palette: ChartPalette,
    modifier: Modifier = Modifier,
) {
    series.forEachIndexed { index, data ->
        AreaChartView(data, palette, modifier, curved = true)
    }
}
