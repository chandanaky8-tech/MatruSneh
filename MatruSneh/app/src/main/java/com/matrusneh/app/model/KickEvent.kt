package com.matrusneh.app.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kick_events")
data class KickEvent(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val date: String = "",      // "yyyy-MM-dd"
    val hour: Int = 0           // hour of day 0-23
)
