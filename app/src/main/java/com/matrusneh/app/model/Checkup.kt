package com.matrusneh.app.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checkups")
data class Checkup(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val scheduledDate: Long = 0L,   // epoch millis
    val isCompleted: Boolean = false,
    val notes: String = ""
)
