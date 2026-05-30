package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

/** 头像 */
@Composable
fun NeumorphicAvatar(
    content: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
) {
    Box(modifier = modifier.size(size).neumorphicConvex(cornerRadius = size / 2, elevation = 2.dp), contentAlignment = Alignment.Center) { content() }
}

/** 徽章 */
@Composable
fun NeumorphicBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = LocalHyperColors.current.primary,
) {
    val colors = LocalHyperColors.current
    Box(
        modifier = modifier.clip(RoundedCornerShape(10.dp)).background(color.copy(alpha = 0.15f)).neumorphicConvex(cornerRadius = 10.dp, elevation = 1.5.dp).padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = color)
    }
}

/** 分割线 */
@Composable
fun NeumorphicDivider(modifier: Modifier = Modifier) {
    val colors = LocalHyperColors.current
    Box(modifier = modifier.fillMaxWidth().height(1.dp).padding(horizontal = 16.dp).background(colors.divider))
}

/** 空状态 */
@Composable
fun NeumorphicEmptyState(
    icon: String = "📭",
    title: String = "暂无内容",
    subtitle: String = "",
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    val colors = LocalHyperColors.current
    Column(modifier = modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(72.dp).neumorphicConvex(cornerRadius = 36.dp, elevation = 3.dp), contentAlignment = Alignment.Center) { Text(icon, fontSize = 32.sp) }
        Spacer(Modifier.height(16.dp))
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = colors.textPrimary)
        if (subtitle.isNotEmpty()) { Spacer(Modifier.height(6.dp)); Text(subtitle, fontSize = 14.sp, color = colors.textSecondary) }
        if (action != null) { Spacer(Modifier.height(20.dp)); action() }
    }
}

/** FAB 浮动按钮 */
@Composable
fun NeumorphicFAB(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    content: @Composable () -> Unit = { Text("+", fontSize = 28.sp, fontWeight = FontWeight.Light, color = LocalHyperColors.current.primary) },
) {
    val haptic = LocalHapticFeedback.current
    Box(
        modifier = modifier.size(size).neumorphicConvex(cornerRadius = size / 2, elevation = 4.dp)
            .neumorphicTap(onClick = { haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove); onClick() }),
        contentAlignment = Alignment.Center
    ) { content() }
}
