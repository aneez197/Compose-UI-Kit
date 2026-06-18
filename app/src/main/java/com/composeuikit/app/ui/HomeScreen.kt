package com.composeuikit.app.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import androidx.compose.ui.unit.dp
import com.composeuikit.app.navigation.AppRoutes
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppGradients
import com.composeuikit.coreui.theme.CardShape
import com.composeuikit.coreui.theme.rememberAnimatedGradientBrush
import kotlinx.coroutines.delay

private data class ShowcaseSection(
    val title: String,
    val description: String,
    val route: String,
    val emoji: String,
    val itemCount: String,
)

private data class LegacyScreen(val title: String, val route: String, val description: String)

@Composable
fun HomeScreen(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { delay(100); visible = true }

    val sections = listOf(
        ShowcaseSection("Charts", "31 chart screens & 4 dashboards", AppRoutes.SHOWCASE_CHARTS, "📊", "31+"),
        ShowcaseSection("Material 3", "App bars, FABs, navigation, theme", AppRoutes.SHOWCASE_MATERIAL3, "🎨", "18+"),
        ShowcaseSection("Dialogs", "Standard, advanced & custom dialogs", AppRoutes.SHOWCASE_DIALOGS, "💬", "14"),
        ShowcaseSection("Bottom Sheets", "Modal, persistent & draggable", AppRoutes.SHOWCASE_BOTTOM_SHEETS, "📋", "11"),
        ShowcaseSection("Navigation", "Nested, drawer, multi-module, deep links", AppRoutes.SHOWCASE_NAVIGATION, "🧭", "5"),
        ShowcaseSection("Components", "40+ reusable composables", AppRoutes.COMPONENTS, "🧩", "40+"),
    )

    val legacyScreens = listOf(
        LegacyScreen("Notifications", AppRoutes.NOTIFICATIONS, "Notification center"),
        LegacyScreen("Chat UI", AppRoutes.CHAT, "Messaging interface"),
        LegacyScreen("Music Player", AppRoutes.MUSIC, "Media player layout"),
        LegacyScreen("Food Delivery", AppRoutes.FOOD, "Restaurant cards"),
        LegacyScreen("Banking", AppRoutes.BANKING, "Fintech overview"),
    )

    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = AppDimens.space4xl),
    ) {
        item {
            HeroBanner(visible)
        }
        item {
            AnimatedVisibility(visible, enter = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 2 }) {
                Column(Modifier.padding(horizontal = AppDimens.screenPaddingHorizontal)) {
                    Text("Showcase", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = AppDimens.spaceXl))
                    Text("Explore the complete Compose UI library", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        items(sections) { section ->
            AnimatedVisibility(visible, enter = fadeIn(tween(800))) {
                ShowcaseSectionCard(section) { navController.navigate(section.route) }
            }
        }
        item {
            Column(Modifier.padding(horizontal = AppDimens.screenPaddingHorizontal)) {
                Text("Premium Screens", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = AppDimens.spaceXl, bottom = AppDimens.spaceMd))
            }
        }
        items(legacyScreens) { screen ->
            ShowcaseSectionCard(
                ShowcaseSection(screen.title, screen.description, screen.route, "", ""),
            ) { navController.navigate(screen.route) }
        }
    }
}

@Composable
private fun HeroBanner(visible: Boolean) {
    val brush = rememberAnimatedGradientBrush()
    AnimatedVisibility(visible, enter = fadeIn(tween(500)) + slideInVertically(tween(700)) { it }) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(brush)
                .padding(AppDimens.screenPaddingHorizontal),
        ) {
            Column(Modifier.align(androidx.compose.ui.Alignment.BottomStart).padding(bottom = AppDimens.spaceXl)) {
                Text("✨", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Compose UI Kit",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.ui.graphics.Color.White,
                )
                Text(
                    "Material 3 · Charts · Dialogs · Navigation",
                    style = MaterialTheme.typography.bodyMedium,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowcaseSectionCard(section: ShowcaseSection, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppDimens.screenPaddingHorizontal, vertical = AppDimens.spaceSm),
        shape = CardShape,
        elevation = CardDefaults.cardElevation(AppDimens.elevationSm),
    ) {
        RowContent(section)
    }
}

@Composable
private fun RowContent(section: ShowcaseSection) {
    androidx.compose.foundation.layout.Row(
        Modifier.padding(AppDimens.spaceLg),
        horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
    ) {
        if (section.emoji.isNotEmpty()) {
            Text(section.emoji, style = MaterialTheme.typography.headlineMedium)
        }
        Column(Modifier.weight(1f)) {
            Text(section.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(section.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (section.itemCount.isNotEmpty()) {
            Text(section.itemCount, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardsHubScreen(navController: NavHostController) {
    val dashboards = listOf(
        LegacyScreen("Finance", AppRoutes.FINANCE, "Balance & revenue"),
        LegacyScreen("Analytics", AppRoutes.ANALYTICS, "Traffic metrics"),
        LegacyScreen("Fitness", AppRoutes.FITNESS, "Health tracking"),
        LegacyScreen("E-Commerce", AppRoutes.ECOMMERCE, "Sales overview"),
        LegacyScreen("Chart Dashboards", AppRoutes.SHOWCASE_CHARTS, "Full chart showcase"),
    )
    LazyColumn(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal)) {
        item {
            Spacer(Modifier.height(AppDimens.spaceLg))
            Text("Dashboards", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(AppDimens.spaceLg))
        }
        items(dashboards) { item ->
            Card(onClick = { navController.navigate(item.route) }, shape = CardShape, modifier = Modifier.padding(bottom = AppDimens.spaceMd)) {
                Column(Modifier.padding(AppDimens.spaceLg)) {
                    Text(item.title, fontWeight = FontWeight.SemiBold)
                    Text(item.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@AppPreview
@Composable
private fun HomePreview() {
    PreviewScreen {
        Text("Compose UI Kit Showcase", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
    }
}
