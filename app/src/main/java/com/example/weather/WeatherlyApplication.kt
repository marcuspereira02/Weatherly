package com.example.weather

import android.app.Application
import com.example.weather.common.data.LocationRepository
import com.example.weather.common.data.local.LocationPreferences
import com.example.weather.common.data.remote.search.GeocodingRetrofitClient
import com.example.weather.common.data.remote.search.GeocodingService
import com.example.weather.common.data.remote.search.SearchRemoteDataSource
import com.example.weather.common.data.remote.weather.WeatherRemoteDataSource
import com.example.weather.common.data.remote.weather.WeatherRetrofitClient
import com.example.weather.common.data.remote.weather.WeatherService
import com.example.weather.searchScreen.data.SearchRepository
import com.example.weather.weatherScreen.data.WeatherRepository

class WeatherlyApplication : Application() {

    private val geocodingService by lazy {
        GeocodingRetrofitClient.retrofitInstanceGeocoding.create(GeocodingService::class.java)
    }

    private val searchRemoteDataSource by lazy {
        SearchRemoteDataSource(geocodingService)
    }

    private val locationPreferences by lazy {
        LocationPreferences(context = this)
    }

    val locationRepository by lazy {
        LocationRepository(locationPreferences)
    }

    val searchRepository by lazy {
        SearchRepository(searchRemoteDataSource)
    }

    private val weatherService by lazy {
        WeatherRetrofitClient.retrofitInstanceWeather.create(WeatherService::class.java)
    }

    private val weatherRemoteDataSource by lazy {
        WeatherRemoteDataSource(weatherService)
    }

    val weatherRepository by lazy {
        WeatherRepository(weatherRemoteDataSource)
    }
}