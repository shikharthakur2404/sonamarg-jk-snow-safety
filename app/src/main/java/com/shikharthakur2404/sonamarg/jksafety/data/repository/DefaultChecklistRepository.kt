package com.shikharthakur2404.sonamarg.jksafety.data.repository

import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItem
import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItemDao
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class DefaultChecklistRepository @Inject constructor(
    private val checklistItemDao: ChecklistItemDao,
) : ChecklistRepository {
    override fun observeItems(): Flow<List<ChecklistItem>> = checklistItemDao.observeAll()

    override suspend fun seedDefaults() {
        checklistItemDao.insertDefaults(
            listOf(
                ChecklistItem("weather", "Check the latest weather forecast", position = 0),
                ChecklistItem("advisories", "Read current official weather and road advisories", position = 1),
                ChecklistItem("share-route", "Share your route and expected return with someone", position = 2),
                ChecklistItem("phone", "Charge your phone and pack a power bank", position = 3),
                ChecklistItem("layers", "Pack warm layers and waterproof outerwear", position = 4),
                ChecklistItem("essentials", "Pack water, snacks, and any regular medicines", position = 5),
                ChecklistItem("emergency-number", "Keep emergency number 112 accessible", position = 6),
            ),
        )
    }

    override suspend fun update(item: ChecklistItem) {
        checklistItemDao.update(item)
    }
}
