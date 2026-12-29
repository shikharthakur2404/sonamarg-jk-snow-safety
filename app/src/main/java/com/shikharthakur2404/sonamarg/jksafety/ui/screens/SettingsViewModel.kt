package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shikharthakur2404.sonamarg.jksafety.data.local.AppPreference
import com.shikharthakur2404.sonamarg.jksafety.data.repository.AppPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: AppPreferencesRepository,
) : ViewModel() {
    val preferences: StateFlow<List<AppPreference>> = repository.observeAll().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    val darkMode: StateFlow<Boolean> = preferences.map { items ->
        items.firstOrNull { it.key == DARK_MODE_KEY }?.value?.toBooleanStrictOrNull() ?: false
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = false,
    )

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.upsert(AppPreference(DARK_MODE_KEY, enabled.toString()))
        }
    }

    private companion object {
        const val DARK_MODE_KEY = "dark_mode"
    }
}
