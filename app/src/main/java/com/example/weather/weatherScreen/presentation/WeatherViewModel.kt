package com.example.weather.weatherScreen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.weather.WeatherlyApplication
import com.example.weather.common.model.CurrentWeather
import com.example.weather.common.model.DailyForecast
import com.example.weather.common.model.HourlyForecast
import com.example.weather.weatherScreen.data.WeatherRepository
import com.example.weather.weatherScreen.presentation.ui.CurrentWeatherUi
import com.example.weather.weatherScreen.presentation.ui.DailyForecastUi
import com.example.weather.weatherScreen.presentation.ui.HourlyForecastUi
import com.example.weather.weatherScreen.presentation.ui.WeatherUi
import com.example.weather.weatherScreen.presentation.ui.WeatherUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okio.IOException
import java.net.UnknownHostException

class WeatherViewModel(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun loadWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.value = WeatherUiState(isLoading = true)
            repository.getWeather(latitude, longitude, timezone)
                .onSuccess { weather ->

                    _uiState.value = WeatherUiState(
                        data = WeatherUi(
                            latitude = weather.latitude,
                            longitude = weather.longitude,
                            timezone = weather.timezone,
                            current = converterCurrent(weather.current),
                            hourly = converterHourly(weather.hourly),
                            daily = converterDaily(weather.daily)
                        )
                    )
                }
                .onFailure { exception ->
                    val message = when (exception) {
                        is UnknownHostException,
                        is IOException -> "No internet connection"

                        else -> "Something went wrong"
                    }

                    _uiState.value = WeatherUiState(
                        isError = true,
                        errorMessage = message
                    )

                }

        }
    }

    fun tryAgainLoadWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ) {
        loadWeather(latitude, longitude, timezone)
    }

    private fun converterCurrent(weather: CurrentWeather): CurrentWeatherUi {

        return CurrentWeatherUi(
            temperature = weather.temperature,
            apparentTemperature = weather.apparentTemperature,
            relativeHumidity = weather.relativeHumidity,
            weatherCode = weather.weatherCode,
            windSpeed = weather.windSpeed,
            precipitation = weather.precipitation,
            isDay = weather.isDay
        )
    }

    private fun converterHourly(weather: HourlyForecast): List<HourlyForecastUi> {

        return weather.time.indices.map { index ->
            HourlyForecastUi(
                time = weather.time[index],
                temperature = weather.temperature[index],
                weatherCode = weather.weatherCode[index],
                precipitationProbability = weather.precipitationProbability[index]
            )
        }

    }

    private fun converterDaily(weather: DailyForecast): List<DailyForecastUi> {

        return weather.time.indices.map { index ->
            DailyForecastUi(
                time = weather.time[index],
                temperatureMax = weather.temperatureMax[index],
                temperatureMin = weather.temperatureMin[index],
                weatherCode = weather.weatherCode[index],
                precipitationProbabilityMax = weather.precipitationProbabilityMax[index],
                sunrise = weather.sunrise[index],
                sunset = weather.sunset[index]
            )
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
                val application = checkNotNull(extras[APPLICATION_KEY])
                return WeatherViewModel(
                    repository = (application as WeatherlyApplication).weatherRepository
                ) as T
            }
        }
    }
}

