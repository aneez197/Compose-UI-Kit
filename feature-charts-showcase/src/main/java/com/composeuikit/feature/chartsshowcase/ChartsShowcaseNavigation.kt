package com.composeuikit.feature.chartsshowcase

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.showcase.ChartPalette
import com.composeuikit.coreui.showcase.ShowcaseEntry
import com.composeuikit.coreui.showcase.ShowcaseHubScreen
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.feature.chartsshowcase.engine.AreaChartView
import com.composeuikit.feature.chartsshowcase.engine.ColumnChartView
import com.composeuikit.feature.chartsshowcase.engine.GradientBarChart
import com.composeuikit.feature.chartsshowcase.engine.GroupedBarChart
import com.composeuikit.feature.chartsshowcase.engine.HorizontalBarChart
import com.composeuikit.feature.chartsshowcase.engine.LineChartAdvanced
import com.composeuikit.feature.chartsshowcase.engine.MultiLineChart
import com.composeuikit.feature.chartsshowcase.engine.PieChartWithLegend
import com.composeuikit.feature.chartsshowcase.engine.StackedBarChart
import com.composeuikit.feature.chartsshowcase.engine.VerticalBarChart
import com.composeuikit.feature.chartsshowcase.engine.sampleGroupedData
import com.composeuikit.feature.chartsshowcase.engine.sampleMultiLine
import com.composeuikit.feature.chartsshowcase.engine.sampleWeeklyData
import com.composeuikit.feature.chartsshowcase.screens.ChartDashboardScreens

private val chartCategories = listOf(
    ShowcaseEntry("bar", "Bar Charts", "7 bar chart variations", ChartsShowcaseRoutes.BAR_HUB, "📊"),
    ShowcaseEntry("pie", "Pie Charts", "6 pie & donut charts", ChartsShowcaseRoutes.PIE_HUB, "🥧"),
    ShowcaseEntry("line", "Line Charts", "6 line chart styles", ChartsShowcaseRoutes.LINE_HUB, "📈"),
    ShowcaseEntry("area", "Area Charts", "4 gradient area charts", ChartsShowcaseRoutes.AREA_HUB, "🌊"),
    ShowcaseEntry("column", "Column Charts", "4 column chart types", ChartsShowcaseRoutes.COLUMN_HUB, "📶"),
    ShowcaseEntry("dash", "Dashboards", "Finance, Crypto, Fitness, Analytics", ChartsShowcaseRoutes.DASHBOARD_HUB, "🎯"),
)

