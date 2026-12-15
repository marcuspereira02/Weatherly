package com.example.weather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.weather.common.presentation.StartupViewModel
import com.example.weather.ui.theme.WeatherTheme
import com.example.weather.searchScreen.presentation.SearchViewModel
import com.example.weather.weatherScreen.presentation.WeatherViewModel

class MainActivity : ComponentActivity() {
    private val searchViewModel by viewModels<SearchViewModel> { SearchViewModel.Factory }
    private val weatherViewModel by viewModels<WeatherViewModel> { WeatherViewModel.Factory }
    private val startupViewModel by viewModels <StartupViewModel>{ StartupViewModel.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherlyApp(searchViewModel, weatherViewModel,startupViewModel)
                }
            }
        }
    }
}

