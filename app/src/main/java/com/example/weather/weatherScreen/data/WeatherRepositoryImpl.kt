package com.example.weather.weatherScreen.data

import com.example.weather.common.data.remote.weather.RemoteWeatherDataSource
import com.example.weather.common.model.Weather

class WeatherRepositoryImpl(private val remote: RemoteWeatherDataSource) : WeatherRepository{
    override suspend fun getWeather(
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