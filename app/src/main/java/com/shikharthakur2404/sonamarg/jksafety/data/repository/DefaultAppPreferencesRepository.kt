package com.shikharthakur2404.sonamarg.jksafety.data.repository

import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreference
import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreferenceDao
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class DefaultAppPreferencesRepository @Inject constructor(
    private val appPreferenceDao: AppPreferenceDao,
) : AppPreferencesRepository {
    override fun observeAll(): Flow<List<AppPreference>> = appPreferenceDao.observeAll()

    override suspend fun upsert(preference: AppPreference) {
        appPreferenceDao.upsert(preference)
    }
}
