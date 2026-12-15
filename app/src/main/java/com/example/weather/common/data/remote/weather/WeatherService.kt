package com.example.weather.common.data.remote.weather

import com.example.weather.common.data.remote.weather.model.WeatherResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherService {
    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("timezone") timezone: String,
        @Query("daily") daily: String = "temperature_2m_max,temperature_2m_min,weather_code,precipitation_probability_max,sunrise,sunset",
        @Query("hourly") hourly : String = "temperature_2m,weather_code,precipitation_probability",
        @Query("forecast_hours") forecastHours: Int = 24,
        @Query("current") current : String = "temperature_2m,apparent_temperature,relative_humidity_2m,weather_code,wind_speed_10m,precipitation,is_day"
    ): Response<WeatherResponseDto>
}