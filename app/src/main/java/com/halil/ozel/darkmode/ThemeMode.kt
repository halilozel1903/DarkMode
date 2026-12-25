package com.halil.ozel.darkmode

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** The number of a theme is stored on the phone, so it must stay the same. */
enum class ThemeMode(
    val storageValue: Int,
    @StringRes val label: Int,
    @StringRes val info: Int,
    @DrawableRes val icon: Int,
) {
    Light(0, R.string.theme_light, R.string.theme_light_info, R.drawable.ic_light),
    Dark(1, R.string.theme_dark, R.string.theme_dark_info, R.drawable.ic_dark),
    System(2, R.string.theme_system, R.string.theme_system_info, R.drawable.ic_system);

    fun isDark(systemIsDark: Boolean): Boolean = when (this) {
        Light -> false
        Dark -> true
        System -> systemIsDark
    }

    companion object {
        fun fromStorageValue(value: Int?): ThemeMode = entries.firstOrNull { it.storageValue == value } ?: System
    }
}
