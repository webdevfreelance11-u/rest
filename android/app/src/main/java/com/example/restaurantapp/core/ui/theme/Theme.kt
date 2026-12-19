package com.example.restaurantapp.core.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    background = androidx.compose.ui.graphics.Color(0xFFF7F4EF),
    surface = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    onBackground = androidx.compose.ui.graphics.Color(0xFF1F2937),
    primary = androidx.compose.ui.graphics.Color(0xFFB45309),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFF92400E),
)
private val DarkColors = darkColorScheme(
    background = androidx.compose.ui.graphics.Color(0xFF14110F),
    surface = androidx.compose.ui.graphics.Color(0xFF1D1916),
    onBackground = androidx.compose.ui.graphics.Color(0xFFF3EDE4),
    primary = androidx.compose.ui.graphics.Color(0xFFF59E0B),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFFFBBF24),
)

@Composable
fun RestaurantTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colors.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }
    MaterialTheme(colorScheme = colors, typography = Typography(), content = content)
}
