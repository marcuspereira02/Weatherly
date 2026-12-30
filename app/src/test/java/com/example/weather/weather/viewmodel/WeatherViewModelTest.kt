package com.example.weather.weather.viewmodel

import okio.IOException
import app.cash.turbine.test
import com.example.weather.weather.model.fakeWeather
import com.example.weather.weather.model.fakeWeatherUi
import com.example.weather.weatherScreen.presentation.WeatherViewModel
import com.example.weather.weatherScreen.presentation.ui.WeatherUiState
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.net.UnknownHostException

class WeatherViewModelTest {
    val repository = FakeWeatherRepository()

    val underTest by lazy {
        WeatherViewModel(repository)
    }

    @Test
    fun `Given repository returns success When loadWeather is called Then return weather`() {
        runTest {
            val weather = fakeWeather
            val weatherUi = fakeWeatherUi

            repository.weather = Result.success(weather)

            underTest.uiState.test {
                assertEquals(WeatherUiState(), awaitItem())

                underTest.loadWeather(weather.latitude, weather.longitude, weather.timezone)

                assertEquals(WeatherUiState(isLoading = true), awaitItem())

                val expected = WeatherUiState(data = weatherUi)

                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given repository returns UnknownHostException When loadWeather is called Then update state with connection error`() {
        runTest {
            repository.weather = Result.failure(UnknownHostException())

            underTest.uiState.test {
                assertEquals(WeatherUiState(), awaitItem())
                underTest.loadWeather(-23.5505, -46.6333, "America/Sao_Paulo")
                assertEquals(WeatherUiState(isLoading = true), awaitItem())

                val expected =
                    WeatherUiState(
                        isError = true,
                        errorMessage = "No internet connection"
                    )

                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given repository returns IOException When loadWeather is called Then update state with connection error`() {
        runTest {
            repository.weather = Result.failure(IOException())

            underTest.uiState.test {
                assertEquals(WeatherUiState(), awaitItem())
                underTest.loadWeather(-23.5505, -46.6333, "America/Sao_Paulo")
                assertEquals(WeatherUiState(isLoading = true), awaitItem())

                val expected =
                    WeatherUiState(
                        isError = true,
                        errorMessage = "No internet connection"
                    )

                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given repository returns unexpected failure When loadWeather is called Then update state with generic error`() {
        runTest {
            repository.weather = Result.failure(IllegalStateException())

            underTest.uiState.test {
                assertEquals(WeatherUiState(), awaitItem())
                underTest.loadWeather(-23.5505, -46.6333, "America/Sao_Paulo")
                assertEquals(WeatherUiState(isLoading = true), awaitItem())

                val expected = WeatherUiState(
                    isError = true,
                    errorMessage = "Something went wrong"
                )
                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given previous weather request failed When tryAgainLoadWeather is called Then retry with provided location parameters`() {
        runTest {
            repository.weather = Result.failure(UnknownHostException())

            underTest.uiState.test {
                assertEquals(WeatherUiState(), awaitItem())
                underTest.loadWeather(-23.5505, -46.6333, "America/Sao_Paulo")

                val expectedError = WeatherUiState(
                    isError = true,
                    errorMessage = "No internet connection"
                )
                var state = awaitItem()

                while (state.isLoading) {
                    state = awaitItem()
                }

                assertEquals(expectedError, state)
                assertEquals(1, repository.callCount)

                repository.weather = Result.success(fakeWeather)

                underTest.tryAgainLoadWeather(-23.5505, -46.6333, "America/Sao_Paulo")

                val expectedSuccess = WeatherUiState(data = fakeWeatherUi)

                state = awaitItem()

                while (state.isLoading) {
                    state = awaitItem()
                }

                assertEquals(expectedSuccess, state)

                assertEquals(2, repository.callCount)
                assertEquals(-23.5505, repository.lastLatitude)
                assertEquals(-46.6333, repository.lastLongitude)
                assertEquals("America/Sao_Paulo", repository.lastTimezone)
            }
        }
    }
}