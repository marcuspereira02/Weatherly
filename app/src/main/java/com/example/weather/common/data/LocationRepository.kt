package com.example.weather.common.data

import com.example.weather.common.data.local.model.SavedLocation
import kotlinx.coroutines.flow.Flow

interface LocationRepository {
    suspend fun saveLocation(
        latitude: Double,
        longitude: Double,
        timezone: String,
        cityName: String
    )

    fun getLocation(): Flow<SavedLocation>
}