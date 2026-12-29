package com.example.weather.common.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.weather.WeatherlyApplication
import com.example.weather.common.data.LocationRepositoryImpl
import com.example.weather.common.presentation.model.StartupUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class StartupViewModel(
    private val locationRepository: LocationRepositoryImpl
) : ViewModel() {

    private val _uiState = MutableStateFlow(StartupUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadSavedLocation()
    }

    private fun loadSavedLocation() {
        viewModelScope.launch {
            _uiState.value = StartupUiState(isLoading = true)
            try {
                _uiState.value =
                    StartupUiState(
                        isLoading = false,
                        savedLocation = locationRepository.getLocation().first()
                    )

            } catch (ex: CancellationException) {
                throw ex
            } catch (ex: Exception) {
                _uiState.value = StartupUiState(
                    isLoading = false,
                    isError = true
                )
            }
        }
    }

    fun tryAgain(){
        loadSavedLocation()
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                val application = checkNotNull(extras[APPLICATION_KEY]) as WeatherlyApplication
                return StartupViewModel(
                    application.locationRepository
                ) as T
            }
        }
    }
}