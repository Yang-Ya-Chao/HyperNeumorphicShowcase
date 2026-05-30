package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.neumorphic.showcase.designsystem.theme.DarkHyperColors
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave

/** 骨架屏闪烁动画 */
@Composable
fun NeumorphicSkeleton(modifier: Modifier = Modifier, width: Dp = 200.dp, height: Dp = 16.dp, cornerRadius: Dp = 8.dp) {
    val colors = LocalHyperColors.current
    val isDark = colors === DarkHyperColors
    val shimmerColor = if (isDark) colors.textPrimary.copy(alpha = 0.08f) else colors.textPrimary.copy(alpha = 0.06f)
    val infinite = rememberInfiniteTransition(label = "sk")
    val translate by infinite.animateFloat(0f, 1000f, infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Restart), label = "skt")
    val brush = Brush.linearGradient(listOf(shimmerColor, shimmerColor.copy(alpha = 0.3f), shimmerColor), start = Offset(translate - 200f, 0f), end = Offset(translate, 0f))

    Box(modifier = modifier.width(width).height(height).clip(RoundedCornerShape(cornerRadius)).neumorphicConcave(cornerRadius = cornerRadius, elevation = 1.dp).background(brush))
}

/** 骨架屏列表 */
@Composable
fun NeumorphicSkeletonList(lines: Int = 3, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(lines) { i ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                NeumorphicSkeleton(Modifier, width = 40.dp, height = 40.dp, cornerRadius = 20.dp)
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    NeumorphicSkeleton(Modifier, width = (if (i == 0) 160 else 200).dp, height = 14.dp)
                    Spacer(Modifier.height(8.dp))
                    NeumorphicSkeleton(Modifier, width = 240.dp, height = 12.dp)
                }
            }
        }
    }
}
