package com.example.weather.search.viewmodel

import com.example.weather.common.model.Location
import com.example.weather.searchScreen.data.SearchRepository

class FakeSearchRepository : SearchRepository {
    var list: Result<List<Location>?> = Result.success(emptyList())
    var lastQuery: String? = null
    var callCount = 0

    override suspend fun getSearchList(name: String): Result<List<Location>?> {
        lastQuery = name
        callCount++
        
        return list
    }
}