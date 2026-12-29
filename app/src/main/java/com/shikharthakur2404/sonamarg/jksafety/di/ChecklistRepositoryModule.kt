package com.shikharthakur2404.sonamarg.jksafety.di

import com.shikharthakur2404.sonamarg.jksafety.data.repository.ChecklistRepository
import com.shikharthakur2404.sonamarg.jksafety.data.repository.DefaultChecklistRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class ChecklistRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindChecklistRepository(
        repository: DefaultChecklistRepository,
    ): ChecklistRepository
}
