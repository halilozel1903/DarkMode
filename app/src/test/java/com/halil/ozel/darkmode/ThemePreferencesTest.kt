package com.halil.ozel.darkmode

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class ThemePreferencesTest {
    @get:Rule
    val folder = TemporaryFolder()

    private fun TestScope.preferences() = ThemePreferences(
        PreferenceDataStoreFactory.create(scope = backgroundScope) { folder.root.resolve("theme.preferences_pb") },
    )

    @Test
    fun `the first start follows the phone`() = runTest {
        assertEquals(ThemeMode.System, preferences().themeMode.first())
    }

    @Test
    fun `a choice is stored`() = runTest {
        val preferences = preferences()
        preferences.setThemeMode(ThemeMode.Dark)
        assertEquals(ThemeMode.Dark, preferences.themeMode.first())
    }

    @Test
    fun `only the system theme looks at the phone`() {
        assertEquals(listOf(false, true, false), ThemeMode.entries.map { it.isDark(systemIsDark = false) })
        assertEquals(listOf(false, true, true), ThemeMode.entries.map { it.isDark(systemIsDark = true) })
    }

    @Test
    fun `an unknown number is the system theme`() {
        assertEquals(ThemeMode.System, ThemeMode.fromStorageValue(9))
        assertEquals(ThemeMode.System, ThemeMode.fromStorageValue(null))
    }
}
