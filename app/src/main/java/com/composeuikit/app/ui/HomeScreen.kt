package com.composeuikit.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import com.composeuikit.app.navigation.AppRoutes
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.CardShape

private data class ShowcaseItem(val title: String, val route: String, val description: String)

@Composable
fun HomeScreen(navController: NavHostController) {
    val items = listOf(
        ShowcaseItem("Notifications", AppRoutes.NOTIFICATIONS, "Rich notification center UI"),
        ShowcaseItem("Chat", AppRoutes.CHAT, "Modern messaging interface"),
        ShowcaseItem("Music Player", AppRoutes.MUSIC, "Premium media player layout"),
        ShowcaseItem("Food Delivery", AppRoutes.FOOD, "Restaurant & menu cards"),
        ShowcaseItem("Travel", AppRoutes.TRAVEL, "Trip planning experience"),
        ShowcaseItem("Crypto", AppRoutes.CRYPTO, "Digital asset portfolio"),
        ShowcaseItem("Banking", AppRoutes.BANKING, "Fintech account overview"),
    )

    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(AppDimens.screenPaddingHorizontal),
        verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
    ) {
        item {
            Spacer(Modifier.height(AppDimens.spaceLg))
            Text("Compose UI Kit", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Text("Explore premium screens & components", color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(AppDimens.spaceLg))
        }
        items(items) { item ->
            ShowcaseCard(item.title, item.description) {
                navController.navigate(item.route)
            }
        }
        item { Spacer(Modifier.height(AppDimens.space4xl)) }
    }
}

@Composable
fun DashboardsHubScreen(navController: NavHostController) {
    val dashboards = listOf(
        ShowcaseItem("Finance", AppRoutes.FINANCE, "Balance, income & expenses"),
        ShowcaseItem("Analytics", AppRoutes.ANALYTICS, "Traffic & conversion metrics"),
        ShowcaseItem("Fitness", AppRoutes.FITNESS, "Health & activity tracking"),
        ShowcaseItem("E-Commerce", AppRoutes.ECOMMERCE, "Sales & revenue overview"),
    )
    LazyColumn(
        Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal),
        verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
    ) {
        item {
            Spacer(Modifier.height(AppDimens.spaceLg))
            Text("Dashboards", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(AppDimens.spaceLg))
        }
        items(dashboards) { item ->
            ShowcaseCard(item.title, item.description) { navController.navigate(item.route) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowcaseCard(title: String, description: String, onClick: () -> Unit) {
    Card(onClick = onClick, shape = CardShape) {
        Column(Modifier.padding(AppDimens.spaceLg)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@AppPreview
@Composable
private fun HomePreview() {
    PreviewScreen {
        Text("Compose UI Kit", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
    }
}
