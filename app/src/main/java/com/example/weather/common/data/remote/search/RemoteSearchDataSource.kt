package com.example.weather.common.data.remote.search

import com.example.weather.common.model.Location

interface RemoteSearchDataSource {
    suspend fun getLocationResults(name: String): Result<List<Location>?>
}