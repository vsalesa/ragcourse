package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Core Cyber / Editorial / High Contrast Palette Tokens
val CyberVoid = Color(0xFF060A14)
val CyberBg = Color(0xFF0B1120)
val CyberSurface = Color(0xFF111A2E)
val CyberSurfaceSubtle = Color(0xFF16223B)
val CyberBorder = Color(0xFF243452)

val Navy950 = Color(0xFF090F1E)
val Navy900 = Color(0xFF0F172A)
val Slate850 = Color(0xFF162033)
val Slate800 = Color(0xFF1E293B)
val Slate700 = Color(0xFF334155)
val Slate600 = Color(0xFF475569)
val Slate500 = Color(0xFF64748B)
val Slate400 = Color(0xFF94A3B8)
val Slate300 = Color(0xFFCBD5E1)
val Slate200 = Color(0xFFE2E8F0)
val Slate100 = Color(0xFFF1F5F9)
val Slate50 = Color(0xFFF8FAFC)
val PureWhite = Color(0xFFFFFFFF)
val PureBlack = Color(0xFF000000)

// Semantic Accents
val Indigo600 = Color(0xFF4F46E5)
val Indigo500 = Color(0xFF6366F1)
val Indigo400 = Color(0xFF818CF8)
val Indigo200 = Color(0xFFC7D2FE)
val Indigo50 = Color(0xFFEEF2FF)
val Indigo950 = Color(0xFF1E1B4B)

val Emerald600 = Color(0xFF059669)
val Emerald500 = Color(0xFF10B981)
val Emerald400 = Color(0xFF34D399)
val Emerald300 = Color(0xFF6EE7B7)
val Emerald800 = Color(0xFF065F46)
val Emerald50 = Color(0xFFECFDF5)

val Cyan600 = Color(0xFF0891B2)
val Cyan500 = Color(0xFF06B6D4)
val Cyan400 = Color(0xFF22D3EE)
val Sky400 = Color(0xFF38BDF8)
val Sky300 = Color(0xFF7DD3FC)
val Sky50 = Color(0xFFF0F9FF)

val Amber600 = Color(0xFFD97706)
val Amber500 = Color(0xFFF59E0B)
val Amber400 = Color(0xFFFBBF24)
val Amber300 = Color(0xFFFCD34D)
val Amber800 = Color(0xFFB45309)
val Amber50 = Color(0xFFFFFBEB)

val Rose600 = Color(0xFFE11D48)
val Rose500 = Color(0xFFF43F5E)
val Rose400 = Color(0xFFFB7185)
val Rose300 = Color(0xFFFDA4AF)
val Rose800 = Color(0xFF9F1239)
val Rose50 = Color(0xFFFFF1F2)

val Violet600 = Color(0xFF7C3AED)
val Violet400 = Color(0xFFA78BFA)
val Purple300 = Color(0xFFD8B4FE)

// High Contrast Neon Tokens
val HcCyan = Color(0xFF00E5FF)
val HcYellow = Color(0xFFFFEA00)
val HcGreen = Color(0xFF00FF87)
val HcRed = Color(0xFFFF3D71)
val HcMagenta = Color(0xFFE040FB)
val HcSurface = Color(0xFF0A0A0A)
val HcSurfaceSubtle = Color(0xFF141414)

@Immutable
data class RagExtendedColors(
    val headerBg: Color,
    val headerContent: Color,
    val headerMuted: Color,
    val cardSurface: Color,
    val cardSubtleSurface: Color,
    val cardBorder: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val primaryAccent: Color,
    val primarySoftBg: Color,
    val primarySoftBorder: Color,
    val analogyStart: Color,
    val analogyEnd: Color,
    val emeraldAccent: Color,
    val emeraldSoftBg: Color,
    val emeraldText: Color,
    val amberAccent: Color,
    val amberSoftBg: Color,
    val amberText: Color,
    val roseAccent: Color,
    val roseSoftBg: Color,
    val roseText: Color,
    val cyanAccent: Color,
    val violetAccent: Color,
    // Interactive Lab & Canvas Sandbox Colors
    val labContainer: Color,
    val labInnerSurface: Color,
    val labCardBg: Color,
    val labBorder: Color,
    val labTextPrimary: Color,
    val labTextSecondary: Color,
    val labTextMuted: Color,
    val labSky: Color,
    val labSkySoft: Color,
    val labEmerald: Color,
    val labEmeraldSoft: Color,
    val labAmber: Color,
    val labAmberSoft: Color,
    val labRose: Color,
    val labRoseSoft: Color,
    val labPurple: Color,
    val labPurpleSoft: Color,
    val progressStart: Color,
    val progressEnd: Color,
    val bannerStart: Color,
    val bannerEnd: Color,
    val codeBg: Color,
    val codeText: Color,
    val isHighContrast: Boolean = false,
)

