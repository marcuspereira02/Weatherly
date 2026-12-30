package com.example.weather.startup

import androidx.lifecycle.viewModelScope
import com.example.weather.common.FakeLocationRepository
import com.example.weather.common.data.local.model.SavedLocation
import com.example.weather.common.presentation.StartupViewModel
import com.example.weather.common.presentation.model.StartupUiState
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class StartupViewModelTest {
    private val testDispatcher = StandardTestDispatcher()

    val repository = FakeLocationRepository()

    val underTest by lazy {
        StartupViewModel(repository)
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `Given a saved location When ViewModel is initialized Then update state with saved location`() {
        runTest {
            val location = SavedLocation(
                latitude = -23.5505,
                longitude = -46.6333,
                timezone = "America/Sao_Paulo",
                cityName = "São Paulo"
            )
            repository.savedLocation.value = location

            val viewModel = underTest

            advanceUntilIdle()

            val expected = StartupUiState(
                isLoading = false,
                savedLocation = location
            )

            assertEquals(expected, viewModel.uiState.value)
        }
    }

    @Test
    fun `Given repository throws CancellationException When ViewModel is initialized Then cancellation is propagated`() {
        runTest {
            repository.shouldThrowCancellationException = true

            val viewModel = underTest

            val job = viewModel.viewModelScope
                .coroutineContext[Job]!!
                .children.first()

            advanceUntilIdle()

            assertTrue(job.isCancelled)
            assertFalse(viewModel.uiState.value.isError)
        }
    }

    @Test
    fun `Given repository throws an exception When ViewModel is initialized Then update state with error`() {
        runTest {
            repository.shouldThrowOnGet = true

            val viewModel = underTest

            advanceUntilIdle()

            val expected = StartupUiState(isLoading = false, isError = true)

            assertEquals(expected, viewModel.uiState.value)
        }
    }

    @Test
    fun `Given previous location request failed When tryAgain is called Then update state with saved location`() {
        runTest {
            val location = SavedLocation(
                latitude = -23.5505,
                longitude = -46.6333,
                timezone = "America/Sao_Paulo",
                cityName = "São Paulo"
            )

            repository.shouldThrowOnGet = true

            val viewModel = underTest

            advanceUntilIdle()

            val expectedError = StartupUiState(isLoading = false, isError = true)
            assertEquals(expectedError, viewModel.uiState.value)

            repository.shouldThrowOnGet = false
            repository.savedLocation.value = location

            underTest.tryAgain()
            advanceUntilIdle()

            val expectedSuccess = StartupUiState(
                isLoading = false,
                savedLocation = location
            )

            assertEquals(expectedSuccess, viewModel.uiState.value)
        }
    }
}