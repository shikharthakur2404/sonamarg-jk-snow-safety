package com.shikharthakur2404.sonamarg.jksafety.di

import android.content.Context
import androidx.room.Room
import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreferenceDao
import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItemDao
import com.shikharthakur2404.sonamarg.jksafety.data.local.SafetyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideSafetyDatabase(
        @ApplicationContext context: Context,
    ): SafetyDatabase = Room.databaseBuilder(
        context,
        SafetyDatabase::class.java,
        "safety.db",
    ).addMigrations(SafetyDatabase.MIGRATION_1_2).build()

    @Provides
    fun provideAppPreferenceDao(database: SafetyDatabase): AppPreferenceDao =
        database.appPreferenceDao()

    @Provides
    fun provideChecklistItemDao(database: SafetyDatabase): ChecklistItemDao =
        database.checklistItemDao()
}
