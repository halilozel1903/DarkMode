package com.halil.ozel.darkmode

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val preferences: ThemePreferences) : ViewModel() {
    /** Null until the stored choice is read, so the app never starts in the wrong theme. */
    val themeMode: StateFlow<ThemeMode?> = preferences.themeMode
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun select(themeMode: ThemeMode) {
        viewModelScope.launch { preferences.setThemeMode(themeMode) }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { MainViewModel(ThemePreferences(checkNotNull(this[APPLICATION_KEY]).themeDataStore)) }
        }
    }
}
