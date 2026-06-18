package com.composeuikit.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.composeuikit.core.data.DashboardType
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.card.DashboardCard
import com.composeuikit.coreui.components.card.GlassmorphismCard
import com.composeuikit.coreui.components.card.StatsCard
import com.composeuikit.coreui.components.loader.ShimmerLoader
import com.composeuikit.coreui.components.loader.SkeletonLoader
import com.composeuikit.coreui.components.utility.PullToRefreshContainer
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppGradients
import com.composeuikit.feature.charts.AnimatedStatistic
import com.composeuikit.feature.charts.BarChart
import com.composeuikit.feature.charts.LineChart
import com.composeuikit.feature.charts.PieChartWithLegend

@Composable
fun FinanceDashboardScreen(viewModel: DashboardViewModel = hiltViewModel()) {
    DashboardContent("Finance Dashboard", DashboardType.FINANCE, viewModel, AppGradients.ocean)
}

@Composable
fun AnalyticsDashboardScreen(viewModel: DashboardViewModel = hiltViewModel()) {
    DashboardContent("Analytics Dashboard", DashboardType.ANALYTICS, viewModel, AppGradients.primary)
}

@Composable
fun FitnessDashboardScreen(viewModel: DashboardViewModel = hiltViewModel()) {
    DashboardContent("Fitness Dashboard", DashboardType.FITNESS, viewModel, AppGradients.sunset)
}

@Composable
fun EcommerceDashboardScreen(viewModel: DashboardViewModel = hiltViewModel()) {
    DashboardContent("E-Commerce Dashboard", DashboardType.ECOMMERCE, viewModel, AppGradients.primary)
}

@Composable
private fun DashboardContent(
    title: String,
    type: DashboardType,
    viewModel: DashboardViewModel,
    gradient: androidx.compose.ui.graphics.Brush,
) {
    val state by viewModel.uiState.collectAsState()
    LaunchedEffect(type) { viewModel.load(type) }

    PullToRefreshContainer(
        isRefreshing = state.isRefreshing,
        onRefresh = { viewModel.refresh(type) },
        modifier = Modifier.fillMaxSize(),
    ) {
        LazyColumn(
            contentPadding = PaddingValues(AppDimens.screenPaddingHorizontal),
            verticalArrangement = Arrangement.spacedBy(AppDimens.spaceLg),
        ) {
            item {
                Spacer(Modifier.height(AppDimens.spaceLg))
                Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(AppDimens.spaceMd))
                DashboardCard("Overview", "Track your key metrics at a glance", gradient = gradient)
            }
            if (state.isLoading) {
                item { SkeletonLoader(lines = 4) }
            } else {
                item {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.height(280.dp),
                        horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
                        verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
                        userScrollEnabled = false,
                    ) {
                        gridItems(state.metrics) { metric ->
                            StatsCard(metric.title, metric.value, metric.change)
                        }
                    }
                }
                item {
                    GlassmorphismCard(Modifier.fillMaxWidth()) {
                        Text("Performance", fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(AppDimens.spaceMd))
                        LineChart(state.chartData)
                    }
                }
                item {
                    BarChart(state.chartData)
                }
                item {
                    AnimatedStatistic("Total Users", 12840)
                }
            }
        }
    }
}

// Other showcase screens
@Composable
fun NotificationsScreen() {
    val notifications = SampleDataGenerator.notifications()
    LazyColumn(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal)) {
        item { Text("Notifications", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = AppDimens.spaceLg)) }
        items(notifications.size) { index ->
            val n = notifications[index]
            GlassmorphismCard(Modifier.fillMaxWidth().padding(bottom = AppDimens.spaceMd)) {
                Text(n.title, fontWeight = FontWeight.SemiBold)
                Text(n.message, style = MaterialTheme.typography.bodySmall)
                Text(n.timestamp, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ChatScreen() {
    com.composeuikit.coreui.components.list.ChatList(SampleDataGenerator.chatConversations())
}

@Composable
fun MusicPlayerScreen() {
    Column(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal), verticalArrangement = Arrangement.Center, horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
        ShimmerLoader(Modifier.fillMaxWidth(0.8f).height(280.dp))
        Spacer(Modifier.height(AppDimens.spaceXl))
        Text("Midnight Dreams", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Luna Wave", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun FoodDeliveryScreen() {
    LazyColumn(Modifier.padding(AppDimens.screenPaddingHorizontal)) {
        item { Text("Near You", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) }
        items(SampleDataGenerator.products()) { product ->
            com.composeuikit.coreui.components.card.ProductCard(product.name, product.price, product.imageUrl, product.rating, Modifier.padding(vertical = AppDimens.spaceSm))
        }
    }
}

@Composable
fun TravelScreen() {
    DashboardCard("Explore Tokyo", "Flights from $499 · 12h 30m", gradient = AppGradients.sunset)
}

@Composable
fun CryptoScreen() {
    Column(Modifier.padding(AppDimens.screenPaddingHorizontal)) {
        Text("Portfolio", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        AnimatedStatistic("BTC Holdings", 2840)
        LineChart(SampleDataGenerator.chartData())
    }
}

@Composable
fun BankingScreen() {
    Column(Modifier.padding(AppDimens.screenPaddingHorizontal)) {
        GlassmorphismCard {
            Text("Available Balance", style = MaterialTheme.typography.labelMedium)
            Text("$24,580.42", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(AppDimens.spaceLg))
        PieChartWithLegend(SampleDataGenerator.pieChartData())
    }
}

@AppPreview
@Composable
private fun DashboardPreview() {
    PreviewScreen {
        StatsCard("Revenue", "$48,290", 24.5f)
    }
}
