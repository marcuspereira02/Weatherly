package com.example.weather.search.viewmodel

import app.cash.turbine.test
import com.example.weather.common.FakeLocationRepository
import com.example.weather.common.data.local.model.SavedLocation
import com.example.weather.common.model.Location
import com.example.weather.searchScreen.presentation.SearchViewModel
import com.example.weather.searchScreen.presentation.ui.SearchUiData
import com.example.weather.searchScreen.presentation.ui.SearchUiState
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.net.UnknownHostException

class SearchViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val repository = FakeSearchRepository()
    private val locationRepository = FakeLocationRepository()

    private val underTest by lazy {
        SearchViewModel(repository, locationRepository)
    }

    private val list = listOf(
        Location(
            id = 37,
            name = "São Paulo",
            latitude = -23.5505,
            longitude = -46.6333,
            timezone = "America/Sao_Paulo",
            country = "Brazil",
            admin1 = "São Paulo"
        )
    )

    private val searchUiData = SearchUiData(
        id = 37,
        name = "São Paulo",
        latitude = -23.5505,
        longitude = -46.6333,
        timezone = "America/Sao_Paulo",
        country = "Brazil",
        admin1 = "São Paulo"
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `Given repository returns success When fetchListLocation is called Then update state with locations`() {
        runTest {
            repository.list = Result.success(list)

            underTest.uiLocation.test {
                assertEquals(SearchUiState(), awaitItem())

                underTest.fetchListLocation("São Paulo")

                assertEquals(SearchUiState(isLoading = true), awaitItem())

                val expected = SearchUiState(
                    data = listOf(searchUiData)
                )
                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given repository returns UnknownHostException When fetchListLocation is called Then update state with offline error`() {
        runTest {
            repository.list = Result.failure(UnknownHostException())
            underTest.uiLocation.test {
                assertEquals(SearchUiState(), awaitItem())

                underTest.fetchListLocation("São Paulo")

                assertEquals(SearchUiState(isLoading = true), awaitItem())

                val expected = SearchUiState(
                    isOffline = true,
                    isError = true,
                    errorMessage = "Not internet connection"
                )

                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given repository returns unexpected failure When fetchListLocation is called Then update state with error`() {
        runTest {
            repository.list = Result.failure(IllegalStateException())
            underTest.uiLocation.test {
                assertEquals(SearchUiState(), awaitItem())

                underTest.fetchListLocation("São Paulo")

                assertEquals(SearchUiState(isLoading = true), awaitItem())

                val expected = SearchUiState(isError = true)

                assertEquals(expected, awaitItem())
            }
        }
    }

    @Test
    fun `Given valid location When saveLocation is called Then save location and invoke onSuccess`() {
        runTest {
            val location = searchUiData
            var onSuccessCalled = false

            underTest.saveLocation(location) {
                onSuccessCalled = true
            }

            advanceUntilIdle()

            val expected = SavedLocation(
                latitude = -23.5505,
                longitude = -46.6333,
                timezone = "America/Sao_Paulo",
                cityName = "São Paulo, Brazil"
            )
            assertEquals(expected, locationRepository.savedLocation.value)
            assertNull(underTest.uiLocation.value.saveLocationError)
            assertTrue(onSuccessCalled)
        }
    }

    @Test
    fun `Given repository throws IOException When saveLocation is called Then update state with save error and do not invoke onSuccess`() {
        runTest {
            val location = searchUiData
            locationRepository.shouldThrowOnSave = true
            var onSuccessCalled = false

            underTest.saveLocation(location) {
                onSuccessCalled = true
            }

            advanceUntilIdle()

            val expected =
                SearchUiState(saveLocationError = "Unable to save location. Please try again.")

            assertEquals(expected, underTest.uiLocation.value)
            assertFalse(onSuccessCalled)
        }
    }

    @Test
    fun `Given previous search failed When tryAgain is called Then retry search with last query`() {
        runTest {
            repository.list = Result.failure(UnknownHostException())
            underTest.uiLocation.test {
                assertEquals(SearchUiState(), awaitItem())
                underTest.fetchListLocation("São Paulo")

                val expectedError = SearchUiState(
                    isOffline = true,
                    isError = true,
                    errorMessage = "Not internet connection"
                )
                var state = awaitItem()

                while (state.isLoading) {
                    state = awaitItem()
                }

                assertEquals(expectedError, state)
                assertEquals(1, repository.callCount)

                repository.list = Result.success(list)

                underTest.tryAgain()

                val expectedSuccess = SearchUiState(
                    data = listOf(searchUiData)
                )

                state = awaitItem()

                while (state.isLoading) {
                    state = awaitItem()
                }

                assertEquals(expectedSuccess, state)
                assertEquals(2, repository.callCount)
                assertEquals("São Paulo", repository.lastQuery)
            }
        }
    }

    @Test
    fun `Given save location error When clearSaveLocationError is called Then clear error message`() {
        runTest {
            locationRepository.shouldThrowOnSave = true

            underTest.saveLocation(searchUiData) {}

            advanceUntilIdle()


            assertEquals(
                "Unable to save location. Please try again.",
                underTest.uiLocation.value.saveLocationError
            )

            underTest.clearSaveLocationError()

            assertNull(underTest.uiLocation.value.saveLocationError)
        }
    }
}

