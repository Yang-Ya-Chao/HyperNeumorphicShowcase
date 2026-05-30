package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

@Composable
fun NeumorphicRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    label: String = "",
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    val haptic = LocalHapticFeedback.current
    val innerColor by animateColorAsState(
        if (selected) colors.primary else colors.primary.copy(alpha = 0f),
        tween(200, easing = FastOutSlowInEasing), label = "rb"
    )
    Row(modifier = modifier.clickable(remember { MutableInteractionSource() }, null) {
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        onClick()
    }, verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(22.dp)
                .then(if (selected) Modifier.neumorphicConcave(cornerRadius = 11.dp, elevation = 2.dp)
                else Modifier.neumorphicConvex(cornerRadius = 11.dp, elevation = 2.dp)),
            contentAlignment = Alignment.Center
        ) {
            Box(Modifier.size(10.dp).clip(CircleShape).background(innerColor))
        }
        if (label.isNotEmpty()) { Spacer(Modifier.width(10.dp)); Text(label, fontSize = 15.sp, color = colors.textPrimary) }
    }
}

@Composable
fun NeumorphicRadioGroup(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        options.forEachIndexed { i, label ->
            NeumorphicRadioButton(selected = i == selectedIndex, onClick = { onSelect(i) }, label = label)
        }
    }
}
