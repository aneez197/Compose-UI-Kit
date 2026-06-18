package com.composeuikit.feature.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.composeuikit.core.data.SampleDataGenerator
import com.composeuikit.coreui.components.button.AnimatedButton
import com.composeuikit.coreui.components.button.AppIconButton
import com.composeuikit.coreui.components.button.GradientButton
import com.composeuikit.coreui.components.button.LoadingButton
import com.composeuikit.coreui.components.button.OutlineButton
import com.composeuikit.coreui.components.button.PrimaryButton
import com.composeuikit.coreui.components.button.SecondaryButton
import com.composeuikit.coreui.components.card.GlassmorphismCard
import com.composeuikit.coreui.components.card.NeumorphismCard
import com.composeuikit.coreui.components.card.ProductCard
import com.composeuikit.coreui.components.card.StatsCard
import com.composeuikit.coreui.components.list.ExpandableListItem
import com.composeuikit.coreui.components.list.SwipeActionListItem
import com.composeuikit.coreui.components.loader.CircularLoader
import com.composeuikit.coreui.components.loader.PulseLoader
import com.composeuikit.coreui.components.loader.ShimmerLoader
import com.composeuikit.coreui.components.loader.SkeletonLoader
import com.composeuikit.coreui.components.navigation.AnimatedTabLayout
import com.composeuikit.coreui.components.textfield.ExpandableField
import com.composeuikit.coreui.components.textfield.PasswordField
import com.composeuikit.coreui.components.textfield.SearchField
import com.composeuikit.coreui.components.utility.EmptyState
import com.composeuikit.coreui.components.utility.RetryComponent
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewScreen
import com.composeuikit.coreui.theme.AppDimens

@Composable
fun ComponentsShowcaseScreen() {
    var showLoaders by remember { mutableStateOf(true) }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(AppDimens.screenPaddingHorizontal),
    ) {
        Spacer(Modifier.height(AppDimens.spaceLg))
        Text("Component Library", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(AppDimens.spaceXl))

        SectionTitle("Buttons")
        PrimaryButton("Primary Button", onClick = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        SecondaryButton("Secondary Button", onClick = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        GradientButton("Gradient Button", onClick = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        LoadingButton("Loading", onClick = {}, isLoading = false)
        Spacer(Modifier.height(AppDimens.spaceSm))
        OutlineButton("Outline", onClick = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        AnimatedButton("Animated", onClick = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        AppIconButton(Icons.Default.Favorite, onClick = {}, contentDescription = "Favorite")

        SectionTitle("Text Fields")
        SearchField("", onValueChange = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        PasswordField("", onValueChange = {})
        Spacer(Modifier.height(AppDimens.spaceSm))
        ExpandableField("Notes", "This is an expandable field with additional content that can be shown or hidden.")

        SectionTitle("Cards")
        StatsCard("Revenue", "$12,400", 15.3f)
        Spacer(Modifier.height(AppDimens.spaceSm))
        GlassmorphismCard(Modifier.fillMaxWidth()) { Text("Glassmorphism effect") }
        Spacer(Modifier.height(AppDimens.spaceSm))
        NeumorphismCard(Modifier.fillMaxWidth()) { Text("Neumorphism style") }
        Spacer(Modifier.height(AppDimens.spaceSm))
        val product = SampleDataGenerator.products().first()
        ProductCard(product.name, product.price, product.imageUrl, product.rating)

        SectionTitle("Loaders")
        AnimatedVisibility(showLoaders, enter = fadeIn(), exit = fadeOut()) {
            Column(verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd)) {
                CircularLoader()
                PulseLoader()
                ShimmerLoader()
                SkeletonLoader()
            }
        }

        SectionTitle("Lists")
        ExpandableListItem(
            title = "Expandable Item",
            subtitle = "Tap to expand",
            expandedContent = { Text("Hidden content revealed with animation") }
        )
        SwipeActionListItem("Swipe to delete", onDelete = {})

        SectionTitle("Navigation")
        AnimatedTabLayout(listOf("Tab 1", "Tab 2", "Tab 3")) { index ->
            Text("Content for tab ${index + 1}", modifier = Modifier.padding(AppDimens.spaceLg))
        }

        SectionTitle("Utility")
        RetryComponent("Something went wrong", onRetry = {})
        Spacer(Modifier.height(AppDimens.space4xl))
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = AppDimens.spaceLg),
    )
}

@AppPreview
@Composable
private fun ShowcasePreview() {
    PreviewScreen {
        PrimaryButton("Preview", onClick = {})
    }
}
