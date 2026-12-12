package com.example.pemesananmakan.ui.theme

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
    primary = CulinaryPrimaryDark,
    onPrimary = CulinaryOnPrimaryDark,
    primaryContainer = CulinaryPrimaryContainerDark,
    onPrimaryContainer = CulinaryOnPrimaryContainerDark,
    secondary = CulinarySecondaryDark,
    onSecondary = CulinaryOnSecondaryDark,
    secondaryContainer = CulinarySecondaryContainerDark,
    onSecondaryContainer = CulinaryOnSecondaryContainerDark,
    tertiary = CulinaryTertiaryDark,
    onTertiary = CulinaryOnTertiaryDark,
    tertiaryContainer = CulinaryTertiaryContainerDark,
    onTertiaryContainer = CulinaryOnTertiaryContainerDark,
    background = CulinaryBackgroundDark,
    onBackground = CulinaryOnBackgroundDark,
    surface = CulinarySurfaceDark,
    onSurface = CulinaryOnSurfaceDark,
    surfaceVariant = CulinarySurfaceVariantDark,
    onSurfaceVariant = CulinaryOnSurfaceVariantDark,
    outline = CulinaryOutlineDark,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

private val LightColorScheme = lightColorScheme(
    primary = CulinaryPrimary,
    onPrimary = CulinaryOnPrimary,
    primaryContainer = CulinaryPrimaryContainer,
    onPrimaryContainer = CulinaryOnPrimaryContainer,
    secondary = CulinarySecondary,
    onSecondary = CulinaryOnSecondary,
    secondaryContainer = CulinarySecondaryContainer,
    onSecondaryContainer = CulinaryOnSecondaryContainer,
    tertiary = CulinaryTertiary,
    onTertiary = CulinaryOnTertiary,
    tertiaryContainer = CulinaryTertiaryContainer,
    onTertiaryContainer = CulinaryOnTertiaryContainer,
    background = CulinaryBackground,
    onBackground = CulinaryOnBackground,
    surface = CulinarySurface,
    onSurface = CulinaryOnSurface,
    surfaceVariant = CulinarySurfaceVariant,
    onSurfaceVariant = CulinaryOnSurfaceVariant,
    outline = CulinaryOutline,
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF)
)

@Composable
fun PemesananMakanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dimatikan default agar palet psikologi warna kuliner selalu konsisten di semua perangkat
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = colorScheme.background.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
