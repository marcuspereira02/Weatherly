package com.example.weather.common.data.remote.weather

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL =
    "https://api.open-meteo.com/"

object WeatherRetrofitClient {
    private val okHttpClient = OkHttpClient.Builder()
        .build()

    val retrofitInstanceWeather: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create()).build()
}