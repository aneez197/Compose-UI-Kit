package com.composeuikit.coreui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * Material 3 shape scale for consistent corner radii.
 */
val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(AppDimens.radiusXs),
    small = RoundedCornerShape(AppDimens.radiusSm),
    medium = RoundedCornerShape(AppDimens.radiusMd),
    large = RoundedCornerShape(AppDimens.radiusLg),
    extraLarge = RoundedCornerShape(AppDimens.radiusXl),
)

val CardShape = RoundedCornerShape(AppDimens.radiusLg)
val ButtonShape = RoundedCornerShape(AppDimens.radiusMd)
val BottomSheetShape = RoundedCornerShape(topStart = AppDimens.radiusXl, topEnd = AppDimens.radiusXl)
val ChipShape = RoundedCornerShape(AppDimens.radiusFull)
