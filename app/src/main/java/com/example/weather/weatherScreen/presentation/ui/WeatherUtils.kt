package com.example.weather.weatherScreen.presentation.ui

import androidx.annotation.DrawableRes
import com.example.weather.R

@DrawableRes
fun weatherIcon(code: Int): Int {
    return when (code) {
        0 -> R.drawable.ic_sunny
        1, 2, 3 -> R.drawable.ic_cloudy_day

        45, 48 -> R.drawable.ic_fog

        51, 53, 55, 56, 57,
        61, 63, 65, 66, 67,
        80, 81, 82 -> R.drawable.ic_rain

        71, 73, 75, 77, 85, 86 -> R.drawable.ic_snow

        95, 96, 99 -> R.drawable.ic_thunderstorm

        else -> R.drawable.ic_cloudy_day
    }
}

fun weatherDescription(code: Int): String {

    return when (code) {
        0 -> "Clear Sky"
        1 -> "Mainly Clear"
        2 -> "Partly Cloudy"
        3 -> "Overcast"

        45, 48 -> "Fog"

        51, 53, 55 -> "Drizzle"
        56, 57 -> "Freezing Drizzle"

        61 -> "Light Rain"
        63 -> "Moderate Rain"
        65 -> "Heavy Clean"
        66, 67 -> "Freezing Rain"

        71, 73, 75 -> "Snow"
        77 -> "Snow Grains"

        80, 81, 82 -> "Rain Showers"
        85, 86 -> "Snow Showers"

        95 -> "Thunderstorm"
        96, 99 -> "Thunderstorm with Hail"

        else -> "Unknown"
    }
}
