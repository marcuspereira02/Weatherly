package com.example.weather.search.repository

import com.example.weather.common.data.remote.search.RemoteSearchDataSource
import com.example.weather.common.model.Location

class FakeSearchRemoteDataSource : RemoteSearchDataSource {
    var shouldThrowException: Boolean = false
    var locationList: Result<List<Location>?> = Result.success(emptyList())

    override suspend fun getLocationResults(name: String): Result<List<Location>?> {
        if (shouldThrowException) {
            throw IllegalStateException("Unexpected error")
        }
        return locationList
    }
}