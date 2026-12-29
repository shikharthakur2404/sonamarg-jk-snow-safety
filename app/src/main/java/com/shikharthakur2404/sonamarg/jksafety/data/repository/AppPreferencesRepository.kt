package com.shikharthakur2404.sonamarg.jksafety.data.repository

import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreference
import kotlinx.coroutines.flow.Flow

interface AppPreferencesRepository {
    fun observeAll(): Flow<List<AppPreference>>

    suspend fun upsert(preference: AppPreference)
}
