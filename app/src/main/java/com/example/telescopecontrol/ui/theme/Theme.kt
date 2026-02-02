package com.example.telescopecontrol.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),
    secondary = Color(0xFFCE93D8),
    tertiary = Color(0xFF80CBC4),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White,
    error = Color(0xFFCF6679)
)

// Night vision color scheme - all shades of red to preserve dark adaptation
private val NightVisionColorScheme = darkColorScheme(
    primary = Color(0xFF8B0000),           // Dark red
    secondary = Color(0xFF660000),          // Darker red
    tertiary = Color(0xFF4D0000),           // Even darker red
    background = Color(0xFF0D0000),         // Very dark red/black
    surface = Color(0xFF1A0000),            // Dark red surface
    surfaceVariant = Color(0xFF2D0000),     // Slightly lighter surface
    onPrimary = Color(0xFFFF6666),          // Light red text on primary
    onSecondary = Color(0xFFFF4444),        // Light red text on secondary
    onTertiary = Color(0xFFFF3333),         // Light red text on tertiary
    onBackground = Color(0xFFFF6666),       // Light red text on background
    onSurface = Color(0xFFFF6666),          // Light red text on surface
    onSurfaceVariant = Color(0xFFCC5555),   // Muted red text
    outline = Color(0xFF660000),            // Red outline
    outlineVariant = Color(0xFF4D0000),     // Darker red outline
    error = Color(0xFFFF4444),              // Bright red for errors
    primaryContainer = Color(0xFF330000),   // Dark red container
    onPrimaryContainer = Color(0xFFFF8888)  // Light red on container
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF1976D2),
    secondary = Color(0xFF7B1FA2),
    tertiary = Color(0xFF00796B),
    background = Color(0xFFFAFAFA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun TelescopeControlTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    nightVisionEnabled: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        nightVisionEnabled -> NightVisionColorScheme
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme && !nightVisionEnabled
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
