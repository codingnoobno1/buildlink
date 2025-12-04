package com.example.buildlink.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = OrangePrimary,
    onPrimary = TextOnDark,
    primaryContainer = OrangeDark,
    onPrimaryContainer = TextOnDark,
    secondary = TealAccent,
    onSecondary = TextOnDark,
    secondaryContainer = TealDark,
    onSecondaryContainer = TextOnDark,
    tertiary = AmberAccent,
    onTertiary = TextPrimary,
    tertiaryContainer = AmberDark,
    onTertiaryContainer = TextOnDark,
    background = BackgroundDark,
    onBackground = TextOnDark,
    surface = SurfaceDark,
    onSurface = TextOnDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    onError = TextOnDark
)

private val LightColorScheme = lightColorScheme(
    primary = OrangePrimary,
    onPrimary = TextOnDark,
    primaryContainer = OrangeLight,
    onPrimaryContainer = TextPrimary,
    secondary = BluePrimary,
    onSecondary = TextOnDark,
    secondaryContainer = BlueLight,
    onSecondaryContainer = TextPrimary,
    tertiary = TealAccent,
    onTertiary = TextOnDark,
    tertiaryContainer = TealLight,
    onTertiaryContainer = TextPrimary,
    background = BackgroundLight,
    onBackground = TextPrimary,
    surface = SurfaceLight,
    onSurface = TextPrimary,
    surfaceVariant = CardLight,
    onSurfaceVariant = TextSecondary,
    error = ErrorRed,
    onError = TextOnDark
)

@Composable
fun BuildLinkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to use our custom theme
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}