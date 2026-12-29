package com.example.weather.common.data

import com.example.weather.common.data.local.LocationPreferences
import com.example.weather.common.data.local.model.SavedLocation
import kotlinx.coroutines.flow.Flow

class LocationRepositoryImpl(private val local: LocationPreferences) : LocationRepository {
    override suspend fun saveLocation(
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

    override fun getLocation(): Flow<SavedLocation>{
        return local.getLocation()
    }
}