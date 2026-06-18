package com.composeuikit.coreui.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.CardShape

/**
 * Standard scaffold for showcase demo screens with docs and theme controls.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowcaseScaffold(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    documentation: String = "",
    codeExample: String = "",
    showPalettePicker: Boolean = false,
    selectedPalette: ChartPalette = ChartPalette.MaterialYou,
    onPaletteChange: (ChartPalette) -> Unit = {},
    content: @Composable () -> Unit,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(title, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(AppDimens.screenPaddingHorizontal),
        ) {
            if (showPalettePicker) {
                PalettePicker(selectedPalette, onPaletteChange)
                Spacer(Modifier.height(AppDimens.spaceMd))
            }
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = CardShape,
                elevation = CardDefaults.cardElevation(AppDimens.elevationSm),
            ) {
                Column(Modifier.padding(AppDimens.spaceLg)) {
                    content()
                }
            }
            if (documentation.isNotBlank()) {
                Spacer(Modifier.height(AppDimens.spaceLg))
                ShowcaseSection("Documentation") {
                    Text(documentation, style = MaterialTheme.typography.bodyMedium)
                }
            }
            if (codeExample.isNotBlank()) {
                Spacer(Modifier.height(AppDimens.spaceMd))
                ShowcaseSection("Usage") {
                    Text(
                        codeExample,
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceVariant, CardShape)
                            .padding(AppDimens.spaceMd),
                    )
                }
            }
            Spacer(Modifier.height(AppDimens.space4xl))
        }
    }
}

@Composable
fun ShowcaseHubScreen(
    title: String,
    subtitle: String,
    entries: List<ShowcaseEntry>,
    onEntryClick: (ShowcaseEntry) -> Unit,
    onBack: (() -> Unit)? = null,
    heroContent: (@Composable () -> Unit)? = null,
) {
    Column(Modifier.fillMaxSize()) {
        if (onBack != null) {
            Row(Modifier.padding(AppDimens.spaceMd)) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            }
        }
        Column(Modifier.padding(horizontal = AppDimens.screenPaddingHorizontal)) {
            Text(title, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(AppDimens.spaceLg))
            heroContent?.invoke()
            Spacer(Modifier.height(AppDimens.spaceLg))
        }
        androidx.compose.foundation.lazy.LazyColumn(
            contentPadding = PaddingValues(horizontal = AppDimens.screenPaddingHorizontal, vertical = AppDimens.spaceSm),
            verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd),
        ) {
            items(entries.size) { index ->
                val entry = entries[index]
                ShowcaseEntryCard(entry, onClick = { onEntryClick(entry) })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowcaseEntryCard(entry: ShowcaseEntry, onClick: () -> Unit) {
    Card(onClick = onClick, shape = CardShape) {
        Row(Modifier.padding(AppDimens.spaceLg), horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceMd)) {
            if (entry.emoji.isNotEmpty()) {
                Text(entry.emoji, style = MaterialTheme.typography.headlineMedium)
            }
            Column {
                Text(entry.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(entry.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun ShowcaseSection(title: String, content: @Composable () -> Unit) {
    Column {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(AppDimens.spaceSm))
        content()
    }
}

@Composable
private fun PalettePicker(selected: ChartPalette, onSelected: (ChartPalette) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(AppDimens.spaceSm)) {
        ChartPalette.entries.forEach { palette ->
            FilterChip(
                selected = palette == selected,
                onClick = { onSelected(palette) },
                label = { Text(palette.label, style = MaterialTheme.typography.labelSmall) },
            )
        }
    }
}

@AppPreview
@Composable
private fun ShowcaseScaffoldPreview() {
    PreviewScreen {
        Text("Showcase Preview")
    }
}
