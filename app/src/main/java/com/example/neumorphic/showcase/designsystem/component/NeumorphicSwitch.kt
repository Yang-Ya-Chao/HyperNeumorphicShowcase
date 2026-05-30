package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import com.example.neumorphic.showcase.designsystem.theme.DarkHyperColors
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

@Composable
fun NeumorphicSwitch(checked: Boolean, onCheckedChange: (Boolean) -> Unit, modifier: Modifier = Modifier) {
    val haptic = LocalHapticFeedback.current; val colors = LocalHyperColors.current; val isDark = colors === DarkHyperColors
    val thumbOffset by animateDpAsState(if (checked) 24.dp else 4.dp, tween(250, easing = FastOutSlowInEasing), label = "so")
    val trackColor by animateColorAsState(if (checked) { if (isDark) colors.primary else colors.success } else Color.Transparent, tween(250), label = "tc")
    Box(
        modifier = modifier.width(52.dp).height(28.dp)
            .neumorphicConcave(cornerRadius = 14.dp, elevation = 1.5.dp)
            .background(trackColor, RoundedCornerShape(14.dp))
            .clickable(remember { MutableInteractionSource() }, null) { haptic.performHapticFeedback(HapticFeedbackType.LongPress); onCheckedChange(!checked) }
    ) {
        Box(Modifier.offset(x = thumbOffset).align(Alignment.CenterStart).size(20.dp).neumorphicConvex(cornerRadius = 10.dp, elevation = 1.5.dp))
    }
}
