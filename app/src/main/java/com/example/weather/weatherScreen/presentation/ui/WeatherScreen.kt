package com.example.weather.weatherScreen.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.weather.R
import com.example.weather.components.RetryErrorContent
import com.example.weather.weatherScreen.presentation.WeatherViewModel
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt
import java.time.format.TextStyle

@Composable
fun WeatherScreen(
    navController: NavHostController,
    viewModel: WeatherViewModel,
    latitude: Double,
    longitude: Double,
    timezone: String,
    cityName: String
) {

    val weather by viewModel.uiState.collectAsState()

    LaunchedEffect(latitude, longitude, timezone) {
        viewModel.loadWeather(
            latitude = latitude,
            longitude = longitude,
            timezone = timezone
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val background = if (weather.data?.current?.isDay ?: true) {
            R.drawable.bg_day
        } else {
            R.drawable.bg_night
        }

        Image(
            painter = painterResource(background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(0.3f)
        )

        Column(modifier = Modifier.fillMaxSize()) {

            HeaderWeather(onSearchClick = { navController.navigate(route = "searchScreen") })

            when {
                weather.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 3.dp
                        )
                    }
                }

                weather.isError -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        RetryErrorContent(
                            weather.errorMessage
                        ) {
                            viewModel.tryAgainLoadWeather(latitude, longitude, timezone)
                        }
                    }
                }

                weather.data != null -> {
                    WeatherScreenContent(
                        weather = weather,
                        cityName = cityName
                    )
                }
            }
        }
    }
}

