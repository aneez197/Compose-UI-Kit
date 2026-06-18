package com.composeuikit.coreui.components.bottomsheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.composeuikit.coreui.components.button.OutlineButton
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewContainer
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.BottomSheetShape

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmationBottomSheet(
    title: String,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, shape = BottomSheetShape) {
        Column(Modifier.padding(AppDimens.spaceXl)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(AppDimens.spaceMd))
            Text(message, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(AppDimens.spaceXl))
            PrimaryButton(confirmText, onClick = onConfirm)
            Spacer(Modifier.height(AppDimens.spaceSm))
            OutlineButton("Cancel", onClick = onDismiss)
            Spacer(Modifier.height(AppDimens.spaceLg))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileBottomSheet(
    name: String,
    email: String,
    onEditProfile: () -> Unit,
    onSettings: () -> Unit,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, shape = BottomSheetShape) {
        Column(Modifier.padding(vertical = AppDimens.spaceLg)) {
            ListItem(
                headlineContent = { Text(name, fontWeight = FontWeight.Bold) },
                supportingContent = { Text(email) },
                leadingContent = { Icon(Icons.Default.Person, contentDescription = null) },
            )
            HorizontalDivider()
            ListItem(
                headlineContent = { Text("Edit Profile") },
                leadingContent = { Icon(Icons.Default.Check, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
            )
            ListItem(
                headlineContent = { Text("Settings") },
                leadingContent = { Icon(Icons.Default.FilterList, contentDescription = null) },
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterBottomSheet(
    filters: List<String>,
    selectedFilters: Set<String>,
    onFilterToggle: (String) -> Unit,
    onApply: () -> Unit,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, shape = BottomSheetShape) {
        Column(Modifier.padding(AppDimens.spaceXl)) {
            Text("Filters", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(AppDimens.spaceLg))
            filters.forEach { filter ->
                val selected = filter in selectedFilters
                ListItem(
                    headlineContent = { Text(filter) },
                    trailingContent = {
                        if (selected) Icon(Icons.Default.Check, contentDescription = "Selected")
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Spacer(Modifier.height(AppDimens.spaceLg))
            PrimaryButton("Apply Filters", onClick = onApply)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionBottomSheet(
    title: String,
    actions: List<Pair<String, () -> Unit>>,
    onDismiss: () -> Unit,
    sheetState: SheetState = rememberModalBottomSheetState(),
) {
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState, shape = BottomSheetShape) {
        Column(Modifier.padding(vertical = AppDimens.spaceMd)) {
            Text(
                title,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = AppDimens.spaceXl, vertical = AppDimens.spaceMd),
            )
            actions.forEach { (label, action) ->
                ListItem(
                    headlineContent = { Text(label) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            ListItem(
                headlineContent = { Text("Cancel", color = MaterialTheme.colorScheme.error) },
                leadingContent = { Icon(Icons.Default.Close, contentDescription = null) },
            )
        }
    }
}

@AppPreview
@Composable
private fun BottomSheetPreview() {
    PreviewContainer {
        Text("Bottom sheets shown at runtime", Modifier.padding(AppDimens.spaceLg))
    }
}
