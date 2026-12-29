package com.shikharthakur2404.sonamarg.jksafety.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface AppPreferenceDao {
    @Query("SELECT * FROM app_preferences ORDER BY `key`")
    fun observeAll(): Flow<List<AppPreference>>

    @Upsert
    suspend fun upsert(preference: AppPreference)
}
