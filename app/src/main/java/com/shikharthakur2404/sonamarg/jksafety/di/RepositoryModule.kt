package com.shikharthakur2404.sonamarg.jksafety.di

import com.shikharthakur2404.sonamarg.jksafety.data.repository.AppPreferencesRepository
import com.shikharthakur2404.sonamarg.jksafety.data.repository.DefaultAppPreferencesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindAppPreferencesRepository(
        repository: DefaultAppPreferencesRepository,
    ): AppPreferencesRepository
}