fun NavGraphBuilder.chartsShowcaseGraph(navController: NavHostController) {
    composable(ChartsShowcaseRoutes.ROOT) {
        ShowcaseHubScreen(
            title = "Chart Showcase",
            subtitle = "Animated Canvas charts with theme palettes",
            entries = chartCategories,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    composable(ChartsShowcaseRoutes.BAR_HUB) {
        ShowcaseHubScreen(
            title = "Bar Charts",
            subtitle = "Vertical, horizontal, grouped, stacked & more",
            entries = barEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    chartScreen(ChartsShowcaseRoutes.BAR_VERTICAL, "Vertical Bar Chart", navController) { palette ->
        VerticalBarChart(sampleWeeklyData(), palette)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_HORIZONTAL, "Horizontal Bar Chart", navController) { palette ->
        HorizontalBarChart(sampleWeeklyData(), palette)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_GROUPED, "Grouped Bar Chart", navController) { palette ->
        GroupedBarChart(sampleGroupedData(), palette)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_STACKED, "Stacked Bar Chart", navController) { palette ->
        StackedBarChart(sampleGroupedData(), palette)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_ROUNDED, "Rounded Bar Chart", navController) { palette ->
        VerticalBarChart(sampleWeeklyData(), palette, rounded = true)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_ANIMATED, "Animated Bar Chart", navController) { palette ->
        VerticalBarChart(sampleWeeklyData(), palette, animate = true)
    }
    chartScreen(ChartsShowcaseRoutes.BAR_GRADIENT, "Gradient Bar Chart", navController) { palette ->
        GradientBarChart(sampleWeeklyData(), palette)
    }

    composable(ChartsShowcaseRoutes.PIE_HUB) {
        ShowcaseHubScreen(
            title = "Pie Charts",
            subtitle = "Interactive pie & donut charts",
            entries = pieEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    chartScreen(ChartsShowcaseRoutes.PIE_BASIC, "Basic Pie Chart", navController) { p ->
        PieChartWithLegend(SampleDataGenerator.pieChartData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.PIE_ANIMATED, "Animated Pie Chart", navController) { p ->
        PieChartWithLegend(SampleDataGenerator.pieChartData(), p, animate = true)
    }
    chartScreen(ChartsShowcaseRoutes.PIE_DONUT, "Donut Chart", navController) { p ->
        PieChartWithLegend(SampleDataGenerator.pieChartData(), p, donut = true)
    }
    chartScreen(ChartsShowcaseRoutes.PIE_INTERACTIVE, "Interactive Pie Chart", navController) { p ->
        PieChartWithLegend(SampleDataGenerator.pieChartData(), p, interactive = true)
    }
    chartScreen(ChartsShowcaseRoutes.PIE_GRADIENT, "Gradient Pie Chart", navController) { p ->
        PieChartWithLegend(SampleDataGenerator.pieChartData(), ChartPalette.Sunset)
    }
    chartScreen(ChartsShowcaseRoutes.PIE_REVENUE, "Revenue Distribution", navController) { p ->
        PieChartWithLegend(
            listOf(
                com.composeuikit.core.model.ChartDataPoint("SaaS", 55f),
                com.composeuikit.core.model.ChartDataPoint("Services", 25f),
                com.composeuikit.core.model.ChartDataPoint("Hardware", 20f),
            ),
            ChartPalette.Finance,
        )
    }

    composable(ChartsShowcaseRoutes.LINE_HUB) {
        ShowcaseHubScreen(
            title = "Line Charts",
            subtitle = "Single, multi, curved & stock charts",
            entries = lineEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    chartScreen(ChartsShowcaseRoutes.LINE_SINGLE, "Single Line Chart", navController) { p ->
        LineChartAdvanced(sampleWeeklyData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.LINE_MULTI, "Multi Line Chart", navController) { p ->
        MultiLineChart(sampleMultiLine(), p)
    }
    chartScreen(ChartsShowcaseRoutes.LINE_CURVED, "Curved Line Chart", navController) { p ->
        LineChartAdvanced(sampleWeeklyData(), p, curved = true)
    }
    chartScreen(ChartsShowcaseRoutes.LINE_ANIMATED, "Animated Line Chart", navController) { p ->
        LineChartAdvanced(sampleWeeklyData(), p, animate = true)
    }
    chartScreen(ChartsShowcaseRoutes.LINE_STOCK, "Stock Market Chart", navController) { p ->
        LineChartAdvanced(SampleDataGenerator.chartData(12), ChartPalette.Finance, curved = true)
    }
    chartScreen(ChartsShowcaseRoutes.LINE_WEATHER, "Weather Trend Chart", navController) { p ->
        LineChartAdvanced(sampleWeeklyData(), ChartPalette.Ocean, curved = true)
    }

    composable(ChartsShowcaseRoutes.AREA_HUB) {
        ShowcaseHubScreen(
            title = "Area Charts",
            subtitle = "Gradient fills & smooth curves",
            entries = areaEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    chartScreen(ChartsShowcaseRoutes.AREA_BASIC, "Basic Area Chart", navController) { p ->
        AreaChartView(sampleWeeklyData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.AREA_GRADIENT, "Gradient Area Chart", navController) { p ->
        AreaChartView(sampleWeeklyData(), ChartPalette.Sunset, curved = true)
    }
    chartScreen(ChartsShowcaseRoutes.AREA_MULTI, "Multi Area Chart", navController) { p ->
        AreaChartView(sampleWeeklyData(), p, curved = true)
        AreaChartView(sampleMultiLine()[1], ChartPalette.Neon, curved = true)
    }
    chartScreen(ChartsShowcaseRoutes.AREA_ANIMATED, "Animated Area Chart", navController) { p ->
        AreaChartView(sampleWeeklyData(), p, curved = true)
    }

    composable(ChartsShowcaseRoutes.COLUMN_HUB) {
        ShowcaseHubScreen(
            title = "Column Charts",
            subtitle = "Column chart variations",
            entries = columnEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    chartScreen(ChartsShowcaseRoutes.COLUMN_BASIC, "Basic Column Chart", navController) { p ->
        ColumnChartView(sampleWeeklyData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.COLUMN_MULTI, "Multi Column Chart", navController) { p ->
        GroupedBarChart(sampleGroupedData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.COLUMN_ANIMATED, "Animated Column Chart", navController) { p ->
        ColumnChartView(sampleWeeklyData(), p)
    }
    chartScreen(ChartsShowcaseRoutes.COLUMN_ROUNDED, "Rounded Column Chart", navController) { p ->
        ColumnChartView(sampleWeeklyData(), p, rounded = true)
    }

    composable(ChartsShowcaseRoutes.DASHBOARD_HUB) {
        ShowcaseHubScreen(
            title = "Chart Dashboards",
            subtitle = "Complete data dashboards",
            entries = dashboardEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(ChartsShowcaseRoutes.DASH_FINANCE) { ChartDashboardScreens.FinanceDashboard { navController.popBackStack() } }
    composable(ChartsShowcaseRoutes.DASH_CRYPTO) { ChartDashboardScreens.CryptoDashboard { navController.popBackStack() } }
    composable(ChartsShowcaseRoutes.DASH_FITNESS) { ChartDashboardScreens.FitnessDashboard { navController.popBackStack() } }
    composable(ChartsShowcaseRoutes.DASH_ANALYTICS) { ChartDashboardScreens.AnalyticsDashboard { navController.popBackStack() } }
}

private fun NavGraphBuilder.chartScreen(
    route: String,
    title: String,
    navController: NavHostController,
    content: @Composable (ChartPalette) -> Unit,
) {
    composable(route) {
        var palette by remember { mutableStateOf(ChartPalette.MaterialYou) }
        ShowcaseScaffold(
            title = title,
            onBack = { navController.popBackStack() },
            documentation = "Canvas-based $title with animated entry, theme palette support, and tap interactions where applicable.",
            codeExample = "$title(data = chartData, palette = ChartPalette.${palette.name})",
            showPalettePicker = true,
            selectedPalette = palette,
            onPaletteChange = { palette = it },
        ) {
            content(palette)
        }
    }
}

private val barEntries = listOf(
    ShowcaseEntry("v", "Vertical Bar", "", ChartsShowcaseRoutes.BAR_VERTICAL),
    ShowcaseEntry("h", "Horizontal Bar", "", ChartsShowcaseRoutes.BAR_HORIZONTAL),
    ShowcaseEntry("g", "Grouped Bar", "", ChartsShowcaseRoutes.BAR_GROUPED),
    ShowcaseEntry("s", "Stacked Bar", "", ChartsShowcaseRoutes.BAR_STACKED),
    ShowcaseEntry("r", "Rounded Bar", "", ChartsShowcaseRoutes.BAR_ROUNDED),
    ShowcaseEntry("a", "Animated Bar", "", ChartsShowcaseRoutes.BAR_ANIMATED),
    ShowcaseEntry("gr", "Gradient Bar", "", ChartsShowcaseRoutes.BAR_GRADIENT),
)

private val pieEntries = listOf(
    ShowcaseEntry("b", "Basic Pie", "", ChartsShowcaseRoutes.PIE_BASIC),
    ShowcaseEntry("a", "Animated Pie", "", ChartsShowcaseRoutes.PIE_ANIMATED),
    ShowcaseEntry("d", "Donut", "", ChartsShowcaseRoutes.PIE_DONUT),
    ShowcaseEntry("i", "Interactive Pie", "", ChartsShowcaseRoutes.PIE_INTERACTIVE),
    ShowcaseEntry("g", "Gradient Pie", "", ChartsShowcaseRoutes.PIE_GRADIENT),
    ShowcaseEntry("r", "Revenue Distribution", "", ChartsShowcaseRoutes.PIE_REVENUE),
)

private val lineEntries = listOf(
    ShowcaseEntry("s", "Single Line", "", ChartsShowcaseRoutes.LINE_SINGLE),
    ShowcaseEntry("m", "Multi Line", "", ChartsShowcaseRoutes.LINE_MULTI),
    ShowcaseEntry("c", "Curved Line", "", ChartsShowcaseRoutes.LINE_CURVED),
    ShowcaseEntry("a", "Animated Line", "", ChartsShowcaseRoutes.LINE_ANIMATED),
    ShowcaseEntry("st", "Stock Market", "", ChartsShowcaseRoutes.LINE_STOCK),
    ShowcaseEntry("w", "Weather Trend", "", ChartsShowcaseRoutes.LINE_WEATHER),
)

private val areaEntries = listOf(
    ShowcaseEntry("b", "Basic Area", "", ChartsShowcaseRoutes.AREA_BASIC),
    ShowcaseEntry("g", "Gradient Area", "", ChartsShowcaseRoutes.AREA_GRADIENT),
    ShowcaseEntry("m", "Multi Area", "", ChartsShowcaseRoutes.AREA_MULTI),
    ShowcaseEntry("a", "Animated Area", "", ChartsShowcaseRoutes.AREA_ANIMATED),
)

private val columnEntries = listOf(
    ShowcaseEntry("b", "Basic Column", "", ChartsShowcaseRoutes.COLUMN_BASIC),
    ShowcaseEntry("m", "Multi Column", "", ChartsShowcaseRoutes.COLUMN_MULTI),
    ShowcaseEntry("a", "Animated Column", "", ChartsShowcaseRoutes.COLUMN_ANIMATED),
    ShowcaseEntry("r", "Rounded Column", "", ChartsShowcaseRoutes.COLUMN_ROUNDED),
)

private val dashboardEntries = listOf(
    ShowcaseEntry("f", "Finance Dashboard", "", ChartsShowcaseRoutes.DASH_FINANCE),
    ShowcaseEntry("c", "Crypto Dashboard", "", ChartsShowcaseRoutes.DASH_CRYPTO),
    ShowcaseEntry("fit", "Fitness Dashboard", "", ChartsShowcaseRoutes.DASH_FITNESS),
    ShowcaseEntry("an", "Analytics Dashboard", "", ChartsShowcaseRoutes.DASH_ANALYTICS),
)
