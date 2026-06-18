package com.composeuikit.core.model

/**
 * Represents a single metric displayed on dashboard screens.
 */
data class DashboardMetric(
    val id: String,
    val title: String,
    val value: String,
    val change: Float,
    val icon: String = "",
)
