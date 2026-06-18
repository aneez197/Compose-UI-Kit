package com.composeuikit.feature.dialogsshowcase

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.components.card.GlassmorphismCard
import com.composeuikit.coreui.components.dialog.ErrorDialog
import com.composeuikit.coreui.components.dialog.RatingDialog
import com.composeuikit.coreui.components.dialog.SuccessDialog
import com.composeuikit.coreui.showcase.ShowcaseEntry
import com.composeuikit.coreui.showcase.ShowcaseHubScreen
import com.composeuikit.coreui.showcase.ShowcaseScaffold
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.CardShape
import com.composeuikit.coreui.theme.SuccessGreen
import com.composeuikit.coreui.theme.WarningAmber

fun NavGraphBuilder.dialogsShowcaseGraph(navController: NavHostController) {
    composable(DialogsShowcaseRoutes.ROOT) {
        ShowcaseHubScreen(
            title = "Dialog Showcase",
            subtitle = "Standard, advanced & custom dialogs",
            entries = listOf(
                ShowcaseEntry("s", "Standard Dialogs", "Success, error, warning, info", DialogsShowcaseRoutes.STANDARD_HUB, "✅"),
                ShowcaseEntry("a", "Advanced Dialogs", "Delete, logout, payment, rating", DialogsShowcaseRoutes.ADVANCED_HUB, "⚡"),
                ShowcaseEntry("c", "Custom Dialogs", "Glass, animated, Lottie, fullscreen", DialogsShowcaseRoutes.CUSTOM_HUB, "✨"),
            ),
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }

    composable(DialogsShowcaseRoutes.STANDARD_HUB) {
        ShowcaseHubScreen(
            title = "Standard Dialogs",
            subtitle = "Alert dialog variations",
            entries = standardEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    dialogDemo(DialogsShowcaseRoutes.SUCCESS, "Success Dialog", navController) { onDismiss ->
        SuccessDialog("Success!", "Your changes have been saved.", onDismiss)
    }
    dialogDemo(DialogsShowcaseRoutes.ERROR, "Error Dialog", navController) { onDismiss ->
        ErrorDialog("Error", "Something went wrong. Please try again.", onDismiss, onRetry = onDismiss)
    }
    dialogDemo(DialogsShowcaseRoutes.WARNING, "Warning Dialog", navController) { onDismiss ->
        AlertDialog(
            onDismissRequest = onDismiss,
            icon = { Icon(Icons.Default.Warning, null, tint = WarningAmber) },
            title = { Text("Warning") },
            text = { Text("This action may have unintended consequences.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Proceed") } },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        )
    }
    dialogDemo(DialogsShowcaseRoutes.INFO, "Info Dialog", navController) { onDismiss ->
        AlertDialog(
            onDismissRequest = onDismiss,
            icon = { Icon(Icons.Default.Info, null, tint = MaterialTheme.colorScheme.primary) },
            title = { Text("Information") },
            text = { Text("A new version of the app is available.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("OK") } },
        )
    }

    composable(DialogsShowcaseRoutes.ADVANCED_HUB) {
        ShowcaseHubScreen(
            title = "Advanced Dialogs",
            subtitle = "Confirmation & feedback flows",
            entries = advancedEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    dialogDemo(DialogsShowcaseRoutes.DELETE, "Delete Confirmation", navController) { onDismiss ->
        AlertDialog(onDismissRequest = onDismiss, title = { Text("Delete Item?") }, text = { Text("This cannot be undone.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Delete", color = MaterialTheme.colorScheme.error) } },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } })
    }
    dialogDemo(DialogsShowcaseRoutes.EXIT, "Exit Confirmation", navController) { onDismiss ->
        AlertDialog(onDismissRequest = onDismiss, title = { Text("Exit App?") }, text = { Text("Unsaved changes will be lost.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Exit") } },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Stay") } })
    }
    dialogDemo(DialogsShowcaseRoutes.LOGOUT, "Logout Dialog", navController) { onDismiss ->
        AlertDialog(onDismissRequest = onDismiss, title = { Text("Log Out?") }, text = { Text("You'll need to sign in again.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Log Out") } },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } })
    }
    dialogDemo(DialogsShowcaseRoutes.PAYMENT, "Payment Success", navController) { onDismiss ->
        AlertDialog(onDismissRequest = onDismiss,
            icon = { Icon(Icons.Default.CheckCircle, null, tint = SuccessGreen) },
            title = { Text("Payment Successful") },
            text = { Text("Your payment of $49.99 was processed.") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Done") } })
    }
    dialogDemo(DialogsShowcaseRoutes.RATING, "Rating Dialog", navController) { onDismiss ->
        RatingDialog("Rate our app", onRate = {}, onDismiss = onDismiss)
    }
    dialogDemo(DialogsShowcaseRoutes.FEEDBACK, "Feedback Dialog", navController) { onDismiss ->
        AlertDialog(onDismissRequest = onDismiss, title = { Text("Send Feedback") }, text = { Text("We'd love to hear from you!") },
            confirmButton = { TextButton(onClick = onDismiss) { Text("Submit") } },
            dismissButton = { TextButton(onClick = onDismiss) { Text("Later") } })
    }

    composable(DialogsShowcaseRoutes.CUSTOM_HUB) {
        ShowcaseHubScreen(
            title = "Custom Dialogs",
            subtitle = "Premium visual effects",
            entries = customEntries,
            onEntryClick = { navController.navigate(it.route) },
            onBack = { navController.popBackStack() },
        )
    }
    composable(DialogsShowcaseRoutes.GLASS) { GlassDialogDemo { navController.popBackStack() } }
    composable(DialogsShowcaseRoutes.ANIMATED) { AnimatedDialogDemo { navController.popBackStack() } }
    composable(DialogsShowcaseRoutes.LOTTIE) { LottieDialogDemo { navController.popBackStack() } }
    composable(DialogsShowcaseRoutes.FULLSCREEN) { FullScreenDialogDemo { navController.popBackStack() } }
}

private fun NavGraphBuilder.dialogDemo(route: String, title: String, navController: NavHostController, dialog: @Composable (() -> Unit) -> Unit) {
    composable(route) {
        var show by remember { mutableStateOf(true) }
        ShowcaseScaffold(title, { navController.popBackStack() }, codeExample = "AlertDialog(onDismissRequest = { }) { }") {
            PrimaryButton("Show Dialog", onClick = { show = true })
        }
        if (show) dialog { show = false }
    }
}

@Composable
private fun GlassDialogDemo(onBack: () -> Unit) {
    var show by remember { mutableStateOf(true) }
    ShowcaseScaffold("Glassmorphism Dialog", onBack) { PrimaryButton("Show", onClick = { show = true }) }
    if (show) {
        Dialog(onDismissRequest = { show = false }) {
            GlassmorphismCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(AppDimens.spaceLg)) {
                    Text("Glass Dialog", fontWeight = FontWeight.Bold)
                    Text("Frosted glass effect with blur-style gradient.")
                    TextButton(onClick = { show = false }) { Text("Close") }
                }
            }
        }
    }
}

