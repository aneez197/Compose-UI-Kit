package com.composeuikit.core.model

/**
 * Domain model representing an authenticated user profile.
 */
data class User(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String,
    val bio: String = "",
    val location: String = "",
    val joinDate: String = "",
)
