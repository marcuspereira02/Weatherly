package com.example.weather

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.weather.common.presentation.StartupViewModel
import com.example.weather.components.RetryErrorContent
import com.example.weather.searchScreen.presentation.ui.SearchScreen
import com.example.weather.searchScreen.presentation.SearchViewModel
import com.example.weather.weatherScreen.presentation.WeatherViewModel
import com.example.weather.weatherScreen.presentation.ui.WeatherScreen

@Composable
fun WeatherlyApp(
    searchViewModel: SearchViewModel,
    weatherViewModel: WeatherViewModel,
    startupViewModel: StartupViewModel
) {
    val navController = rememberNavController()
    val startupUiState = startupViewModel.uiState.collectAsStateWithLifecycle().value
    val savedLocation = startupUiState.savedLocation

    when {
        startupUiState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        startupUiState.isError -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                RetryErrorContent(
                    "Unable to load saved location. Please try again."
                ) {
                    startupViewModel.tryAgain()
                }
            }
        }

        savedLocation != null -> {
            NavHost(
                navController = navController,
                startDestination = "weatherScreen/{latitude}/{longitude}/{timezone}/{cityName}"
            ) {
                composable(
                    route = "weatherScreen/{latitude}/{longitude}/{timezone}/{cityName}",
                    arguments = listOf(
                        navArgument("latitude") {
                            type = NavType.StringType
                            defaultValue = savedLocation.latitude.toString()
                        },
                        navArgument("longitude") {
                            type = NavType.StringType
                            defaultValue = savedLocation.longitude.toString()
                        },
                        navArgument("timezone") {
                            type = NavType.StringType
                            defaultValue = savedLocation.timezone
                        },
                        navArgument("cityName") {
                            type = NavType.StringType
                            defaultValue = savedLocation.cityName
                        }
                    )) { backStackEntry ->
                    val latitude =
                        backStackEntry.arguments?.getString("latitude")?.toDoubleOrNull() ?: 0.0

                    val longitude =
                        backStackEntry.arguments?.getString("longitude")?.toDoubleOrNull() ?: 0.0

                    val timezone = backStackEntry.arguments?.getString("timezone").orEmpty()
                    val cityName = backStackEntry.arguments?.getString("cityName").orEmpty()
                    WeatherScreen(
                        navController = navController,
                        viewModel = weatherViewModel,
                        latitude = latitude,
                        longitude = longitude,
                        timezone = timezone,
                        cityName = cityName
                    )
                }
                composable(route = "searchScreen") {
                    SearchScreen(viewModel = searchViewModel, navController = navController)
                }
            }
        }
    }
}
