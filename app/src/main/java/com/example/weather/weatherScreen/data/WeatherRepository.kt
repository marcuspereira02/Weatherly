package com.example.weather.weatherScreen.data

import com.example.weather.common.model.Weather

interface WeatherRepository {
    suspend fun getWeather(
        lat: Double,
        lon: Double,
        timezone: String
    ): Result<Weather>
}