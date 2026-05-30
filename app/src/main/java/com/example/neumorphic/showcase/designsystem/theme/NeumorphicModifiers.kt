package com.example.neumorphic.showcase.designsystem.theme

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun getNeumorphicColors(): Triple<Color, Color, Color> {
    val colors = LocalHyperColors.current
    val isDark = colors === DarkHyperColors
    val bgColor = colors.liquidScreenBg
    val lightShadow = if (isDark) Color(0xFF26282C) else Color(0xFFFFFFFF)
    val darkShadow = if (isDark) Color(0xFF0D0E11) else Color(0xFFD1D9E6)
    return Triple(bgColor, lightShadow, darkShadow)
}

/** 凸起面：新拟态用浮雕阴影，玻璃态用半透（弹窗类设置 isOverlay 自带 mesh） */
@Composable
fun Modifier.neumorphicConvex(cornerRadius: Dp = 24.dp, elevation: Dp = 6.dp, isOverlay: Boolean = false): Modifier {
    if (LocalAppSkin.current == AppSkin.GLASS) {
        return if (isOverlay) this.glassConvexOverlay(cornerRadius, LocalGlassTokens.current)
        else this.glassConvex(cornerRadius, LocalGlassTokens.current)
    }
    val (bgColor, lightShadow, darkShadow) = getNeumorphicColors()
    return this.clip(RoundedCornerShape(cornerRadius)).background(bgColor).drawBehind {
        drawIntoCanvas { canvas ->
            val composePaint = Paint().apply {
                asFrameworkPaint().apply { isAntiAlias = true; maskFilter = BlurMaskFilter(elevation.toPx(), BlurMaskFilter.Blur.NORMAL) }
            }
            composePaint.color = darkShadow
            canvas.drawRoundRect(elevation.toPx() * 0.5f, elevation.toPx() * 0.5f, size.width + elevation.toPx() * 0.5f, size.height + elevation.toPx() * 0.5f, cornerRadius.toPx(), cornerRadius.toPx(), composePaint)
            composePaint.color = lightShadow
            canvas.drawRoundRect(-elevation.toPx() * 0.5f, -elevation.toPx() * 0.5f, size.width - elevation.toPx() * 0.5f, size.height - elevation.toPx() * 0.5f, cornerRadius.toPx(), cornerRadius.toPx(), composePaint)
        }
    }
}

/** 凹陷面 */
@Composable
fun Modifier.neumorphicConcave(cornerRadius: Dp = 24.dp, elevation: Dp = 4.dp, isOverlay: Boolean = false): Modifier {
    if (LocalAppSkin.current == AppSkin.GLASS) {
        return if (isOverlay) this.glassConcaveOverlay(cornerRadius, LocalGlassTokens.current)
        else this.glassConcave(cornerRadius, LocalGlassTokens.current)
    }
    val (bgColor, lightShadow, darkShadow) = getNeumorphicColors()
    return this.clip(RoundedCornerShape(cornerRadius)).background(bgColor).drawWithContent {
        drawIntoCanvas { canvas ->
            val ep = elevation.toPx(); val rp = cornerRadius.toPx()
            val blur = BlurMaskFilter(ep, BlurMaskFilter.Blur.NORMAL)
            val darkPaint = Paint().apply { color = darkShadow.copy(alpha = 0.8f); asFrameworkPaint().apply { isAntiAlias = true; maskFilter = blur; style = android.graphics.Paint.Style.STROKE; strokeWidth = ep * 2 } }
            canvas.drawRoundRect(-ep * 0.5f, -ep * 0.5f, size.width, size.height, rp, rp, darkPaint)
            val lightPaint = Paint().apply { color = lightShadow; asFrameworkPaint().apply { isAntiAlias = true; maskFilter = blur; style = android.graphics.Paint.Style.STROKE; strokeWidth = ep * 2 } }
            canvas.drawRoundRect(0f, 0f, size.width + ep * 0.5f, size.height + ep * 0.5f, rp, rp, lightPaint)
        }
        drawContent()
    }
}

@Composable
fun Modifier.neumorphic3D(cornerRadius: Dp = 28.dp, elevation: Dp = 8.dp, isOverlay: Boolean = false): Modifier =
    this.neumorphicConvex(cornerRadius, elevation, isOverlay)
