package com.example.weather.common

import com.example.weather.common.data.LocationRepository
import com.example.weather.common.data.local.model.SavedLocation
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import java.io.IOException

class FakeLocationRepository : LocationRepository {
    var shouldThrowOnSave = false
    var shouldThrowOnGet = false

    var shouldThrowCancellationException = false
    var savedLocation = MutableStateFlow(
        SavedLocation(
            latitude = -23.5505,
            longitude = -46.6333,
            timezone = "America/Sao_Paulo",
            cityName = "São Paulo"
        )
    )

    override suspend fun saveLocation(
        latitude: Double,
        longitude: Double,
        timezone: String,
        cityName: String
    ) {
        if (shouldThrowOnSave) {
            throw IOException("Failed to save location")
        }
        savedLocation.value = SavedLocation(
            latitude = latitude,
            longitude = longitude,
            timezone = timezone,
            cityName = cityName
        )
    }

    override fun getLocation(): Flow<SavedLocation> {
        return flow {
            if (shouldThrowOnGet) {
                throw IOException(
                    "Failed to load location"
                )
            }
            if(shouldThrowCancellationException){
                throw CancellationException("Location loading cancelled")
            }
            emitAll(savedLocation)
        }
    }
}