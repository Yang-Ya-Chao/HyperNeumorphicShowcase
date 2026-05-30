package com.example.neumorphic.showcase.designsystem.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class MeshSpot(
    val xFraction: Float, val yFraction: Float, val color: Color, val radiusFraction: Float,
)

data class GlassTokens(
    val meshBase: Color, val meshSpots: List<MeshSpot>,
    val tintConvex: Color, val tintConcave: Color,
    val borderHi: Color, val borderLo: Color,
    val innerHighlight: Color, val outerShadow: Color,
    val textPrimary: Color, val textSecondary: Color, val textTertiary: Color,
)

val DarkGlassTokens = GlassTokens(
    meshBase = Color(0xFF0F1320),
    meshSpots = listOf(
        MeshSpot(0.20f, 0.25f, Color(0x8C4A6EAA), 0.55f),
        MeshSpot(0.84f, 0.16f, Color(0x73786096), 0.52f),
        MeshSpot(0.30f, 0.90f, Color(0x663C7878), 0.55f),
        MeshSpot(0.90f, 0.82f, Color(0x6B5A548C), 0.55f),
    ),
    tintConvex = Color(0x1FFFFFFF),
    tintConcave = Color(0x24000000),
    borderHi = Color(0x8CFFFFFF),
    borderLo = Color(0x1FFFFFFF),
    innerHighlight = Color(0x73FFFFFF),
    outerShadow = Color(0x47000000),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xC7FFFFFF),
    textTertiary = Color(0x8CFFFFFF),
)

val LightGlassTokens = GlassTokens(
    meshBase = Color(0xFFF3EFEA),
    meshSpots = listOf(
        MeshSpot(0.18f, 0.22f, Color(0x735AA0F0), 0.62f),
        MeshSpot(0.86f, 0.15f, Color(0x669C8AE6), 0.60f),
        MeshSpot(0.28f, 0.90f, Color(0x6B4FB8C9), 0.62f),
        MeshSpot(0.90f, 0.84f, Color(0x617E86E0), 0.60f),
        MeshSpot(0.52f, 0.46f, Color(0x4F7FC0E8), 0.82f),
    ),
    tintConvex = Color(0x2EFFFFFF),
    tintConcave = Color(0x12000000),
    borderHi = Color(0xCCFFFFFF),
    borderLo = Color(0x1F000000),
    innerHighlight = Color(0x80FFFFFF),
    outerShadow = Color(0x33737D99),
    textPrimary = Color(0xFF1A1B1E),
    textSecondary = Color(0xB31A1B1E),
    textTertiary = Color(0x801A1B1E),
)

val LocalGlassTokens = staticCompositionLocalOf { DarkGlassTokens }

enum class AppSkin { NEUMORPHISM, GLASS }
val LocalAppSkin = staticCompositionLocalOf { AppSkin.NEUMORPHISM }

fun glassTokensFor(isDark: Boolean): GlassTokens = if (isDark) DarkGlassTokens else LightGlassTokens
