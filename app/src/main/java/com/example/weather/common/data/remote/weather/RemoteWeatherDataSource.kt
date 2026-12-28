package com.example.weather.common.data.remote.weather

import com.example.weather.common.model.Weather

interface RemoteWeatherDataSource {
    suspend fun getWeatherResult(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): Result<Weather>
}