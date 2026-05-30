package com.example.neumorphic.showcase.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class HyperColors(
    val background: Color, val cardBackground: Color,
    val pageGradientTop: Color, val pageGradientMid: Color, val pageGradientBottom: Color,
    val textPrimary: Color, val textSecondary: Color, val textTertiary: Color,
    val primary: Color, val primaryVariant: Color,
    val success: Color, val warning: Color, val error: Color,
    val rangeStart: Color, val rangeEnd: Color, val rangeAccent: Color,
    val tempStart: Color, val tempEnd: Color, val tempAccent: Color,
    val tripGradStart: Color, val tripGradEnd: Color,
    val healthGradStart: Color, val healthGradEnd: Color,
    val iconBackground: Color, val badgeBackground: Color, val badgeText: Color,
    val border: Color, val divider: Color,
    val liquidScreenBg: Color, val liquidCardBg: Color,
    val liquidEditOverlayBg: Color, val liquidDangerBg: Color,
)

val LightHyperColors = HyperColors(
    background = Color(0xFFF2F4F8), cardBackground = Color(0xFFFFFFFF),
    pageGradientTop = Color(0xFFEAF1FF), pageGradientMid = Color(0xFFF5F6FB), pageGradientBottom = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF111111), textSecondary = Color(0xFF6F7280), textTertiary = Color(0xFFB5B5C0),
    primary = Color(0xFF007AFF), primaryVariant = Color(0xFF0062CC),
    success = Color(0xFF32BB78), warning = Color(0xFFFFB300), error = Color(0xFFFF5252),
    rangeStart = Color(0xFFD7F2DE), rangeEnd = Color(0xFFE8FFE8), rangeAccent = Color(0xFF32BB78),
    tempStart = Color(0xFFD9F0FF), tempEnd = Color(0xFFEAF7FF), tempAccent = Color(0xFF1976D2),
    tripGradStart = Color(0xFFE2EBFF), tripGradEnd = Color(0xFFF1F5FF),
    healthGradStart = Color(0xFFD7F2DE), healthGradEnd = Color(0xFFEEFBF1),
    iconBackground = Color(0xFFF2F4F8), badgeBackground = Color(0xFFE8F4FF), badgeText = Color(0xFF007AFF),
    border = Color(0xFFE5E5E5), divider = Color(0xFFF0F0F0),
    liquidScreenBg = Color(0xFFF2F4F8), liquidCardBg = Color(0xFFFFFFFF),
    liquidEditOverlayBg = Color(0xCC1F2937), liquidDangerBg = Color(0xFFFF4D4F),
)

val DarkHyperColors = HyperColors(
    background = Color(0xFF1A1B1E), cardBackground = Color(0xFF1E1E1E),
    pageGradientTop = Color(0xFF0D1117), pageGradientMid = Color(0xFF12161C), pageGradientBottom = Color(0xFF1A1E25),
    textPrimary = Color(0xFFF5F5F5), textSecondary = Color(0xFFB3B3B3), textTertiary = Color(0xFF808080),
    primary = Color(0xFF0A84FF), primaryVariant = Color(0xFF0070E0),
    success = Color(0xFF30D158), warning = Color(0xFFFFB74D), error = Color(0xFFFF8A80),
    rangeStart = Color(0xFF1B3A24), rangeEnd = Color(0xFF223D2A), rangeAccent = Color(0xFF30D158),
    tempStart = Color(0xFF1A2E3D), tempEnd = Color(0xFF1E3344), tempAccent = Color(0xFF82B1FF),
    tripGradStart = Color(0xFF1A2340), tripGradEnd = Color(0xFF1E2845),
    healthGradStart = Color(0xFF1B3A24), healthGradEnd = Color(0xFF1F3D28),
    iconBackground = Color(0xFF2A2A2A), badgeBackground = Color(0xFF0A2A4A), badgeText = Color(0xFF0A84FF),
    border = Color(0xFF2D2D2D), divider = Color(0xFF262626),
    liquidScreenBg = Color(0xFF1A1B1E), liquidCardBg = Color(0xFF1A1D22),
    liquidEditOverlayBg = Color(0xCC0F1115), liquidDangerBg = Color(0xFFFF6B6E),
)

val LocalHyperColors = staticCompositionLocalOf { LightHyperColors }
val MiBlue40 = Color(0xFF4C8EFF); val MiGreen40 = Color(0xFF6DD400)
val MiBlue80 = Color(0xFFADC9FF); val MiGreen80 = Color(0xFFB5F37F)
