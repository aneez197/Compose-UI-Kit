package com.composeuikit.feature.chartsshowcase.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.card.StatsCard
import com.composeuikit.coreui.showcase.ChartPalette
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.feature.chartsshowcase.engine.AreaChartView
import com.composeuikit.feature.chartsshowcase.engine.LineChartAdvanced
import com.composeuikit.feature.chartsshowcase.engine.PieChartWithLegend
import com.composeuikit.feature.chartsshowcase.engine.VerticalBarChart
import com.composeuikit.feature.chartsshowcase.engine.sampleWeeklyData

object ChartDashboardScreens {

    @Composable
    fun FinanceDashboard(onBack: () -> Unit) {
        DashboardScaffold("Finance Dashboard", onBack) {
            StatsCard("Total Revenue", "$124,580", 18.2f)
            Spacer(Modifier.height(AppDimens.spaceMd))
            Text("Revenue Trend", fontWeight = FontWeight.SemiBold)
            LineChartAdvanced(sampleWeeklyData(), ChartPalette.Finance, curved = true)
            Text("Expenses", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            VerticalBarChart(sampleWeeklyData(), ChartPalette.Finance)
            Text("Growth", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            AreaChartView(SampleDataGenerator.chartData(), ChartPalette.Finance, curved = true)
            StatsCard("Net Profit", "$48,290", 24.5f, modifier = Modifier.padding(top = AppDimens.spaceMd))
        }
    }

    @Composable
    fun CryptoDashboard(onBack: () -> Unit) {
        DashboardScaffold("Crypto Dashboard", onBack) {
            Text("Bitcoin Price", fontWeight = FontWeight.SemiBold)
            LineChartAdvanced(SampleDataGenerator.chartData(14), ChartPalette.Neon, curved = true)
            Text("Portfolio Distribution", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            PieChartWithLegend(
                listOf(
                    com.composeuikit.core.model.ChartDataPoint("BTC", 45f),
                    com.composeuikit.core.model.ChartDataPoint("ETH", 30f),
                    com.composeuikit.core.model.ChartDataPoint("SOL", 15f),
                    com.composeuikit.core.model.ChartDataPoint("Other", 10f),
                ),
                ChartPalette.Neon,
                donut = true,
            )
            Text("Market Trend", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            AreaChartView(sampleWeeklyData(), ChartPalette.Neon, curved = true)
        }
    }

    @Composable
    fun FitnessDashboard(onBack: () -> Unit) {
        DashboardScaffold("Fitness Dashboard", onBack) {
            StatsCard("Weekly Steps", "58,432", 12.4f)
            Text("Weekly Progress", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            VerticalBarChart(sampleWeeklyData(), ChartPalette.Sunset)
            Text("Calories Burned", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            AreaChartView(sampleWeeklyData(), ChartPalette.Sunset, curved = true)
            Text("Weight Tracker", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            LineChartAdvanced(SampleDataGenerator.chartData(), ChartPalette.Ocean, curved = true)
        }
    }

    @Composable
    fun AnalyticsDashboard(onBack: () -> Unit) {
        DashboardScaffold("Analytics Dashboard", onBack) {
            StatsCard("Active Users", "12.4K", 22.1f)
            Text("User Growth", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            LineChartAdvanced(SampleDataGenerator.chartData(10), ChartPalette.MaterialYou, curved = true)
            Text("Revenue Analytics", fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceMd))
            VerticalBarChart(sampleWeeklyData(), ChartPalette.MaterialYou)
            PieChartWithLegend(SampleDataGenerator.pieChartData(), ChartPalette.MaterialYou, modifier = Modifier.padding(top = AppDimens.spaceMd))
        }
    }

    @Composable
    private fun DashboardScaffold(title: String, onBack: () -> Unit, content: @Composable () -> Unit) {
        ShowcaseScaffold(
            title = title,
            onBack = onBack,
            documentation = "Complete dashboard combining multiple chart types with live-style sample data.",
        ) {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                content()
            }
        }
    }
}
