package com.halil.ozel.darkmode

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Color(0xFF3655C8),
    secondary = Color(0xFF8B3F5E),
    tertiary = Color(0xFF236A5B),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB8C7FF),
    secondary = Color(0xFFFFC2D1),
    tertiary = Color(0xFFAAD7C8),
)

/** Android 12 and newer take the colors from the wallpaper. Older versions use the two color schemes above. */
@Composable
fun DarkModeTheme(dark: Boolean, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val colors = when {
        Build.VERSION.SDK_INT < Build.VERSION_CODES.S -> if (dark) DarkColors else LightColors
        dark -> dynamicDarkColorScheme(context)
        else -> dynamicLightColorScheme(context)
    }
    MaterialTheme(colors, content = content)
}
