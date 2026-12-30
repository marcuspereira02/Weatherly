package com.example.weather.weather.repository

import com.example.weather.common.data.remote.weather.RemoteWeatherDataSource
import com.example.weather.common.model.Weather

class FakeWeatherRemoteDataSource : RemoteWeatherDataSource {
    var weatherResult: Result<Weather> =
        Result.failure(IllegalStateException("Result not configured"))

    var receivedLatitude: Double? = null
    var receivedLongitude: Double? = null
    var receivedTimezone: String? = null

    override suspend fun getWeatherResult(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): Result<Weather> {

        receivedLatitude = latitude
        receivedLongitude = longitude
        receivedTimezone = timezone

        return weatherResult
    }
}