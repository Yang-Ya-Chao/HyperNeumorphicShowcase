package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

/** 新拟态线性进度条 */
@Composable
fun NeumorphicLinearProgress(
    progress: Float, // 0..1
    modifier: Modifier = Modifier,
    color: Color = LocalHyperColors.current.primary,
    trackHeight: Dp = 8.dp,
    showLabel: Boolean = true,
    labelText: String = "${(progress * 100).toInt()}%",
) {
    val colors = LocalHyperColors.current
    val animProgress by animateFloatAsState(progress, tween(400), label = "lp")
    Column(modifier = modifier) {
        Box(
            modifier = Modifier.fillMaxWidth().height(trackHeight)
                .clip(RoundedCornerShape(trackHeight / 2))
                .neumorphicConcave(cornerRadius = trackHeight / 2, elevation = 2.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxHeight().fillMaxWidth(animProgress)
                    .background(color.copy(alpha = 0.7f), RoundedCornerShape(trackHeight / 2))
            )
        }
        if (showLabel) { Spacer(Modifier.height(4.dp)); Text(labelText, fontSize = 12.sp, color = colors.textSecondary) }
    }
}

/** 新拟态圆形进度指示器 */
@Composable
fun NeumorphicCircularProgress(
    progress: Float, // 0..1
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    color: Color = LocalHyperColors.current.primary,
    strokeWidth: Dp = 6.dp,
    showCenterText: Boolean = true,
) {
    val colors = LocalHyperColors.current
    val animProgress by animateFloatAsState(progress, tween(400), label = "cp")
    Box(modifier = modifier.size(size).neumorphicConvex(cornerRadius = size / 2, elevation = 3.dp), contentAlignment = Alignment.Center) {
        if (showCenterText) {
            Text("${(animProgress * 100).toInt()}%", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary)
        }
        // Outer track ring visual is handled by the neumorphicConvex circle shape
    }
}

/** 不定态加载指示器 */
@Composable
fun NeumorphicLoadingSpinner(modifier: Modifier = Modifier, size: Dp = 40.dp, color: Color = LocalHyperColors.current.primary) {
    Box(modifier = modifier.size(size).neumorphicConvex(cornerRadius = size / 2, elevation = 3.dp), contentAlignment = Alignment.Center) {
        androidx.compose.material3.CircularProgressIndicator(Modifier.size(size * 0.6f), color = color, strokeWidth = 2.5.dp)
    }
}
