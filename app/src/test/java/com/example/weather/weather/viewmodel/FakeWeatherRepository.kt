package com.example.weather.weather.viewmodel

import com.example.weather.common.model.Weather
import com.example.weather.weather.model.fakeWeather
import com.example.weather.weatherScreen.data.WeatherRepository

class FakeWeatherRepository : WeatherRepository {

    var weather = Result.success(fakeWeather)

    var callCount = 0
    var lastLatitude: Double? = null
    var lastLongitude: Double? = null
    var lastTimezone: String? = null

    override suspend fun getWeather(
        lat: Double,
        lon: Double,
        timezone: String
    ): Result<Weather> {
        callCount++
        lastLatitude = lat
        lastLongitude = lon
        lastTimezone = timezone

        return weather
    }
}