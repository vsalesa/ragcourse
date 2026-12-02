package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val RagLightColorScheme = lightColorScheme(
    primary = Indigo600,
    onPrimary = PureWhite,
    primaryContainer = Indigo50,
    onPrimaryContainer = Indigo600,
    secondary = Cyan600,
    onSecondary = PureWhite,
    secondaryContainer = Sky50,
    onSecondaryContainer = Cyan600,
    tertiary = Emerald600,
    onTertiary = PureWhite,
    tertiaryContainer = Emerald50,
    onTertiaryContainer = Emerald800,
    background = Slate100,
    onBackground = Navy900,
    surface = PureWhite,
    onSurface = Navy900,
    surfaceVariant = Slate50,
    onSurfaceVariant = Slate700,
    outline = Slate200,
    outlineVariant = Slate300,
    error = Rose600,
    onError = PureWhite,
    errorContainer = Rose50,
    onErrorContainer = Rose800,
)

private val RagDarkColorScheme = darkColorScheme(
    primary = Indigo400,
    onPrimary = Navy950,
    primaryContainer = Indigo950,
    onPrimaryContainer = Indigo200,
    secondary = Sky400,
    onSecondary = Navy950,
    secondaryContainer = Slate800,
    onSecondaryContainer = Sky300,
    tertiary = Emerald400,
    onTertiary = Navy950,
    tertiaryContainer = Color(0xFF0A2E23),
    onTertiaryContainer = Emerald300,
    background = Navy900,
    onBackground = Slate50,
    surface = Slate850,
    onSurface = Slate50,
    surfaceVariant = Slate800,
    onSurfaceVariant = Slate300,
    outline = Slate700,
    outlineVariant = Slate600,
    error = Rose500,
    onError = PureWhite,
    errorContainer = Color(0xFF3A1220),
    onErrorContainer = Rose300,
)

val LocalRagExtendedColors = staticCompositionLocalOf { LightRagExtendedColors }

object RagAcademyTheme {
    val colors: RagExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalRagExtendedColors.current
}

@Composable
fun RagAcademyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) RagDarkColorScheme else RagLightColorScheme
    val extendedColors = if (darkTheme) DarkRagExtendedColors else LightRagExtendedColors

    CompositionLocalProvider(LocalRagExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content,
        )
    }
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    RagAcademyTheme(darkTheme = darkTheme, content = content)
}
