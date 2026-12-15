package com.example.weather.common.presentation.model

import com.example.weather.common.data.local.model.SavedLocation

data class StartupUiState(
    val isLoading: Boolean = true,
    val savedLocation: SavedLocation? = null,
    val isError: Boolean = false
)
