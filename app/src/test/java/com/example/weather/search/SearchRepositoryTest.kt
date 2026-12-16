package com.example.weather.search

import com.example.weather.common.model.Location
import com.example.weather.searchScreen.data.SearchRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Test
import java.net.UnknownHostException
import kotlin.collections.emptyList

class SearchRepositoryTest {
    private val remote = FakeSearchRemoteDataSource()

    private val underTest by lazy {
        SearchRepository(remote)
    }

    private val locationList = listOf(
        Location(
            id = 1,
            name = "name1",
            latitude = 0.0,
            longitude = 0.0,
            timezone = "timezone1",
            country = "country1",
            admin1 = "1"
        )
    )

    @Test
    fun `Given successful response When getting cities Then return location list`() {
        runTest {
            remote.locationList = Result.success(locationList)

            val result = underTest.getSearchList("name1")
            val expected = Result.success(locationList)

            assertEquals(expected, result)
        }
    }

    @Test
    fun `Given no cities found When getting cities Then return empty list`() {
        runTest {
            remote.locationList = Result.success(emptyList())

            val result = underTest.getSearchList("Non-existent City")
            val expected = Result.success<List<Location>?>(emptyList())

            assertEquals(
                expected, result
            )
        }
    }

    @Test
    fun `Given null response When getting cities Then return null`() {
        runTest {
            remote.locationList = Result.success(null)

            val result = underTest.getSearchList("")
            val expected = Result.success(null)

            assertEquals(
                expected, result
            )
        }
    }

    @Test
    fun `Given no internet connection When get list Then return failure`() {
        runTest {
            val ex = UnknownHostException("Not internet connection")

            remote.locationList = Result.failure(ex)
            val result = underTest.getSearchList("")

            val expected = Result.failure<List<Location>?>(ex)

            assertEquals(
                expected, result
            )
        }
    }

    @Test
    fun `Given unknown error When get list Then return failure`(){
        runTest {
            remote.shouldThrowException = true

            val result = underTest.getSearchList("")

            assertTrue(result.isFailure)
            assertTrue(result.exceptionOrNull() is IllegalStateException)
        }
    }

}