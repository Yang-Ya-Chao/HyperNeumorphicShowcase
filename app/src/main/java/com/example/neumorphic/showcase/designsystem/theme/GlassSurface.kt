package com.example.neumorphic.showcase.designsystem.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** 全屏 mesh：所有光斑在整个屏幕范围内扩散融合 */
private fun DrawScope.drawMesh(tokens: GlassTokens, fullSize: Size, origin: Offset = Offset.Zero) {
    drawRect(tokens.meshBase)
    val minDim = minOf(fullSize.width, fullSize.height)
    for (spot in tokens.meshSpots) {
        val center = Offset(
            spot.xFraction * fullSize.width - origin.x,
            spot.yFraction * fullSize.height - origin.y,
        )
        val radius = (spot.radiusFraction * minDim).coerceAtLeast(1f)
        drawRect(brush = Brush.radialGradient(listOf(spot.color, Color.Transparent), center = center, radius = radius))
    }
}

/** 全局唯一 mesh 背景 */
@Composable
fun GlassMeshBackground(tokens: GlassTokens, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize().drawBehind { drawMesh(tokens, fullSize = size) })
}

/**
 * 玻璃凸起面（页面内组件用）：不画 mesh，半透叠加让全局 mesh 透出
 */
@Composable
fun Modifier.glassConvex(cornerRadius: Dp, tokens: GlassTokens = LocalGlassTokens.current): Modifier {
    val rp = with(LocalDensity.current) { cornerRadius.toPx() }
    return this
        .drawBehind { drawRoundRect(color = tokens.outerShadow, topLeft = Offset(0f, 2.dp.toPx()), size = size, cornerRadius = CornerRadius(rp, rp)) }
        .clip(RoundedCornerShape(cornerRadius))
        .drawBehind { drawRect(tokens.tintConvex) }
        .drawWithContent { drawContent(); drawRect(color = tokens.innerHighlight, size = Size(size.width, 1.dp.toPx())) }
        .drawBehind { drawRoundRect(brush = Brush.linearGradient(listOf(tokens.borderHi, tokens.borderLo)), cornerRadius = CornerRadius(rp, rp), style = Stroke(1.dp.toPx())) }
}

/**
 * 玻璃凹陷面（页面内组件用）
 */
@Composable
fun Modifier.glassConcave(cornerRadius: Dp, tokens: GlassTokens = LocalGlassTokens.current): Modifier {
    val rp = with(LocalDensity.current) { cornerRadius.toPx() }
    return this
        .clip(RoundedCornerShape(cornerRadius))
        .drawBehind { drawRect(tokens.tintConcave) }
        .drawBehind { drawRoundRect(brush = Brush.linearGradient(listOf(tokens.borderHi, tokens.borderLo)), cornerRadius = CornerRadius(rp, rp), style = Stroke(1.dp.toPx())) }
}

// ══════════════════════════════════════════════
// overlay 版本：弹窗/底部面板等独立浮层用，自带 mesh
// ══════════════════════════════════════════════

/**
 * 玻璃凸起面（弹窗/浮层用）：自带 mesh，与主页面相同的全局光斑体系对齐
 */
@Composable
fun Modifier.glassConvexOverlay(cornerRadius: Dp, tokens: GlassTokens = LocalGlassTokens.current): Modifier {
    var winOffset by remember { mutableStateOf(Offset.Zero) }
    val density = LocalDensity.current
    val cfg = LocalConfiguration.current
    val fullSize = with(density) { Size(cfg.screenWidthDp.dp.toPx(), cfg.screenHeightDp.dp.toPx()) }
    val rp = with(density) { cornerRadius.toPx() }

    return this
        .onGloballyPositioned { winOffset = it.positionInWindow() }
        .drawBehind { drawRoundRect(color = tokens.outerShadow, topLeft = Offset(0f, 2.dp.toPx()), size = size, cornerRadius = CornerRadius(rp, rp)) }
        .clip(RoundedCornerShape(cornerRadius))
        .drawBehind { drawMesh(tokens, fullSize, winOffset); drawRect(tokens.tintConvex) }
        .drawWithContent { drawContent(); drawRect(color = tokens.innerHighlight, size = Size(size.width, 1.dp.toPx())) }
        .drawBehind { drawRoundRect(brush = Brush.linearGradient(listOf(tokens.borderHi, tokens.borderLo)), cornerRadius = CornerRadius(rp, rp), style = Stroke(1.dp.toPx())) }
}

/**
 * 玻璃凹陷面（弹窗/浮层用）：自带 mesh
 */
@Composable
fun Modifier.glassConcaveOverlay(cornerRadius: Dp, tokens: GlassTokens = LocalGlassTokens.current): Modifier {
    var winOffset by remember { mutableStateOf(Offset.Zero) }
    val density = LocalDensity.current
    val cfg = LocalConfiguration.current
    val fullSize = with(density) { Size(cfg.screenWidthDp.dp.toPx(), cfg.screenHeightDp.dp.toPx()) }
    val rp = with(density) { cornerRadius.toPx() }

    return this
        .onGloballyPositioned { winOffset = it.positionInWindow() }
        .clip(RoundedCornerShape(cornerRadius))
        .drawBehind { drawMesh(tokens, fullSize, winOffset); drawRect(tokens.tintConcave) }
        .drawBehind { drawRoundRect(brush = Brush.linearGradient(listOf(tokens.borderHi, tokens.borderLo)), cornerRadius = CornerRadius(rp, rp), style = Stroke(1.dp.toPx())) }
}
