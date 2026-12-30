package com.example.weather.weather.model

import com.example.weather.common.model.CurrentWeather
import com.example.weather.common.model.DailyForecast
import com.example.weather.common.model.HourlyForecast
import com.example.weather.common.model.Weather
import com.example.weather.weatherScreen.presentation.ui.CurrentWeatherUi
import com.example.weather.weatherScreen.presentation.ui.DailyForecastUi
import com.example.weather.weatherScreen.presentation.ui.HourlyForecastUi
import com.example.weather.weatherScreen.presentation.ui.WeatherUi

private val fakeCurrent = CurrentWeather(
    temperature = 25.0,
    apparentTemperature = 26.0,
    relativeHumidity = 50,
    weatherCode = 55,
    windSpeed = 12.0,
    precipitation = 0.78,
    isDay = true
)
private val fakeHourly = HourlyForecast(
    time = listOf("2026-12-29T10:00"),
    temperature = listOf(25.5),
    weatherCode = listOf(0),
    precipitationProbability = listOf(10)
)
private val fakeDaily = DailyForecast(
    time = listOf("2026-12-29"),
    temperatureMax = listOf(32.5),
    temperatureMin = listOf(21.3),
    weatherCode = listOf(0),
    precipitationProbabilityMax = listOf(10),
    sunrise = listOf("2026-12-29T05:20"),
    sunset = listOf("2026-12-29T18:55")
)

val fakeWeather = Weather(
    latitude = -23.5505,
    longitude = -46.6333,
    timezone = "America/Sao_Paulo",
    current = fakeCurrent,
    hourly = fakeHourly,
    daily = fakeDaily
)

private val fakeCurrentUi = CurrentWeatherUi(
    temperature = 25.0,
    apparentTemperature = 26.0,
    relativeHumidity = 50,
    weatherCode = 55,
    windSpeed = 12.0,
    precipitation = 0.78,
    isDay = true
)
private val fakeHourlyUi = listOf(
    HourlyForecastUi(
        time = "2026-12-29T10:00",
        temperature = 25.5,
        weatherCode = 0,
        precipitationProbability = 10
    )
)

private val fakeDailyUi = listOf(
    DailyForecastUi(
        time = "2026-12-29",
        temperatureMax = 32.5,
        temperatureMin = 21.3,
        weatherCode = 0,
        precipitationProbabilityMax = 10,
        sunrise = "2026-12-29T05:20",
        sunset = "2026-12-29T18:55"
    )
)

val fakeWeatherUi = WeatherUi(
    latitude = -23.5505,
    longitude = -46.6333,
    timezone = "America/Sao_Paulo",
    current = fakeCurrentUi,
    hourly = fakeHourlyUi,
    daily = fakeDailyUi
)