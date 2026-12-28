package com.example.weather.weather.model

import com.example.weather.common.model.CurrentWeather
import com.example.weather.common.model.DailyForecast
import com.example.weather.common.model.HourlyForecast
import com.example.weather.common.model.Weather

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
    time = emptyList(),
    temperature = emptyList(),
    weatherCode = emptyList(),
    precipitationProbability = emptyList()
)
private val fakeDaily = DailyForecast(
    time = emptyList(),
    temperatureMax = emptyList(),
    temperatureMin = emptyList(),
    weatherCode = emptyList(),
    precipitationProbabilityMax = emptyList(),
    sunrise = emptyList(),
    sunset = emptyList()
)

val fakeWeather = Weather(
    latitude = -23.5505,
    longitude = -46.6333,
    timezone = "America/Sao_Paulo",
    current = fakeCurrent,
    hourly = fakeHourly,
    daily = fakeDaily
)