val CyberDarkRagExtendedColors = RagExtendedColors(
    headerBg = CyberVoid,
    headerContent = PureWhite,
    headerMuted = Slate400,
    cardSurface = CyberSurface,
    cardSubtleSurface = CyberSurfaceSubtle,
    cardBorder = CyberBorder,
    textPrimary = Slate50,
    textSecondary = Slate300,
    textMuted = Slate400,
    primaryAccent = Indigo400,
    primarySoftBg = Color(0xFF1D244D),
    primarySoftBorder = Color(0xFF4338CA),
    analogyStart = Color(0xFF141D3B),
    analogyEnd = Color(0xFF0D2438),
    emeraldAccent = Emerald400,
    emeraldSoftBg = Color(0xFF0B2E24),
    emeraldText = Emerald300,
    amberAccent = Amber400,
    amberSoftBg = Color(0xFF33240B),
    amberText = Amber300,
    roseAccent = Rose400,
    roseSoftBg = Color(0xFF3B1322),
    roseText = Rose300,
    cyanAccent = Cyan400,
    violetAccent = Violet400,
    labContainer = CyberVoid,
    labInnerSurface = Color(0xFF0F192D),
    labCardBg = Color(0xFF091020),
    labBorder = CyberBorder,
    labTextPrimary = Slate50,
    labTextSecondary = Slate300,
    labTextMuted = Slate400,
    labSky = Cyan400,
    labSkySoft = Sky300,
    labEmerald = Emerald400,
    labEmeraldSoft = Emerald300,
    labAmber = Amber400,
    labAmberSoft = Amber300,
    labRose = Rose400,
    labRoseSoft = Rose300,
    labPurple = Violet400,
    labPurpleSoft = Purple300,
    progressStart = Cyan400,
    progressEnd = Emerald400,
    bannerStart = Color(0xFF0C152B),
    bannerEnd = Indigo950,
    codeBg = Color(0xFF050912),
    codeText = Color(0xFF93C5FD),
    isHighContrast = false,
)

val LightEditorialRagExtendedColors = RagExtendedColors(
    headerBg = Navy900,
    headerContent = PureWhite,
    headerMuted = Slate400,
    cardSurface = PureWhite,
    cardSubtleSurface = Slate50,
    cardBorder = Slate200,
    textPrimary = Navy900,
    textSecondary = Slate700,
    textMuted = Slate500,
    primaryAccent = Indigo600,
    primarySoftBg = Indigo50,
    primarySoftBorder = Indigo200,
    analogyStart = Indigo50,
    analogyEnd = Sky50,
    emeraldAccent = Emerald600,
    emeraldSoftBg = Emerald50,
    emeraldText = Emerald800,
    amberAccent = Amber600,
    amberSoftBg = Amber50,
    amberText = Amber800,
    roseAccent = Rose600,
    roseSoftBg = Rose50,
    roseText = Rose800,
    cyanAccent = Cyan600,
    violetAccent = Violet600,
    labContainer = Navy900,
    labInnerSurface = Slate800,
    labCardBg = Navy950,
    labBorder = Slate700,
    labTextPrimary = Slate50,
    labTextSecondary = Slate300,
    labTextMuted = Slate400,
    labSky = Sky400,
    labSkySoft = Sky300,
    labEmerald = Emerald400,
    labEmeraldSoft = Emerald300,
    labAmber = Amber400,
    labAmberSoft = Amber300,
    labRose = Rose500,
    labRoseSoft = Rose300,
    labPurple = Violet400,
    labPurpleSoft = Purple300,
    progressStart = Indigo400,
    progressEnd = Emerald400,
    bannerStart = Navy900,
    bannerEnd = Indigo950,
    codeBg = Navy950,
    codeText = Color(0xFFBAE6FD),
    isHighContrast = false,
)

val HighContrastRagExtendedColors = RagExtendedColors(
    headerBg = PureBlack,
    headerContent = PureWhite,
    headerMuted = HcYellow,
    cardSurface = HcSurface,
    cardSubtleSurface = HcSurfaceSubtle,
    cardBorder = PureWhite,
    textPrimary = PureWhite,
    textSecondary = PureWhite,
    textMuted = HcYellow,
    primaryAccent = HcCyan,
    primarySoftBg = Color(0xFF00242B),
    primarySoftBorder = HcCyan,
    analogyStart = Color(0xFF001C24),
    analogyEnd = Color(0xFF001018),
    emeraldAccent = HcGreen,
    emeraldSoftBg = Color(0xFF002916),
    emeraldText = HcGreen,
    amberAccent = HcYellow,
    amberSoftBg = Color(0xFF2B2600),
    amberText = HcYellow,
    roseAccent = HcRed,
    roseSoftBg = Color(0xFF330010),
    roseText = HcRed,
    cyanAccent = HcCyan,
    violetAccent = HcMagenta,
    labContainer = PureBlack,
    labInnerSurface = HcSurface,
    labCardBg = PureBlack,
    labBorder = PureWhite,
    labTextPrimary = PureWhite,
    labTextSecondary = PureWhite,
    labTextMuted = HcYellow,
    labSky = HcCyan,
    labSkySoft = HcCyan,
    labEmerald = HcGreen,
    labEmeraldSoft = HcGreen,
    labAmber = HcYellow,
    labAmberSoft = HcYellow,
    labRose = HcRed,
    labRoseSoft = HcRed,
    labPurple = HcMagenta,
    labPurpleSoft = HcMagenta,
    progressStart = HcCyan,
    progressEnd = HcGreen,
    bannerStart = PureBlack,
    bannerEnd = Color(0xFF001A24),
    codeBg = PureBlack,
    codeText = HcGreen,
    isHighContrast = true,
)