@Composable
private fun AnimatedDialogDemo(onBack: () -> Unit) {
    var show by remember { mutableStateOf(true) }
    ShowcaseScaffold("Animated Dialog", onBack) { PrimaryButton("Show", onClick = { show = true }) }
    AnimatedVisibility(visible = show, enter = fadeIn(tween(300)) + scaleIn(), exit = fadeOut() + scaleOut()) {
        Dialog(onDismissRequest = { show = false }) {
            Box(Modifier.background(MaterialTheme.colorScheme.surface, CardShape).padding(AppDimens.spaceXl)) {
                Column {
                    Text("Animated Entry", fontWeight = FontWeight.Bold)
                    TextButton(onClick = { show = false }) { Text("Close") }
                }
            }
        }
    }
}

@Composable
private fun LottieDialogDemo(onBack: () -> Unit) {
    var show by remember { mutableStateOf(true) }
    ShowcaseScaffold("Lottie Dialog", onBack, documentation = "Integrate Lottie animations in dialog content.") {
        PrimaryButton("Show", onClick = { show = true })
    }
    if (show) {
        Dialog(onDismissRequest = { show = false }) {
            Column(Modifier.background(MaterialTheme.colorScheme.surface, CardShape).padding(AppDimens.spaceXl), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🎉", style = MaterialTheme.typography.displayMedium)
                Text("Success!", fontWeight = FontWeight.Bold)
                Text("Lottie animation placeholder", textAlign = TextAlign.Center)
                TextButton(onClick = { show = false }) { Text("Close") }
            }
        }
    }
}

@Composable
private fun FullScreenDialogDemo(onBack: () -> Unit) {
    var show by remember { mutableStateOf(true) }
    ShowcaseScaffold("Full Screen Dialog", onBack) { PrimaryButton("Show", onClick = { show = true }) }
    if (show) {
        Dialog(onDismissRequest = { show = false }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
            Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Full Screen Dialog", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    TextButton(onClick = { show = false }) { Text("Close") }
                }
            }
        }
    }
}

private val standardEntries = listOf(
    ShowcaseEntry("s", "Success", "", DialogsShowcaseRoutes.SUCCESS),
    ShowcaseEntry("e", "Error", "", DialogsShowcaseRoutes.ERROR),
    ShowcaseEntry("w", "Warning", "", DialogsShowcaseRoutes.WARNING),
    ShowcaseEntry("i", "Info", "", DialogsShowcaseRoutes.INFO),
)
private val advancedEntries = listOf(
    ShowcaseEntry("d", "Delete", "", DialogsShowcaseRoutes.DELETE),
    ShowcaseEntry("x", "Exit", "", DialogsShowcaseRoutes.EXIT),
    ShowcaseEntry("l", "Logout", "", DialogsShowcaseRoutes.LOGOUT),
    ShowcaseEntry("p", "Payment", "", DialogsShowcaseRoutes.PAYMENT),
    ShowcaseEntry("r", "Rating", "", DialogsShowcaseRoutes.RATING),
    ShowcaseEntry("f", "Feedback", "", DialogsShowcaseRoutes.FEEDBACK),
)
private val customEntries = listOf(
    ShowcaseEntry("g", "Glassmorphism", "", DialogsShowcaseRoutes.GLASS),
    ShowcaseEntry("a", "Animated", "", DialogsShowcaseRoutes.ANIMATED),
    ShowcaseEntry("l", "Lottie", "", DialogsShowcaseRoutes.LOTTIE),
    ShowcaseEntry("f", "Full Screen", "", DialogsShowcaseRoutes.FULLSCREEN),
)
