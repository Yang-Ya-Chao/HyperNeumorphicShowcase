package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.DarkHyperColors
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun NeumorphicButton(
    text: String, onClick: () -> Unit, modifier: Modifier = Modifier,
    enabled: Boolean = true, isPrimary: Boolean = true, isLoading: Boolean = false,
    height: Dp = 52.dp, cornerRadius: Dp = 26.dp, icon: (@Composable () -> Unit)? = null,
) {
    val haptic = LocalHapticFeedback.current
    val colors = LocalHyperColors.current
    val isDark = colors === DarkHyperColors

    // 使用 pointerInput + detectTapGestures 替代 MutableInteractionSource，确保短按也有动画
    var isPressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val scaleAnim = remember { Animatable(1f) }

    fun pressDown() {
        isPressed = true
        scope.launch { scaleAnim.snapTo(0.95f) }
    }
    fun pressUp() {
        isPressed = false
        scope.launch {
            delay(60)
            scaleAnim.animateTo(1f, tween(200, easing = FastOutSlowInEasing))
        }
    }

    val textColor = when {
        !enabled -> (if (isDark) Color.White else Color.Black).copy(alpha = 0.3f)
        isPrimary -> colors.primary
        else -> colors.textSecondary
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .height(height)
            .scale(scaleAnim.value)
            .then(when {
                !enabled -> Modifier.neumorphicConcave(cornerRadius, elevation = 1.5.dp)
                isPressed -> Modifier.neumorphicConcave(cornerRadius)
                else -> Modifier.neumorphicConvex(cornerRadius)
            })
            .clip(RoundedCornerShape(cornerRadius))
            .background(textColor.copy(alpha = 0.03f))
            .pointerInput(enabled) {
                if (enabled && !isLoading) {
                    detectTapGestures(
                        onPress = { pressDown(); tryAwaitRelease(); pressUp() },
                        onTap = { haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove); onClick() }
                    )
                }
            }
            .padding(horizontal = 24.dp)
    ) {
        if (isLoading) CircularProgressIndicator(Modifier.size(22.dp), color = colors.primary, strokeWidth = 2.dp)
        else if (icon != null) Row(verticalAlignment = Alignment.CenterVertically) {
            icon(); Spacer(Modifier.width(6.dp))
            Text(text, color = textColor, fontSize = 16.sp, fontWeight = if (isPrimary) FontWeight.SemiBold else FontWeight.Normal)
        }
        else Text(text, color = textColor, fontSize = 16.sp, fontWeight = if (isPrimary) FontWeight.SemiBold else FontWeight.Normal)
    }
}
