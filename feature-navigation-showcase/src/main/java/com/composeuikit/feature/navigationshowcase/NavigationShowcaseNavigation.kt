package com.composeuikit.feature.navigationshowcase

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.showcase.ShowcaseEntry
import com.composeuikit.coreui.showcase.ShowcaseHubScreen
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.coreui.theme.AppDimens
import kotlinx.coroutines.launch

fun NavGraphBuilder.navigationShowcaseGraph(navController: NavHostController) {
    composable(NavigationShowcaseRoutes.ROOT) {
        ShowcaseHubScreen(
            title = "Navigation Showcase",
            subtitle = "Patterns for multi-module apps",
            entries = listOf(
                ShowcaseEntry("n", "Nested Navigation", "Graph within graph", NavigationShowcaseRoutes.NESTED, "🔗"),
                ShowcaseEntry("b", "Bottom Navigation", "Tab-based routing", NavigationShowcaseRoutes.BOTTOM_NAV, "📱"),
                ShowcaseEntry("d", "Drawer Navigation", "Modal navigation drawer", NavigationShowcaseRoutes.DRAWER, "☰"),
                ShowcaseEntry("m", "Multi-Module", "Feature module routing", NavigationShowcaseRoutes.MULTI_MODULE, "📦"),
                ShowcaseEntry("dl", "Deep Linking", "URI-based navigation", NavigationShowcaseRoutes.DEEP_LINK, "🔗"),
            ),
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    composable(NavigationShowcaseRoutes.NESTED) { NestedNavigationDemo { navController.popBackStack() } }
    composable(NavigationShowcaseRoutes.BOTTOM_NAV) { BottomNavDemo { navController.popBackStack() } }
    composable(NavigationShowcaseRoutes.DRAWER) { DrawerNavigationDemo { navController.popBackStack() } }
    composable(NavigationShowcaseRoutes.MULTI_MODULE) { MultiModuleDemo { navController.popBackStack() } }
    composable(NavigationShowcaseRoutes.DEEP_LINK) { DeepLinkDemo { navController.popBackStack() } }
}

@Composable
private fun NestedNavigationDemo(onBack: () -> Unit) {
    val nestedController = rememberNavController()
    ShowcaseScaffold("Nested Navigation", onBack, codeExample = "navigation(startDestination = \"home\", route = \"nested\") { }") {
        NavHost(nestedController, startDestination = "home", modifier = Modifier.fillMaxSize()) {
            composable("home") {
                Column {
                    Text("Home (nested graph)")
                    PrimaryButton("Go to Details", onClick = { nestedController.navigate("details") })
                }
            }
            composable("details") {
                Column {
                    Text("Details screen in nested graph")
                    PrimaryButton("Back", onClick = { nestedController.popBackStack() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BottomNavDemo(onBack: () -> Unit) {
    var tab by remember { mutableIntStateOf(0) }
    Scaffold(
        topBar = { TopAppBar(title = { Text("Bottom Nav Demo") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.Menu, null) } }) },
        bottomBar = {
            NavigationBar {
                listOf("Home", "Search", "Profile").forEachIndexed { i, label ->
                    NavigationBarItem(selected = tab == i, onClick = { tab = i }, icon = { Icon(Icons.Default.Home, null) }, label = { Text(label) })
                }
            }
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text("Tab: ${listOf("Home", "Search", "Profile")[tab]}", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DrawerNavigationDemo(onBack: () -> Unit) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text("Drawer Menu", modifier = Modifier.padding(AppDimens.spaceLg), fontWeight = FontWeight.Bold)
                listOf("Dashboard", "Settings", "Help").forEach { Text(it, modifier = Modifier.padding(AppDimens.spaceLg)) }
            }
        },
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Drawer Navigation") },
                    navigationIcon = { IconButton(onClick = { scope.launch { drawerState.open() } }) { Icon(Icons.Default.Menu, null) } },
                    actions = { IconButton(onClick = onBack) { Icon(Icons.Default.Settings, null) } },
                )
            },
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Swipe or tap menu to open drawer")
            }
        }
    }
}

@Composable
private fun MultiModuleDemo(onBack: () -> Unit) {
    ShowcaseScaffold(
        "Multi-Module Navigation",
        onBack,
        documentation = "Each feature module exposes a NavGraphBuilder extension. The app module composes them into a single NavHost.",
        codeExample = "NavHost { authGraph(); chartsShowcaseGraph(); material3ShowcaseGraph() }",
    ) {
        Column {
            listOf(":feature-auth", ":feature-charts-showcase", ":feature-material3-showcase", ":feature-dialogs-showcase").forEach {
                Text("• $it", modifier = Modifier.padding(vertical = AppDimens.spaceXs))
            }
        }
    }
}

@Composable
private fun DeepLinkDemo(onBack: () -> Unit) {
    ShowcaseScaffold(
        "Deep Linking",
        onBack,
        documentation = "Configure intent filters in AndroidManifest and map URIs to NavHost routes.",
        codeExample = "composable(\"profile/{userId}\") { backStackEntry ->\n  val id = backStackEntry.arguments?.getString(\"userId\")\n}",
    ) {
        Text("composeuikit://profile/user_001", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        Text("Maps to profile screen with user ID argument.", modifier = Modifier.padding(top = AppDimens.spaceSm))
    }
}
