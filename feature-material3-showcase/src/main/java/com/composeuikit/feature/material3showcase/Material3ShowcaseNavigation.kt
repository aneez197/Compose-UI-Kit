package com.composeuikit.feature.material3showcase

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.composeuikit.coreui.showcase.ShowcaseEntry
import com.composeuikit.coreui.showcase.ShowcaseHubScreen
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppShapes
import com.composeuikit.coreui.theme.AppTypography
import com.composeuikit.coreui.theme.Neutral950

fun NavGraphBuilder.material3ShowcaseGraph(navController: NavHostController) {
    composable(Material3ShowcaseRoutes.ROOT) {
        ShowcaseHubScreen(
            title = "Material 3 Showcase",
            subtitle = "Complete M3 component catalog",
            entries = listOf(
                ShowcaseEntry("ab", "Top App Bars", "5 app bar variants", Material3ShowcaseRoutes.APP_BARS, "📱"),
                ShowcaseEntry("nav", "Navigation", "Bar, rail & adaptive", Material3ShowcaseRoutes.NAVIGATION, "🧭"),
                ShowcaseEntry("fab", "FABs", "5 floating action buttons", Material3ShowcaseRoutes.FAB, "➕"),
                ShowcaseEntry("th", "Theme", "Colors, type, shapes", Material3ShowcaseRoutes.THEME, "🎨"),
            ),
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    composable(Material3ShowcaseRoutes.APP_BARS) {
        ShowcaseHubScreen(
            title = "Top App Bars",
            subtitle = "Scroll behavior & actions",
            entries = appBarEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(Material3ShowcaseRoutes.TOP_APP_BAR) { TopAppBarDemo { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.CENTER_ALIGNED) { CenterAlignedAppBarDemo { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.MEDIUM) { MediumAppBarDemo { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.LARGE) { LargeAppBarDemo { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.SEARCH) { SearchAppBarDemo { navController.popBackStack() } }

    composable(Material3ShowcaseRoutes.NAVIGATION) {
        ShowcaseHubScreen(
            title = "Navigation",
            subtitle = "Bar, rail & adaptive patterns",
            entries = navEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(Material3ShowcaseRoutes.NAV_BAR) { NavigationBarDemo("Finance App", listOf("Home", "Wallet", "Stats", "Profile")) { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.NAV_RAIL) { NavigationRailDemo { navController.popBackStack() } }
    composable(Material3ShowcaseRoutes.NAV_ADAPTIVE) { NavigationBarDemo("E-Commerce App", listOf("Shop", "Cart", "Orders", "Account")) { navController.popBackStack() } }

    composable(Material3ShowcaseRoutes.FAB) {
        ShowcaseHubScreen(
            title = "Floating Action Buttons",
            subtitle = "Standard, extended & animated",
            entries = fabEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(Material3ShowcaseRoutes.FAB_STANDARD) {
        FabDemo("Standard FAB", fab = { FloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, null) } }) {
            navController.popBackStack()
        }
    }
    composable(Material3ShowcaseRoutes.FAB_SMALL) {
        FabDemo("Small FAB", fab = { SmallFloatingActionButton(onClick = {}) { Icon(Icons.Default.Edit, null) } }) {
            navController.popBackStack()
        }
    }
    composable(Material3ShowcaseRoutes.FAB_LARGE) {
        FabDemo("Large FAB", fab = { LargeFloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, null) } }) {
            navController.popBackStack()
        }
    }
    composable(Material3ShowcaseRoutes.FAB_EXTENDED) {
        FabDemo("Extended FAB", fab = {
            ExtendedFloatingActionButton(onClick = {}, text = { Text("Create") }, icon = { Icon(Icons.Default.Add, null) })
        }) { navController.popBackStack() }
    }
    composable(Material3ShowcaseRoutes.FAB_ANIMATED) { AnimatedFabDemo { navController.popBackStack() } }

    composable(Material3ShowcaseRoutes.THEME) { ThemeShowcaseScreen { navController.popBackStack() } }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopAppBarDemo(onBack: () -> Unit) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text("Top App Bar") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.Menu, "Back") } },
                actions = { IconButton(onClick = {}) { Icon(Icons.Default.Search, null) } },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(AppDimens.screenPaddingHorizontal)) {
            items(20) { Text("Scroll item $it", modifier = Modifier.padding(vertical = AppDimens.spaceLg)) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CenterAlignedAppBarDemo(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Center Aligned") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.Menu, null) } },
            )
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text("Title is center-aligned per Material 3 guidelines.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MediumAppBarDemo(onBack: () -> Unit) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { MediumTopAppBar(title = { Text("Medium Top App Bar") }, scrollBehavior = scrollBehavior) },
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) { items(15) { Text("Item $it", Modifier.padding(16.dp)) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LargeAppBarDemo(onBack: () -> Unit) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = { LargeTopAppBar(title = { Text("Large Top App Bar") }, scrollBehavior = scrollBehavior) },
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) { items(15) { Text("Item $it", Modifier.padding(16.dp)) } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchAppBarDemo(onBack: () -> Unit) {
    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }
    ShowcaseScaffold("Search Top Bar", onBack) {
        SearchBar(query, { query = it }, onSearch = {}, active, { active = it }, placeholder = { Text("Search components...") }) {}
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NavigationBarDemo(title: String, tabs: List<String>, onBack: () -> Unit) {
    var selected by remember { mutableIntStateOf(0) }
    Scaffold(
        topBar = { TopAppBar(title = { Text(title) }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Default.Menu, null) } }) },
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { i, tab ->
                    NavigationBarItem(selected = selected == i, onClick = { selected = i }, icon = { Icon(Icons.Default.Home, null) }, label = { Text(tab) })
                }
            }
        },
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
            Text(tabs[selected], style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
private fun NavigationRailDemo(onBack: () -> Unit) {
    var selected by remember { mutableIntStateOf(0) }
    Row(Modifier.fillMaxSize()) {
        NavigationRail {
            listOf("Feed", "Explore", "Messages", "Profile").forEachIndexed { i, label ->
                NavigationRailItem(selected = selected == i, onClick = { selected = i }, icon = { Icon(Icons.Default.Home, null) }, label = { Text(label) })
            }
        }
        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Navigation Rail", fontWeight = FontWeight.Bold)
                IconButton(onClick = onBack) { Text("Back") }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FabDemo(title: String, fab: @Composable () -> Unit, onBack: () -> Unit) {
    Scaffold(floatingActionButton = fab) { padding ->
        ShowcaseScaffold(title, onBack, modifier = Modifier.padding(padding)) {
            Text("FAB positioned per Material 3 guidelines.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AnimatedFabDemo(onBack: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (expanded) 45f else 0f, label = "fab")
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { expanded = !expanded }) {
                Icon(Icons.Default.Add, null, modifier = Modifier.graphicsLayer { rotationZ = rotation })
            }
        },
    ) { padding ->
        ShowcaseScaffold("Animated FAB", onBack, modifier = Modifier.padding(padding)) {
            AnimatedVisibility(expanded, enter = fadeIn() + expandVertically()) {
                Column { listOf("New Post", "Upload", "Scan").forEach { Text(it, modifier = Modifier.padding(vertical = 4.dp)) } }
            }
        }
    }
}

@Composable
private fun ThemeShowcaseScreen(onBack: () -> Unit) {
    ShowcaseScaffold(
        title = "Material Theme",
        onBack = onBack,
        documentation = "ColorScheme, Typography, Shapes, and spacing tokens from the design system.",
        codeExample = "AppTheme(darkTheme = true, dynamicColor = true) { }",
    ) {
        Column(Modifier.verticalScroll(rememberScrollState())) {
            Text("Color Scheme", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(vertical = 8.dp)) {
                listOf("Primary", "Secondary", "Tertiary", "Error").forEach { label ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(48.dp).background(
                            when (label) {
                                "Primary" -> MaterialTheme.colorScheme.primary
                                "Secondary" -> MaterialTheme.colorScheme.secondary
                                "Tertiary" -> MaterialTheme.colorScheme.tertiary
                                else -> MaterialTheme.colorScheme.error
                            },
                            AppShapes.medium,
                        ))
                        Text(label, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
            Text("Typography Scale", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp))
            Text("Display", style = AppTypography.displaySmall)
            Text("Headline", style = AppTypography.headlineSmall)
            Text("Title", style = AppTypography.titleMedium)
            Text("Body", style = AppTypography.bodyMedium)
            Text("Label", style = AppTypography.labelMedium)
            Text("Themes: Light • Dark • Dynamic • AMOLED • Custom Brand", modifier = Modifier.padding(top = 16.dp))
            Box(Modifier.fillMaxWidth().height(60.dp).padding(top = 8.dp).background(Neutral950, AppShapes.medium)) {
                Text("AMOLED Dark Surface", color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(16.dp))
            }
        }
    }
}

private val appBarEntries = listOf(
    ShowcaseEntry("t", "TopAppBar", "", Material3ShowcaseRoutes.TOP_APP_BAR),
    ShowcaseEntry("c", "Center Aligned", "", Material3ShowcaseRoutes.CENTER_ALIGNED),
    ShowcaseEntry("m", "Medium", "", Material3ShowcaseRoutes.MEDIUM),
    ShowcaseEntry("l", "Large", "", Material3ShowcaseRoutes.LARGE),
    ShowcaseEntry("s", "Search", "", Material3ShowcaseRoutes.SEARCH),
)
private val navEntries = listOf(
    ShowcaseEntry("b", "Navigation Bar", "", Material3ShowcaseRoutes.NAV_BAR),
    ShowcaseEntry("r", "Navigation Rail", "", Material3ShowcaseRoutes.NAV_RAIL),
    ShowcaseEntry("a", "Adaptive Navigation", "", Material3ShowcaseRoutes.NAV_ADAPTIVE),
)
private val fabEntries = listOf(
    ShowcaseEntry("s", "Standard FAB", "", Material3ShowcaseRoutes.FAB_STANDARD),
    ShowcaseEntry("sm", "Small FAB", "", Material3ShowcaseRoutes.FAB_SMALL),
    ShowcaseEntry("l", "Large FAB", "", Material3ShowcaseRoutes.FAB_LARGE),
    ShowcaseEntry("e", "Extended FAB", "", Material3ShowcaseRoutes.FAB_EXTENDED),
    ShowcaseEntry("a", "Animated FAB", "", Material3ShowcaseRoutes.FAB_ANIMATED),
)
