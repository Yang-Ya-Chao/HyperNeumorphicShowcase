package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

@Composable
fun NeumorphicSlider(
    value: Float, valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit, activeColor: Color,
    limitValue: Float? = null, modifier: Modifier = Modifier,
) {
    val range = valueRange.endInclusive - valueRange.start
    val fraction = ((value - valueRange.start) / range).coerceIn(0f, 1f)
    val currentOnValueChange by rememberUpdatedState(onValueChange)
    val haptic = LocalHapticFeedback.current

    BoxWithConstraints(modifier = modifier.fillMaxWidth().height(32.dp), contentAlignment = Alignment.CenterStart) {
        val w = constraints.maxWidth.toFloat(); val tr = 16.dp; val trPx = with(LocalDensity.current) { tr.toPx() }; val max = w - trPx * 2
        fun px(v: Float) { val f = ((v - trPx) / max).coerceIn(0f, 1f); currentOnValueChange(valueRange.start + f * range) }
        Box(
            Modifier.fillMaxSize()
                .pointerInput(Unit) { detectDragGestures(
                    onDragStart = { haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove) },
                    onDrag = { c, _ -> px(c.position.x) }
                ) }
                .pointerInput(Unit) { detectTapGestures(
                    onTap = { haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove); px(it.x) }
                ) },
            contentAlignment = Alignment.CenterStart
        ) {
            Box(Modifier.fillMaxWidth().height(14.dp).neumorphicConcave(cornerRadius = 7.dp, elevation = 2.dp)) {
                Box(Modifier.fillMaxHeight().fillMaxWidth(fraction).background(activeColor.copy(alpha = 0.8f), RoundedCornerShape(7.dp)))
            }
            if (limitValue != null) {
                val lf = ((limitValue - valueRange.start) / range).coerceIn(0f, 1f)
                Box(Modifier.offset(x = with(LocalDensity.current) { (lf * max).toDp() } - 1.5.dp).width(3.dp).height(24.dp).background(LocalHyperColors.current.textPrimary.copy(alpha = 0.3f), RoundedCornerShape(1.5.dp)))
            }
            Box(
                Modifier.offset(x = with(LocalDensity.current) { (fraction * max).toDp() }).size(tr * 2).neumorphicConvex(cornerRadius = tr, elevation = 2.dp),
                contentAlignment = Alignment.Center
            ) { Box(Modifier.size(8.dp).background(activeColor, CircleShape)) }
        }
    }
}
