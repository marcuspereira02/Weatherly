package com.example.weather.weatherScreen.data

import com.example.weather.common.data.remote.weather.WeatherRemoteDataSource
import com.example.weather.common.model.Weather

class WeatherRepository(private val remote: WeatherRemoteDataSource) {
    suspend fun getWeather(
        lat: Double,
        lon: Double,
        timezone: String
    ): Result<Weather> {
        return remote.getWeatherResult(
            latitude = lat,
            longitude = lon,
            timezone = timezone
        )
    }
}