package com.composeuikit.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.composeuikit.app.ui.DashboardsHubScreen
import com.composeuikit.app.ui.HomeScreen
import com.composeuikit.coreui.components.navigation.AppBottomNavigation
import com.composeuikit.coreui.components.navigation.BottomNavItem
import com.composeuikit.coreui.components.navigation.animatedComposable
import com.composeuikit.feature.auth.authGraph
import com.composeuikit.feature.bottomsheetsshowcase.bottomSheetsShowcaseGraph
import com.composeuikit.feature.chartsshowcase.chartsShowcaseGraph
import com.composeuikit.feature.components.ComponentsShowcaseScreen
import com.composeuikit.feature.dashboard.AnalyticsDashboardScreen
import com.composeuikit.feature.dashboard.BankingScreen
import com.composeuikit.feature.dashboard.ChatScreen
import com.composeuikit.feature.dashboard.CryptoScreen
import com.composeuikit.feature.dashboard.EcommerceDashboardScreen
import com.composeuikit.feature.dashboard.FinanceDashboardScreen
import com.composeuikit.feature.dashboard.FitnessDashboardScreen
import com.composeuikit.feature.dashboard.FoodDeliveryScreen
import com.composeuikit.feature.dashboard.MusicPlayerScreen
import com.composeuikit.feature.dashboard.NotificationsScreen
import com.composeuikit.feature.dashboard.TravelScreen
import com.composeuikit.feature.dialogsshowcase.dialogsShowcaseGraph
import com.composeuikit.feature.material3showcase.material3ShowcaseGraph
import com.composeuikit.feature.navigationshowcase.navigationShowcaseGraph
import com.composeuikit.feature.profile.ActivityScreen
import com.composeuikit.feature.profile.EditProfileScreen
import com.composeuikit.feature.profile.SettingsScreen
import com.composeuikit.feature.profile.UserProfileScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: AppRoutes.AUTH
    val showBottomBar = currentRoute.startsWith("main/") &&
        !currentRoute.startsWith("main/dashboard/") &&
        !currentRoute.startsWith("main/notifications") &&
        currentRoute !in listOf(
            AppRoutes.EDIT_PROFILE,
            AppRoutes.SETTINGS,
            AppRoutes.ACTIVITY,
            AppRoutes.CHAT,
            AppRoutes.MUSIC,
            AppRoutes.FOOD,
            AppRoutes.TRAVEL,
            AppRoutes.CRYPTO,
            AppRoutes.BANKING,
        )

    NavHost(navController = navController, startDestination = AppRoutes.AUTH) {
        authGraph(navController) {
            navController.navigate(AppRoutes.HOME) {
                popUpTo(AppRoutes.AUTH) { inclusive = true }
            }
        }

        composable(AppRoutes.HOME) {
            MainScaffold(navController, showBottomBar, currentRoute) { HomeScreen(navController) }
        }
        composable(AppRoutes.DASHBOARDS) {
            MainScaffold(navController, showBottomBar, currentRoute) { DashboardsHubScreen(navController) }
        }
        composable(AppRoutes.COMPONENTS) {
            MainScaffold(navController, showBottomBar, currentRoute) { ComponentsShowcaseScreen() }
        }
        composable(AppRoutes.PROFILE) {
            MainScaffold(navController, showBottomBar, currentRoute) {
                UserProfileScreen(
                    onEditProfile = { navController.navigate(AppRoutes.EDIT_PROFILE) },
                    onSettings = { navController.navigate(AppRoutes.SETTINGS) },
                    onActivity = { navController.navigate(AppRoutes.ACTIVITY) },
                )
            }
        }

        animatedComposable(AppRoutes.FINANCE) { FinanceDashboardScreen() }
        animatedComposable(AppRoutes.ANALYTICS) { AnalyticsDashboardScreen() }
        animatedComposable(AppRoutes.FITNESS) { FitnessDashboardScreen() }
        animatedComposable(AppRoutes.ECOMMERCE) { EcommerceDashboardScreen() }
        animatedComposable(AppRoutes.NOTIFICATIONS) { NotificationsScreen() }
        animatedComposable(AppRoutes.CHAT) { ChatScreen() }
        animatedComposable(AppRoutes.MUSIC) { MusicPlayerScreen() }
        animatedComposable(AppRoutes.FOOD) { FoodDeliveryScreen() }
        animatedComposable(AppRoutes.TRAVEL) { TravelScreen() }
        animatedComposable(AppRoutes.CRYPTO) { CryptoScreen() }
        animatedComposable(AppRoutes.BANKING) { BankingScreen() }

        composable(AppRoutes.EDIT_PROFILE) { EditProfileScreen(onBack = { navController.popBackStack() }) }
        composable(AppRoutes.SETTINGS) { SettingsScreen(onBack = { navController.popBackStack() }) }
        composable(AppRoutes.ACTIVITY) { ActivityScreen(onBack = { navController.popBackStack() }) }

        // V2 Showcase graphs
        chartsShowcaseGraph(navController)
        bottomSheetsShowcaseGraph(navController)
        material3ShowcaseGraph(navController)
        dialogsShowcaseGraph(navController)
        navigationShowcaseGraph(navController)
    }
}

@Composable
private fun MainScaffold(
    navController: androidx.navigation.NavHostController,
    showBottomBar: Boolean,
    currentRoute: String,
    content: @Composable () -> Unit,
) {
    val bottomItems = listOf(
        BottomNavItem(AppRoutes.HOME, "Home", Icons.Default.Home),
        BottomNavItem(AppRoutes.DASHBOARDS, "Dashboards", Icons.Default.Dashboard),
        BottomNavItem(AppRoutes.COMPONENTS, "Components", Icons.Default.Widgets),
        BottomNavItem(AppRoutes.PROFILE, "Profile", Icons.Default.Person),
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomNavigation(
                    items = bottomItems,
                    selectedRoute = currentRoute,
                    onItemSelected = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { padding ->
        androidx.compose.foundation.layout.Box(Modifier.padding(padding)) { content() }
    }
}
