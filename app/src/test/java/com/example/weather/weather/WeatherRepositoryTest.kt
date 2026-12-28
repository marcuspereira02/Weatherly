package com.example.weather.weather

import com.example.weather.common.model.Weather
import com.example.weather.weather.model.fakeWeather
import com.example.weather.weatherScreen.data.WeatherRepository
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.net.UnknownHostException

class WeatherRepositoryTest {
    private val remote = FakeWeatherRemoteDataSource()

    private val underTest by lazy {
        WeatherRepository(remote)
    }

    @Test
    fun `Given remote returns success When getWeather is called Then return weather`() {
        runTest {
            val weather = fakeWeather
            remote.weatherResult = Result.success(weather)

            val result = underTest.getWeather(
                -23.5505, -46.6333,
                "America/Sao_Paulo"
            )

            val expected = Result.success(weather)

            assertEquals(expected, result)
        }
    }

    @Test
    fun `Given remote returns failure When getWeather is called Then return failure`() {
        runTest {
            val exception = UnknownHostException()
            remote.weatherResult = Result.failure(exception)

            val result = underTest.getWeather(
                -23.5505, -46.6333,
                "America/Sao_Paulo"
            )

            val expected = Result.failure<Weather>(exception)

            assertEquals(expected, result)
        }
    }

    @Test
    fun `Given valid parameters When getWeather is called Then forward parameters correctly`() {
        runTest {
            val latitude = -23.5505
            val longitude = -46.6333
            val timezone = "America/Sao_Paulo"

            underTest.getWeather(latitude, longitude, timezone)

            assertEquals(latitude,remote.receivedLatitude)
            assertEquals(longitude,remote.receivedLongitude)
            assertEquals(timezone, remote.receivedTimezone)
        }
    }
}