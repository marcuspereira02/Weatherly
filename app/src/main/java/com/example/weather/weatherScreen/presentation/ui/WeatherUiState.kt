package com.example.weather.weatherScreen.presentation.ui

data class WeatherUiState(
    val isLoading: Boolean = false,
    val data: WeatherUi? = null,
    val isError: Boolean = false,
    val errorMessage: String = ""
)

data class WeatherUi(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeatherUi,
    val hourly: List<HourlyForecastUi>,
    val daily: List<DailyForecastUi>
)

data class CurrentWeatherUi(
    val temperature: Double,
    val apparentTemperature: Double,
    val relativeHumidity: Int,
    val weatherCode: Int,
    val windSpeed: Double,
    val precipitation: Double,
    val isDay : Boolean = true
)

data class HourlyForecastUi(
    val time: String,
    val temperature: Double,
    val weatherCode: Int,
    val precipitationProbability: Int
)

data class DailyForecastUi(
    val time: String,
    val temperatureMax: Double,
    val temperatureMin: Double,
    val weatherCode: Int,
    val precipitationProbabilityMax: Int,
    val sunrise : String,
    val sunset : String
)

