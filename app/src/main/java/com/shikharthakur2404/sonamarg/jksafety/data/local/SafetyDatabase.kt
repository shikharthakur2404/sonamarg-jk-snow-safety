package com.shikharthakur2404.sonamarg.jksafety.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [AppPreference::class, ChecklistItem::class],
    version = 2,
    exportSchema = false,
)
abstract class SafetyDatabase : RoomDatabase() {
    abstract fun appPreferenceDao(): AppPreferenceDao

    abstract fun checklistItemDao(): ChecklistItemDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS checklist_items (
                        id TEXT NOT NULL PRIMARY KEY,
                        title TEXT NOT NULL,
                        checked INTEGER NOT NULL,
                        position INTEGER NOT NULL
                    )
                    """.trimIndent(),
                )
            }
        }
    }
}
