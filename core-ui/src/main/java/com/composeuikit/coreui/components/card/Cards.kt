package com.composeuikit.coreui.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.composeuikit.coreui.preview.AppPreview
import com.composeuikit.coreui.preview.PreviewContainer
import com.composeuikit.coreui.theme.AppDimens
import com.composeuikit.coreui.theme.AppGradients
import com.composeuikit.coreui.theme.CardShape
import com.composeuikit.coreui.theme.GlassDark
import com.composeuikit.coreui.theme.GlassLight
import com.composeuikit.coreui.theme.SuccessGreen

@Composable
fun ProfileCard(
    name: String,
    subtitle: String,
    avatarUrl: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    Card(
        onClick = onClick ?: {},
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        elevation = CardDefaults.cardElevation(AppDimens.elevationMd),
    ) {
        Row(
            modifier = Modifier.padding(AppDimens.spaceLg),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = avatarUrl,
                contentDescription = "Avatar of $name",
                modifier = Modifier
                    .size(AppDimens.avatarSizeLg)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
            )
            Column(Modifier.padding(start = AppDimens.spaceLg)) {
                Text(name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun StatsCard(
    title: String,
    value: String,
    change: Float,
    modifier: Modifier = Modifier,
) {
    val isPositive = change >= 0
    Card(
        modifier = modifier.semantics { contentDescription = "$title: $value" },
        shape = CardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Column(Modifier.padding(AppDimens.spaceLg)) {
            Text(title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(AppDimens.spaceSm))
            Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.TrendingUp,
                    contentDescription = null,
                    tint = if (isPositive) SuccessGreen else MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    "${if (isPositive) "+" else ""}${"%.1f".format(change)}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isPositive) SuccessGreen else MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(start = AppDimens.spaceXs),
                )
            }
        }
    }
}

@Composable
fun GlassmorphismCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .clip(CardShape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(GlassLight.copy(alpha = 0.25f), GlassDark.copy(alpha = 0.1f)),
                ),
            )
            .border(1.dp, Color.White.copy(alpha = 0.2f), CardShape)
            .padding(AppDimens.spaceLg),
    ) {
        content()
    }
}

@Composable
fun DashboardCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    gradient: Brush = AppGradients.ocean,
) {
    Card(
        modifier = modifier.fillMaxWidth().height(140.dp),
        shape = CardShape,
    ) {
        Box(Modifier.background(gradient).padding(AppDimens.spaceLg)) {
            Column {
                Text(title, color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(AppDimens.spaceSm))
                Text(description, color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun ProductCard(
    name: String,
    price: String,
    imageUrl: String,
    rating: Float,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = CardShape,
        elevation = CardDefaults.cardElevation(AppDimens.elevationSm),
    ) {
        Column {
            AsyncImage(
                model = imageUrl,
                contentDescription = name,
                modifier = Modifier.fillMaxWidth().height(140.dp),
                contentScale = ContentScale.Crop,
            )
            Column(Modifier.padding(AppDimens.spaceMd)) {
                Text(name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, maxLines = 1)
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(price, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text("★ $rating", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
fun NeumorphismCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val bg = MaterialTheme.colorScheme.surface
    Box(
        modifier = modifier
            .clip(CardShape)
            .background(bg)
            .padding(AppDimens.spaceLg),
    ) {
        content()
    }
}

@AppPreview
@Composable
private fun CardsPreview() {
    PreviewContainer {
        Column(Modifier.padding(AppDimens.spaceLg), verticalArrangement = Arrangement.spacedBy(AppDimens.spaceMd)) {
            StatsCard("Revenue", "$12,400", 15.3f)
            GlassmorphismCard { Text("Glass effect card") }
        }
    }
}
