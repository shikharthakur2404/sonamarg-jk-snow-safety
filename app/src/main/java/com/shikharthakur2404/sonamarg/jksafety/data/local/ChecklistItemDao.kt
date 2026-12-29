package com.shikharthakur2404.sonamarg.jksafety.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistItemDao {
    @Query("SELECT * FROM checklist_items ORDER BY position")
    fun observeAll(): Flow<List<ChecklistItem>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDefaults(items: List<ChecklistItem>)

    @Update
    suspend fun update(item: ChecklistItem)
}
