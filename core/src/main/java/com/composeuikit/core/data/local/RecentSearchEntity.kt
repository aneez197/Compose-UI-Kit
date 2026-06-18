package com.composeuikit.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Demo Room entity for recent search persistence.
 */
@Entity(tableName = "recent_searches")
data class RecentSearchEntity(
    @PrimaryKey val query: String,
    val timestamp: Long = System.currentTimeMillis(),
)
