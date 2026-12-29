package com.shikharthakur2404.sonamarg.jksafety.data.repository

import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItem
import kotlinx.coroutines.flow.Flow

interface ChecklistRepository {
    fun observeItems(): Flow<List<ChecklistItem>>

    suspend fun seedDefaults()

    suspend fun update(item: ChecklistItem)
}
