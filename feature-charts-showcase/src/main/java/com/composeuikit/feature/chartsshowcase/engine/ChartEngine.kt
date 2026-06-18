package com.composeuikit.feature.chartsshowcase.engine

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.composeuikit.core.model.ChartDataPoint
import kotlin.math.min

internal fun DrawScope.drawGridLines(color: Color, lines: Int = 4) {
    repeat(lines) { i ->
        val y = size.height * i / (lines - 1).coerceAtLeast(1)
        drawLine(color, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
    }
}

internal fun buildLinePath(
    data: List<ChartDataPoint>,
    width: Float,
    height: Float,
    progress: Float = 1f,
    curved: Boolean = false,
): Path {
    if (data.isEmpty()) return Path()
    val max = data.maxOf { it.value }.coerceAtLeast(1f)
    val stepX = width / (data.size - 1).coerceAtLeast(1)
    val visibleCount = (data.size * progress).toInt().coerceAtLeast(1)
    val path = Path()
    data.take(visibleCount).forEachIndexed { index, point ->
        val x = index * stepX
        val y = height - (point.value / max) * height * 0.85f
        if (index == 0) path.moveTo(x, y) else if (curved && index > 0) {
            val prevX = (index - 1) * stepX
            val prevY = height - (data[index - 1].value / max) * height * 0.85f
            val cx = (prevX + x) / 2f
            path.cubicTo(cx, prevY, cx, y, x, y)
        } else {
            path.lineTo(x, y)
        }
    }
    return path
}

internal fun DrawScope.drawVerticalBars(
    data: List<ChartDataPoint>,
    colors: List<Color>,
    progress: Float = 1f,
    rounded: Boolean = true,
    barWidthRatio: Float = 0.6f,
) {
    if (data.isEmpty()) return
    val max = data.maxOf { it.value }.coerceAtLeast(1f)
    val spacing = size.width / data.size
    val barWidth = spacing * barWidthRatio
    data.forEachIndexed { index, point ->
        val barHeight = (point.value / max) * size.height * 0.85f * progress
        val left = index * spacing + (spacing - barWidth) / 2f
        val top = size.height - barHeight
        if (rounded) {
            drawRoundRect(
                color = colors[index % colors.size],
                topLeft = Offset(left, top),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f),
            )
        } else {
            drawRect(colors[index % colors.size], topLeft = Offset(left, top), size = androidx.compose.ui.geometry.Size(barWidth, barHeight))
        }
    }
}

internal fun DrawScope.drawHorizontalBars(
    data: List<ChartDataPoint>,
    colors: List<Color>,
    progress: Float = 1f,
) {
    if (data.isEmpty()) return
    val max = data.maxOf { it.value }.coerceAtLeast(1f)
    val spacing = size.height / data.size
    val barHeight = spacing * 0.6f
    data.forEachIndexed { index, point ->
        val barWidth = (point.value / max) * size.width * 0.85f * progress
        val top = index * spacing + (spacing - barHeight) / 2f
        drawRoundRect(
            color = colors[index % colors.size],
            topLeft = Offset(0f, top),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(8f, 8f),
        )
    }
}

internal fun DrawScope.drawPieSlices(
    data: List<ChartDataPoint>,
    colors: List<Color>,
    progress: Float = 1f,
    donut: Boolean = false,
    selectedIndex: Int = -1,
) {
    if (data.isEmpty()) return
    val total = data.sumOf { it.value.toDouble() }.toFloat().coerceAtLeast(1f)
    var startAngle = -90f
    val radius = min(size.width, size.height) / 2f * 0.9f
    val center = Offset(size.width / 2f, size.height / 2f)
    data.forEachIndexed { index, point ->
        val sweep = (point.value / total) * 360f * progress
        val extra = if (index == selectedIndex) 8f else 0f
        val dir = Math.toRadians((startAngle + sweep / 2).toDouble())
        val offset = Offset((Math.cos(dir) * extra).toFloat(), (Math.sin(dir) * extra).toFloat())
        drawArc(
            color = colors[index % colors.size],
            startAngle = startAngle,
            sweepAngle = sweep,
            useCenter = true,
            topLeft = Offset(center.x - radius + offset.x, center.y - radius + offset.y),
            size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
        )
        startAngle += sweep
    }
}

internal fun DrawScope.drawDonutChart(
    data: List<ChartDataPoint>,
    colors: List<Color>,
    surfaceColor: Color,
    progress: Float = 1f,
    selectedIndex: Int = -1,
) {
    drawPieSlices(data, colors, progress, donut = false, selectedIndex = selectedIndex)
    drawCircle(surfaceColor, min(size.width, size.height) / 2f * 0.5f, Offset(size.width / 2f, size.height / 2f))
}

internal fun DrawScope.drawAreaChart(
    data: List<ChartDataPoint>,
    color: Color,
    progress: Float = 1f,
    curved: Boolean = false,
) {
    if (data.isEmpty()) return
    val max = data.maxOf { it.value }.coerceAtLeast(1f)
    val stepX = size.width / (data.size - 1).coerceAtLeast(1)
    val visible = (data.size * progress).toInt().coerceAtLeast(1)
    val linePath = buildLinePath(data.take(visible), size.width, size.height, 1f, curved)
    val areaPath = Path().apply {
        addPath(linePath)
        lineTo((visible - 1) * stepX, size.height)
        lineTo(0f, size.height)
        close()
    }
    drawPath(areaPath, Brush.verticalGradient(listOf(color.copy(alpha = 0.6f), color.copy(alpha = 0.05f))))
    drawPath(linePath, color, style = Stroke(width = 3f, cap = StrokeCap.Round))
}

internal fun DrawScope.drawGradientBars(
    data: List<ChartDataPoint>,
    gradientColors: List<Color>,
    progress: Float = 1f,
) {
    if (data.isEmpty()) return
    val max = data.maxOf { it.value }.coerceAtLeast(1f)
    val spacing = size.width / data.size
    val barWidth = spacing * 0.6f
    data.forEachIndexed { index, point ->
        val barHeight = (point.value / max) * size.height * 0.85f * progress
        val left = index * spacing + (spacing - barWidth) / 2f
        val top = size.height - barHeight
        drawRoundRect(
            brush = Brush.verticalGradient(gradientColors, startY = top, endY = size.height),
            topLeft = Offset(left, top),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f),
        )
    }
}

internal fun sampleWeeklyData(): List<ChartDataPoint> = listOf(
    ChartDataPoint("Mon", 42f), ChartDataPoint("Tue", 58f), ChartDataPoint("Wed", 45f),
    ChartDataPoint("Thu", 72f), ChartDataPoint("Fri", 65f), ChartDataPoint("Sat", 80f), ChartDataPoint("Sun", 55f),
)

internal fun sampleGroupedData(): List<List<ChartDataPoint>> = listOf(
    listOf(ChartDataPoint("Q1", 30f), ChartDataPoint("Q2", 45f), ChartDataPoint("Q3", 38f), ChartDataPoint("Q4", 52f)),
    listOf(ChartDataPoint("Q1", 25f), ChartDataPoint("Q2", 40f), ChartDataPoint("Q3", 48f), ChartDataPoint("Q4", 60f)),
)

internal fun sampleMultiLine(): List<List<ChartDataPoint>> = listOf(
    sampleWeeklyData(),
    listOf(ChartDataPoint("Mon", 30f), ChartDataPoint("Tue", 42f), ChartDataPoint("Wed", 55f),
        ChartDataPoint("Thu", 48f), ChartDataPoint("Fri", 62f), ChartDataPoint("Sat", 70f), ChartDataPoint("Sun", 45f)),
)
