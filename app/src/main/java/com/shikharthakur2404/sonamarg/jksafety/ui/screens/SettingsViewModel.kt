package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreference
import com.shikharthakur2404.sonamarg.jksafety.data.repository.AppPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class SettingsViewModel @Inject constructor(
    repository: AppPreferencesRepository,
) : ViewModel() {
    val preferences: StateFlow<List<AppPreference>> = repository.observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )
}
