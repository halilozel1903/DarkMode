package com.halil.ozel.darkmode

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

val Context.themeDataStore by preferencesDataStore(name = "theme_preferences")

class ThemePreferences(private val dataStore: DataStore<Preferences>) {
    val themeMode: Flow<ThemeMode> = dataStore.data
        // A file that can't be read counts as no choice.
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
        .map { ThemeMode.fromStorageValue(it[ThemeModeKey]) }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        dataStore.edit { it[ThemeModeKey] = themeMode.storageValue }
    }

    private companion object {
        val ThemeModeKey = intPreferencesKey("theme_mode")
    }
}
