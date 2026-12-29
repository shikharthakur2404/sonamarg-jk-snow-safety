package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shikharthakur2404.sonamarg.jksafety.data.local.ChecklistItem
import com.shikharthakur2404.sonamarg.jksafety.data.repository.ChecklistRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ChecklistViewModel @Inject constructor(
    private val repository: ChecklistRepository,
) : ViewModel() {
    val items: StateFlow<List<ChecklistItem>> = repository.observeItems().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    init {
        viewModelScope.launch {
            repository.seedDefaults()
        }
    }

    fun setChecked(item: ChecklistItem, checked: Boolean) {
        viewModelScope.launch {
            repository.update(item.copy(checked = checked))
        }
    }
}
