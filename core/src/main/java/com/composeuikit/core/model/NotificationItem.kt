package com.composeuikit.core.model

data class NotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val isRead: Boolean,
    val type: NotificationType,
)

enum class NotificationType {
    INFO,
    SUCCESS,
    WARNING,
    PROMO,
}
