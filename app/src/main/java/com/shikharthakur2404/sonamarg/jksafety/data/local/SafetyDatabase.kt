package com.shikharthakur2404.sonamarg.jksafety.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AppPreference::class], version = 1, exportSchema = false)
abstract class SafetyDatabase : RoomDatabase() {
    abstract fun appPreferenceDao(): AppPreferenceDao
}
