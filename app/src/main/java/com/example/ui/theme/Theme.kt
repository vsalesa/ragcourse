package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.model.AppThemeMode

private val CyberDarkColorScheme = darkColorScheme(
    primary = Indigo400,
    onPrimary = CyberVoid,
    primaryContainer = Indigo950,
    onPrimaryContainer = Indigo200,
    secondary = Cyan400,
    onSecondary = CyberVoid,
    secondaryContainer = CyberSurfaceSubtle,
    onSecondaryContainer = Sky300,
    tertiary = Emerald400,
    onTertiary = CyberVoid,
    tertiaryContainer = Color(0xFF0B2E24),
    onTertiaryContainer = Emerald300,
    background = CyberBg,
    onBackground = Slate50,
    surface = CyberSurface,
    onSurface = Slate50,
    surfaceVariant = CyberSurfaceSubtle,
    onSurfaceVariant = Slate300,
    outline = CyberBorder,
    outlineVariant = Slate600,
    error = Rose400,
    onError = CyberVoid,
    errorContainer = Color(0xFF3B1322),
    onErrorContainer = Rose300,
)

private val LightEditorialColorScheme = lightColorScheme(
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

private val HighContrastColorScheme = darkColorScheme(
    primary = HcCyan,
    onPrimary = PureBlack,
    primaryContainer = Color(0xFF00242B),
    onPrimaryContainer = HcCyan,
    secondary = HcYellow,
    onSecondary = PureBlack,
    secondaryContainer = Color(0xFF2B2600),
    onSecondaryContainer = HcYellow,
    tertiary = HcGreen,
    onTertiary = PureBlack,
    tertiaryContainer = Color(0xFF002916),
    onTertiaryContainer = HcGreen,
    background = PureBlack,
    onBackground = PureWhite,
    surface = HcSurface,
    onSurface = PureWhite,
    surfaceVariant = HcSurfaceSubtle,
    onSurfaceVariant = PureWhite,
    outline = PureWhite,
    outlineVariant = HcYellow,
    error = HcRed,
    onError = PureBlack,
    errorContainer = Color(0xFF330010),
    onErrorContainer = HcRed,
)

val LocalRagExtendedColors = staticCompositionLocalOf { CyberDarkRagExtendedColors }

object RagAcademyTheme {
    val colors: RagExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalRagExtendedColors.current
}

@Composable
fun RagAcademyTheme(
    themeMode: AppThemeMode = AppThemeMode.CYBER_DARK,
    content: @Composable () -> Unit,
) {
    val colorScheme = when (themeMode) {
        AppThemeMode.CYBER_DARK -> CyberDarkColorScheme
        AppThemeMode.LIGHT_EDITORIAL -> LightEditorialColorScheme
        AppThemeMode.HIGH_CONTRAST -> HighContrastColorScheme
    }
    val extendedColors = when (themeMode) {
        AppThemeMode.CYBER_DARK -> CyberDarkRagExtendedColors
        AppThemeMode.LIGHT_EDITORIAL -> LightEditorialRagExtendedColors
        AppThemeMode.HIGH_CONTRAST -> HighContrastRagExtendedColors
    }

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
    content: @Composable () -> Unit,
) {
    RagAcademyTheme(themeMode = AppThemeMode.CYBER_DARK, content = content)
}
