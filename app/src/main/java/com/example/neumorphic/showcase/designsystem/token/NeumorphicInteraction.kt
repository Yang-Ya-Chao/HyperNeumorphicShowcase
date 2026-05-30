package com.example.neumorphic.showcase.designsystem.token

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** 统一新拟态点击：缩放 + 触觉 + 无涟漪 + 光影联动（按下凹，抬起凸）。短按长按均有效。 */
@Composable
fun Modifier.neumorphicClickable(
    enabled: Boolean = true, cornerRadius: Dp = 24.dp,
    convexElevation: Dp = 6.dp, concaveElevation: Dp = 4.dp,
    scalePressed: Float = 0.95f, durationMs: Int = 150,
    hapticType: HapticFeedbackType = HapticFeedbackType.TextHandleMove,
    onClick: () -> Unit
): Modifier {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val scaleAnim = remember { Animatable(1f) }

    return this
        .scale(scaleAnim.value)
        .then(if (isPressed && enabled) neumorphicConcave(cornerRadius, concaveElevation) else neumorphicConvex(cornerRadius, convexElevation))
        .pointerInput(enabled) {
            if (enabled) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        scope.launch { scaleAnim.snapTo(scalePressed) }
                        tryAwaitRelease()
                        isPressed = false
                        scope.launch {
                            delay(60)
                            scaleAnim.animateTo(1f, tween(durationMs, easing = FastOutSlowInEasing))
                        }
                    },
                    onTap = { haptic.performHapticFeedback(hapticType); onClick() }
                )
            }
        }
}

/** 简化版：仅缩放 + 触觉，不改变阴影状态 */
@Composable
fun Modifier.neumorphicTap(
    enabled: Boolean = true, scalePressed: Float = 0.95f, durationMs: Int = 150,
    hapticType: HapticFeedbackType = HapticFeedbackType.TextHandleMove, onClick: () -> Unit
): Modifier {
    val haptic = LocalHapticFeedback.current
    var isPressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val scaleAnim = remember { Animatable(1f) }

    return this
        .scale(scaleAnim.value)
        .pointerInput(enabled) {
            if (enabled) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        scope.launch { scaleAnim.snapTo(scalePressed) }
                        tryAwaitRelease()
                        isPressed = false
                        scope.launch {
                            delay(60)
                            scaleAnim.animateTo(1f, tween(durationMs, easing = FastOutSlowInEasing))
                        }
                    },
                    onTap = { haptic.performHapticFeedback(hapticType); onClick() }
                )
            }
        }
}
