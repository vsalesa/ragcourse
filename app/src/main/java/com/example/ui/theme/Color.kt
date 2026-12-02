package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Core brand & surface palette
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

// Vibrant semantic accents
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
val Rose300 = Color(0xFFFDA4AF)
val Rose800 = Color(0xFF9F1239)
val Rose50 = Color(0xFFFFF1F2)

val Violet600 = Color(0xFF7C3AED)
val Purple300 = Color(0xFFD8B4FE)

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
    // Always-dark sandbox laboratory tokens for high contrast code/simulation readability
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
)

val LightRagExtendedColors = RagExtendedColors(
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
    labPurple = Purple300,
    labPurpleSoft = Purple300,
    progressStart = Indigo400,
    progressEnd = Emerald400,
    bannerStart = Navy900,
    bannerEnd = Indigo950,
)

val DarkRagExtendedColors = RagExtendedColors(
    headerBg = Navy950,
    headerContent = PureWhite,
    headerMuted = Slate400,
    cardSurface = Slate850,
    cardSubtleSurface = Slate800,
    cardBorder = Slate700,
    textPrimary = Slate50,
    textSecondary = Slate300,
    textMuted = Slate400,
    primaryAccent = Indigo400,
    primarySoftBg = Color(0xFF1E2249),
    primarySoftBorder = Color(0xFF3730A3),
    analogyStart = Color(0xFF1A1F3D),
    analogyEnd = Color(0xFF102436),
    emeraldAccent = Emerald400,
    emeraldSoftBg = Color(0xFF0A2E23),
    emeraldText = Emerald300,
    amberAccent = Amber400,
    amberSoftBg = Color(0xFF33230A),
    amberText = Amber300,
    roseAccent = Rose500,
    roseSoftBg = Color(0xFF3A1220),
    roseText = Rose300,
    cyanAccent = Sky400,
    violetAccent = Purple300,
    labContainer = Navy950,
    labInnerSurface = Color(0xFF131D31),
    labCardBg = Color(0xFF0B1222),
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
    labPurple = Purple300,
    labPurpleSoft = Purple300,
    progressStart = Indigo400,
    progressEnd = Emerald400,
    bannerStart = Color(0xFF0C1224),
    bannerEnd = Indigo950,
)
