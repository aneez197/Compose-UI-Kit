package com.composeuikit.feature.bottomsheetsshowcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.bottomsheet.ActionBottomSheet
import com.composeuikit.coreui.components.bottomsheet.ConfirmationBottomSheet
import com.composeuikit.coreui.components.bottomsheet.FilterBottomSheet
import com.composeuikit.coreui.components.bottomsheet.ProfileBottomSheet
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.showcase.ShowcaseEntry
import com.composeuikit.coreui.showcase.ShowcaseHubScreen
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.BottomSheetShape
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
fun NavGraphBuilder.bottomSheetsShowcaseGraph(navController: NavHostController) {
    composable(BottomSheetsShowcaseRoutes.ROOT) {
        ShowcaseHubScreen(
            title = "Bottom Sheet Showcase",
            subtitle = "Modal, persistent & draggable sheets",
            entries = listOf(
                ShowcaseEntry("m", "Modal Sheets", "Confirmation, action, filter", BottomSheetsShowcaseRoutes.MODAL_HUB, "📋"),
                ShowcaseEntry("p", "Persistent Sheets", "Music, cart, chat", BottomSheetsShowcaseRoutes.PERSISTENT_HUB, "🎵"),
                ShowcaseEntry("d", "Draggable Sheets", "Maps, delivery, ride", BottomSheetsShowcaseRoutes.DRAGGABLE_HUB, "🗺"),
            ),
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    composable(BottomSheetsShowcaseRoutes.MODAL_HUB) {
        ShowcaseHubScreen(
            title = "Modal Bottom Sheets",
            subtitle = "Tap to preview each sheet type",
            entries = modalEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    modalDemo(BottomSheetsShowcaseRoutes.CONFIRMATION, "Confirmation Sheet", navController) { onDismiss ->
        ConfirmationBottomSheet("Confirm Action", "Are you sure you want to proceed?", "Confirm", onConfirm = onDismiss, onDismiss = onDismiss)
    }
    modalDemo(BottomSheetsShowcaseRoutes.ACTION, "Action Sheet", navController) { onDismiss ->
        ActionBottomSheet("Actions", listOf("Share" to {}, "Copy" to {}, "Delete" to {}), onDismiss)
    }
    modalDemo(BottomSheetsShowcaseRoutes.PROFILE, "Profile Sheet", navController) { onDismiss ->
        ProfileBottomSheet(SampleDataGenerator.currentUser.name, SampleDataGenerator.currentUser.email, {}, {}, onDismiss)
    }
    modalDemo(BottomSheetsShowcaseRoutes.FILTER, "Filter Sheet", navController) { onDismiss ->
        FilterBottomSheet(listOf("All", "Active", "Archived"), setOf("All"), {}, onApply = onDismiss, onDismiss = onDismiss)
    }
    modalDemo(BottomSheetsShowcaseRoutes.SORT, "Sort Sheet", navController) { onDismiss ->
        ActionBottomSheet("Sort By", listOf("Newest" to {}, "Oldest" to {}, "Popular" to {}), onDismiss)
    }

    composable(BottomSheetsShowcaseRoutes.PERSISTENT_HUB) {
        ShowcaseHubScreen(
            title = "Persistent Sheets",
            subtitle = "Always-visible bottom panels",
            entries = persistentEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(BottomSheetsShowcaseRoutes.MUSIC) { MusicPlayerPersistentSheet { navController.popBackStack() } }
    composable(BottomSheetsShowcaseRoutes.CART) { ShoppingCartPersistentSheet { navController.popBackStack() } }
    composable(BottomSheetsShowcaseRoutes.CHAT) { ChatActionsPersistentSheet { navController.popBackStack() } }

    composable(BottomSheetsShowcaseRoutes.DRAGGABLE_HUB) {
        ShowcaseHubScreen(
            title = "Draggable Sheets",
            subtitle = "Snap points & drag gestures",
            entries = draggableEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(BottomSheetsShowcaseRoutes.MAPS) { DraggableMapsSheet { navController.popBackStack() } }
    composable(BottomSheetsShowcaseRoutes.DELIVERY) { DraggableDeliverySheet { navController.popBackStack() } }
    composable(BottomSheetsShowcaseRoutes.RIDE) { DraggableRideSheet { navController.popBackStack() } }
}

@OptIn(ExperimentalMaterial3Api::class)
private fun NavGraphBuilder.modalDemo(route: String, title: String, navController: NavHostController, sheet: @Composable (() -> Unit) -> Unit) {
    composable(route) {
        var show by remember { mutableStateOf(true) }
        ShowcaseScaffold(title, { navController.popBackStack() }, documentation = "Modal bottom sheet with Material 3 shape and scrim.", codeExample = "ModalBottomSheet(onDismissRequest = { }) { }") {
            PrimaryButton("Show Sheet", onClick = { show = true })
        }
        if (show) sheet { show = false }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MusicPlayerPersistentSheet(onBack: () -> Unit) {
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(initialValue = SheetValue.PartiallyExpanded),
    )
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetPeekHeight = 80.dp,
        sheetContent = {
            Column(Modifier.padding(AppDimens.spaceLg)) {
                Row(horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceMd)) {
                    Icon(Icons.Default.MusicNote, null)
                    Column { Text("Midnight Dreams", fontWeight = FontWeight.Bold); Text("Luna Wave") }
                }
                Spacer(Modifier.height(AppDimens.spaceLg))
                Text("Now playing • 2:34 / 4:12")
            }
        },
    ) { padding ->
        ShowcaseScaffold("Music Player Sheet", onBack, modifier = Modifier.padding(padding)) {
            Text("Drag the sheet up to expand the player.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShoppingCartPersistentSheet(onBack: () -> Unit) {
    val scaffoldState = rememberBottomSheetScaffoldState()
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetPeekHeight = 72.dp,
        sheetContent = {
            Column(Modifier.padding(AppDimens.spaceLg)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceSm)) {
                        Icon(Icons.Default.ShoppingCart, null)
                        Text("3 items")
                    }
                    Text("$149.99", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
                PrimaryButton("Checkout", onClick = {}, modifier = Modifier.padding(top = AppDimens.spaceMd))
            }
        },
    ) { padding ->
        ShowcaseScaffold("Shopping Cart Sheet", onBack, modifier = Modifier.padding(padding)) {
            Text("Persistent cart summary at the bottom.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChatActionsPersistentSheet(onBack: () -> Unit) {
    val scaffoldState = rememberBottomSheetScaffoldState()
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetPeekHeight = 64.dp,
        sheetContent = {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(AppDimens.spaceLg),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                listOf("Reply", "Forward", "Pin", "Delete").forEach { Text(it, style = MaterialTheme.typography.labelLarge) }
            }
        },
    ) { padding ->
        ShowcaseScaffold("Chat Actions Sheet", onBack, modifier = Modifier.padding(padding)) {
            Text("Swipe up for chat quick actions.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DraggableMapsSheet(onBack: () -> Unit) {
    DraggableSheetDemo("Maps Style Sheet", "Place details with snap points", onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DraggableDeliverySheet(onBack: () -> Unit) {
    DraggableSheetDemo("Delivery Tracking", "Track your order in real-time", onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DraggableRideSheet(onBack: () -> Unit) {
    DraggableSheetDemo("Ride Booking", "Select pickup and destination", onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DraggableSheetDemo(title: String, subtitle: String, onBack: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    val scope = rememberCoroutineScope()
    ShowcaseScaffold(title, onBack, documentation = "Draggable sheet with expand/collapse via snap points.") {
        Text(subtitle)
        Spacer(Modifier.height(AppDimens.spaceLg))
        Button(onClick = { scope.launch { sheetState.expand() } }) { Text("Expand Sheet") }
    }
    ModalBottomSheet(onDismissRequest = {}, sheetState = sheetState, shape = BottomSheetShape, dragHandle = { BottomSheetDefaults.DragHandle() }) {
        Column(Modifier.padding(AppDimens.spaceXl)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(subtitle, modifier = Modifier.padding(top = AppDimens.spaceSm))
            Spacer(Modifier.height(120.dp))
        }
    }
}

private val modalEntries = listOf(
    ShowcaseEntry("c", "Confirmation", "", BottomSheetsShowcaseRoutes.CONFIRMATION),
    ShowcaseEntry("a", "Action", "", BottomSheetsShowcaseRoutes.ACTION),
    ShowcaseEntry("p", "Profile", "", BottomSheetsShowcaseRoutes.PROFILE),
    ShowcaseEntry("f", "Filter", "", BottomSheetsShowcaseRoutes.FILTER),
    ShowcaseEntry("s", "Sort", "", BottomSheetsShowcaseRoutes.SORT),
)
private val persistentEntries = listOf(
    ShowcaseEntry("m", "Music Player", "", BottomSheetsShowcaseRoutes.MUSIC),
    ShowcaseEntry("c", "Shopping Cart", "", BottomSheetsShowcaseRoutes.CART),
    ShowcaseEntry("ch", "Chat Actions", "", BottomSheetsShowcaseRoutes.CHAT),
)
private val draggableEntries = listOf(
    ShowcaseEntry("m", "Maps Style", "", BottomSheetsShowcaseRoutes.MAPS),
    ShowcaseEntry("d", "Delivery Tracking", "", BottomSheetsShowcaseRoutes.DELIVERY),
    ShowcaseEntry("r", "Ride Booking", "", BottomSheetsShowcaseRoutes.RIDE),
)
