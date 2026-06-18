package com.composeuikit.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.components.card.ProfileCard
import com.composeuikit.coreui.components.card.StatsCard
import com.composeuikit.coreui.components.textfield.ValidationField
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens

@Composable
fun UserProfileScreen(
    onEditProfile: () -> Unit,
    onSettings: () -> Unit,
    onActivity: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val user by viewModel.user.collectAsState()
    LazyColumn(Modifier.fillMaxSize().padding(AppDimens.screenPaddingHorizontal)) {
        item {
            Spacer(Modifier.height(AppDimens.spaceLg))
            ProfileCard(user.name, user.email, user.avatarUrl, onClick = onEditProfile)
            Spacer(Modifier.height(AppDimens.spaceLg))
            Text(user.bio, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(AppDimens.spaceXl))
            Row(horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceMd)) {
                StatsCard("Projects", "24", 12f, Modifier.weight(1f))
                StatsCard("Followers", "1.2K", 8f, Modifier.weight(1f))
            }
            Spacer(Modifier.height(AppDimens.spaceXl))
        }
        item {
            ListItem(headlineContent = { Text("Edit Profile") }, modifier = Modifier.fillMaxWidth())
            ListItem(headlineContent = { Text("Settings") }, modifier = Modifier.fillMaxWidth())
            ListItem(headlineContent = { Text("Activity") }, modifier = Modifier.fillMaxWidth())
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(onBack: () -> Unit, viewModel: ProfileViewModel = hiltViewModel()) {
    val user by viewModel.user.collectAsState()
    var name by remember(user.name) { mutableStateOf(user.name) }
    var bio by remember(user.bio) { mutableStateOf(user.bio) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
                },
            )
        },
    ) { padding ->
        Column(Modifier.padding(padding).padding(AppDimens.screenPaddingHorizontal)) {
            ValidationField(name, { name = it }, label = "Name") { if (it.isNotBlank()) null else "Required" }
            Spacer(Modifier.height(AppDimens.spaceLg))
            ValidationField(bio, { bio = it }, label = "Bio") { null }
            Spacer(Modifier.height(AppDimens.spaceXl))
            PrimaryButton("Save Changes", onClick = { viewModel.updateProfile(name, bio); onBack() })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    var darkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
            )
        },
    ) { padding ->
        Column(Modifier.padding(padding)) {
            ListItem(
                headlineContent = { Text("Dark Mode") },
                leadingContent = { Icon(Icons.Default.DarkMode, null) },
                trailingContent = { Switch(darkMode, { darkMode = it }) },
            )
            ListItem(
                headlineContent = { Text("Notifications") },
                leadingContent = { Icon(Icons.Default.Notifications, null) },
                trailingContent = { Switch(notifications, { notifications = it }) },
            )
            ListItem(
                headlineContent = { Text("Security") },
                leadingContent = { Icon(Icons.Default.Security, null) },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(onBack: () -> Unit) {
    val activities = remember {
        listOf("Updated profile photo", "Completed onboarding", "Connected Google account", "Enabled 2FA")
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Activity") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
            )
        },
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) {
            items(activities) { activity ->
                ListItem(
                    headlineContent = { Text(activity) },
                    supportingContent = { Text("2 days ago") },
                )
            }
        }
    }
}

@AppPreview
@Composable
private fun ProfilePreview() {
    PreviewScreen {
        ProfileCard("Alexandra Chen", "alex@email.com", SampleDataGenerator.currentUser.avatarUrl)
    }
}
