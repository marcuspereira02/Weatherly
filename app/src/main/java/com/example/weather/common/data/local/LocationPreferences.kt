package com.example.weather.common.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.weather.common.data.local.model.SavedLocation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences>
        by preferencesDataStore(name = "location_preferences")
private val LATITUDE = doublePreferencesKey("latitude")
private val LONGITUDE = doublePreferencesKey("longitude")
private val TIMEZONE = stringPreferencesKey("timezone")
private val CITY_NAME = stringPreferencesKey("city_name")

class LocationPreferences(private val context: Context) {

    suspend fun saveLocation(
        latitude: Double,
        longitude: Double,
        timezone: String,
        cityName: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[LATITUDE] = latitude
            preferences[LONGITUDE] = longitude
            preferences[TIMEZONE] = timezone
            preferences[CITY_NAME] = cityName
        }
    }

    fun getLocation(): Flow<SavedLocation> {
        return context.dataStore.data
            .catch { exception ->
                if (exception is IOException) {
                    emit(emptyPreferences())
                } else {
                    throw exception
                }
            }
            .map { preferences ->
                SavedLocation(
                    latitude = preferences[LATITUDE] ?: -23.5505,
                    longitude = preferences[LONGITUDE] ?: -46.6333,
                    timezone = preferences[TIMEZONE] ?: "America/Sao_Paulo",
                    cityName = preferences[CITY_NAME] ?: "São Paulo, Brazil"
                )
            }
    }
}