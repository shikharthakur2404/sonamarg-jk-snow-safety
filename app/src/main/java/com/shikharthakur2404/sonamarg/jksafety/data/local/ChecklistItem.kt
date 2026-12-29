package com.shikharthakur2404.sonamarg.jksafety.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_items")
data class ChecklistItem(
    @PrimaryKey val id: String,
    val title: String,
    val checked: Boolean = false,
    val position: Int,
)
