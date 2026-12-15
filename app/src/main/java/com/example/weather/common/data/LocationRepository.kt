package com.example.weather.common.data

import com.example.weather.common.data.local.LocationPreferences
import com.example.weather.common.data.local.model.SavedLocation
import kotlinx.coroutines.flow.Flow

class LocationRepository(private val local: LocationPreferences) {

    suspend fun saveLocation(
        latitude: Double,
        longitude: Double,
        timezone: String,
        cityName: String
    ) {
        local.saveLocation(
            latitude,
            longitude,
            timezone,
            cityName
        )
    }

    fun getLocation(): Flow<SavedLocation>{
        return local.getLocation()
    }
}