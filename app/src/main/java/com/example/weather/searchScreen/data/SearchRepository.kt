package com.example.weather.searchScreen.data

import com.example.weather.common.model.Location

interface SearchRepository {
    suspend fun getSearchList(name: String): Result<List<Location>?>
}