@Composable
private fun WeatherScreenContent(
    weather: WeatherUiState,
    cityName: String
) {
    weather.data?.let { weather ->

        val today = weather.daily.firstOrNull()

        val date = LocalDate.parse(today?.time)

        val formatter = DateTimeFormatter.ofPattern(
            "EEEE, MMMM dd",
            Locale.ENGLISH
        )

        val formattedDate = date.format(formatter)

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    modifier = Modifier.padding(top = 16.dp, bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(R.drawable.ic_place),
                        contentDescription = "Place Icon"
                    )

                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = cityName,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = formattedDate,
                    fontSize = 14.sp
                )

                Row(
                    modifier = Modifier
                        .padding(
                            top = 16.dp, bottom = 16.dp,
                            start = 24.dp, end = 24.dp
                        )
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Row(verticalAlignment = Alignment.Top) {
                        Text(
                            text = "${weather.current.temperature.roundToInt()}",
                            fontSize = 96.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "°C",
                            modifier = Modifier.padding(top = 12.dp),
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Image(
                        painter = painterResource(weatherIcon(weather.current.weatherCode)),
                        contentDescription = "Weather Icon",
                        modifier = Modifier.size(100.dp)
                    )
                }

                Text(
                    text = weatherDescription(weather.current.weatherCode),
                    fontWeight = FontWeight.Medium,
                    fontSize = 20.sp
                )

                Text(
                    text = "Feels like ${weather.current.apparentTemperature.roundToInt()}°",
                    fontSize = 16.sp
                )

                Row(
                    modifier = Modifier.padding(end = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_up),
                        contentDescription = "Up arrow icon"
                    )
                    Text(
                        text = "${today?.temperatureMax?.roundToInt()}°",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.size(16.dp))

                    Image(
                        painter = painterResource(R.drawable.ic_down),
                        contentDescription = "Down arrow icon"
                    )
                    Text(
                        text = "${today?.temperatureMin?.roundToInt()}°",
                        fontSize = 18.sp
                    )
                }

                weather.let { data ->
                    data.daily.firstOrNull()?.let { today ->
                        BoxCurrent(
                            current = data.current,
                            daily = today
                        )
                    }
                }

                Text(
                    text = "Daily Forecast",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.size(8.dp))

                DailyForecast(dailyList = weather.daily)

                Spacer(modifier = Modifier.size(8.dp))

                Text(
                    text = "Hourly Forecast",
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.size(8.dp))

                HourlyForecast(
                    hourlyList = weather.hourly,
                    current = weather.current
                )

                Row(
                    modifier = Modifier
                        .padding(top = 16.dp, bottom = 16.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    WeatherInfoBox(
                        idImage = R.drawable.ic_precipitation,
                        title = "Precipitation",
                        info = weather.current.precipitation.toString(),
                        infoType = true,
                        modifier = Modifier.weight(1f)
                    )

                    weather.let { data ->
                        data.daily.firstOrNull()?.let { today ->
                            WeatherInfoBox(
                                idImage = R.drawable.ic_sunset,
                                title = "Sunset",
                                info = today.sunset,
                                infoType = false,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderWeather(
    onSearchClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .statusBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                painter = painterResource(id = R.drawable.weather_icon),
                contentDescription = "icon of a sun with a cloud",
                tint = Color.Unspecified
            )

            Spacer(modifier = Modifier.size(8.dp))

            Text(
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                text = "Weatherly"
            )

            Spacer(modifier = Modifier.weight(1f))

            IconButton(onClick = onSearchClick) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search city"
                )
            }
        }
        HorizontalDivider(
            modifier = Modifier.padding(start = 8.dp, end = 8.dp),
            color = Color.LightGray,
            thickness = 1.dp
        )
    }
}

@Composable
private fun DailyBox(weather: DailyForecastUi) {
    val date = LocalDate.parse(weather.time)

    val dayName = date.dayOfWeek
        .getDisplayName(
            TextStyle.SHORT,
            Locale.ENGLISH
        )
        .uppercase(Locale.ENGLISH)

    Box(
        modifier = Modifier
            .width(116.dp)
            .height(160.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .padding(top = 16.dp, bottom = 8.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(
                12.dp,
                Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                color = Color.White,
                text = dayName,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Image(
                painter = painterResource(id = weatherIcon(weather.weatherCode)),
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "${weather.temperatureMax.roundToInt()}° / ${weather.temperatureMin.roundToInt()}°",
                color = Color.White,
                fontSize = 14.sp,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun DailyForecast(dailyList: List<DailyForecastUi>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(dailyList) { daily ->
            DailyBox(weather = daily)
        }
    }
}

@Composable
private fun BoxCurrent(
    current: CurrentWeatherUi,
    daily: DailyForecastUi
) {
    val sunrise = LocalDateTime.parse(daily.sunrise)
        .toLocalTime()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp, bottom = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Image(
                    painter = painterResource(R.drawable.ic_humidity),
                    contentDescription = "Humidity"
                )

                Text(
                    "Humidity"
                )
                Text(
                    text = "${current.relativeHumidity}%",
                    fontWeight = FontWeight.Bold
                )
            }

            VerticalDivider(
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 12.dp),
                color = Color.LightGray,
                thickness = 1.dp
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)

            ) {

                Image(
                    painter = painterResource(R.drawable.ic_wind),
                    contentDescription = "Wind"
                )

                Text(
                    "Wind"
                )

                Text(
                    text = "${current.windSpeed.roundToInt()} km/h",
                    fontWeight = FontWeight.Bold
                )
            }

            VerticalDivider(
                modifier = Modifier
                    .padding(top = 12.dp, bottom = 12.dp),
                color = Color.LightGray,
                thickness = 1.dp
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Image(
                    painter = painterResource(R.drawable.ic_sunrise),
                    contentDescription = "Sunrise"
                )

                Text(
                    "Sunrise"
                )

                Text(
                    text = "$sunrise",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun HourlyBox(
    hourly: HourlyForecastUi,
    current: CurrentWeatherUi,
    isCurrentHour: Boolean
) {
    val time = LocalDateTime.parse(hourly.time)
    val formatter = DateTimeFormatter.ofPattern("HH:mm")

    val formattedTime = if (isCurrentHour) {
        "NOW"
    } else {
        time.format(formatter)
    }

    val weatherCode = if (isCurrentHour) {
        current.weatherCode
    } else {
        hourly.weatherCode
    }

    val temperature = if (isCurrentHour) {
        current.temperature
    } else {
        hourly.temperature
    }

    Box(
        modifier = Modifier
            .width(116.dp)
            .height(160.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .padding(top = 16.dp, bottom = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(
                12.dp,
                Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = formattedTime,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )

            Image(
                painter = painterResource(id = weatherIcon(weatherCode)),
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "${temperature.roundToInt()}°",
                color = Color.White,
                fontSize = 14.sp,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun HourlyForecast(hourlyList: List<HourlyForecastUi>, current: CurrentWeatherUi) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        itemsIndexed(hourlyList) { index, daily ->

            HourlyBox(
                daily,
                isCurrentHour = index == 0,
                current = current
            )
        }
    }
}

@Composable
private fun WeatherInfoBox(
    idImage: Int,
    title: String,
    info: String,
    infoType: Boolean,
    modifier: Modifier = Modifier
) {

    val infoText = if (infoType) {
        "$info mm"
    } else {
        LocalDateTime.parse(info)
            .toLocalTime()
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.15f))
            .padding(bottom = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painterResource(idImage),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.size(8.dp))

                Text(
                    text = title,
                    fontSize = 14.sp
                )
            }
            Text(
                text = infoText.toString(),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}