package com.shikharthakur2404.sonamarg.jksafety.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shikharthakur2404.sonamarg.jksafety.data.weather.WeatherForecast
import com.shikharthakur2404.sonamarg.jksafety.data.weather.OpenMeteoWeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Loaded(val forecast: WeatherForecast) : WeatherUiState
    data class Failed(val message: String) : WeatherUiState
}

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: OpenMeteoWeatherRepository,
) : ViewModel() {
    private val _state = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val state: StateFlow<WeatherUiState> = _state.asStateFlow()

    fun refresh() {
        viewModelScope.launch {
            _state.value = WeatherUiState.Loading
            try {
                _state.value = WeatherUiState.Loaded(repository.loadForecast())
            } catch (exception: IOException) {
                _state.value = WeatherUiState.Failed(
                    exception.message ?: "Could not load the forecast. Check your connection and try again.",
                )
            }
        }
    }
}
