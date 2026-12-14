package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auto_electrics_prefs")

class PreferencesRepository(private val context: Context) {

  private object Keys {
    val DARK_THEME = booleanPreferencesKey("dark_theme_enabled")
    val BOOKMARKED_SENSORS = stringSetPreferencesKey("bookmarked_sensors")
    val BOOKMARKED_FAULTS = stringSetPreferencesKey("bookmarked_faults")
  }

  val isDarkTheme: Flow<Boolean> =
    context.dataStore.data.map { prefs -> prefs[Keys.DARK_THEME] ?: true }

  val bookmarkedSensorIds: Flow<Set<String>> =
    context.dataStore.data.map { prefs -> prefs[Keys.BOOKMARKED_SENSORS] ?: emptySet() }

  val bookmarkedFaultCodes: Flow<Set<String>> =
    context.dataStore.data.map { prefs -> prefs[Keys.BOOKMARKED_FAULTS] ?: emptySet() }

  suspend fun setDarkTheme(enabled: Boolean) {
    context.dataStore.edit { prefs -> prefs[Keys.DARK_THEME] = enabled }
  }

  suspend fun toggleSensorBookmark(sensorId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.BOOKMARKED_SENSORS] ?: emptySet()
      prefs[Keys.BOOKMARKED_SENSORS] =
        if (sensorId in current) current - sensorId else current + sensorId
    }
  }

  suspend fun toggleFaultBookmark(faultCode: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.BOOKMARKED_FAULTS] ?: emptySet()
      prefs[Keys.BOOKMARKED_FAULTS] =
        if (faultCode in current) current - faultCode else current + faultCode
    }
  }
}
