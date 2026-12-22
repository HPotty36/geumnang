package com.geumnang.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val LocalGeumnangPalette = staticCompositionLocalOf { DayPalette }

private val GeumnangLightColors = lightColorScheme(
    primary = SealVermilion,
    onPrimary = PaperSurface,
    secondary = InkPrimary,
    onSecondary = PaperGround,
    background = PaperGround,
    onBackground = InkPrimary,
    surface = PaperSurface,
    onSurface = InkPrimary,
    surfaceVariant = PaperMuted,
    onSurfaceVariant = InkSecondary,
    outline = PaperHairline,
    outlineVariant = PaperHairline,
)

private val GeumnangDarkColors = darkColorScheme(
    primary = NightSealVermilion,
    onPrimary = NightGround,
    secondary = NightInkPrimary,
    onSecondary = NightGround,
    background = NightGround,
    onBackground = NightInkPrimary,
    surface = NightSurface,
    onSurface = NightInkPrimary,
    surfaceVariant = NightMuted,
    onSurfaceVariant = NightInkSecondary,
    outline = NightHairline,
    outlineVariant = NightHairline,
)

enum class ThemePreference {
    SYSTEM, DAY, NIGHT
}

@Composable
fun GeumnangTheme(
    preference: ThemePreference = ThemePreference.SYSTEM,
    content: @Composable () -> Unit,
) {
    val isDark = when (preference) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.DAY -> false
        ThemePreference.NIGHT -> true
    }

    val palette = if (isDark) NightPalette else DayPalette
    val colorScheme = if (isDark) GeumnangDarkColors else GeumnangLightColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !isDark
                    isAppearanceLightNavigationBars = !isDark
                }
            }
        }
    }

    CompositionLocalProvider(LocalGeumnangPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = GeumnangTypography,
            content = content,
        )
    }
}
