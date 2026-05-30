package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun NeumorphicCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String = "",
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    val bgColor by animateColorAsState(
        if (checked) colors.primary else colors.primary.copy(alpha = 0f),
        tween(200, easing = FastOutSlowInEasing), label = "cb"
    )
    Row(modifier = modifier.neumorphicTap(onClick = { onCheckedChange(!checked) }), verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(24.dp)
                .then(if (checked) Modifier.neumorphicConcave(cornerRadius = 6.dp, elevation = 2.dp)
                else Modifier.neumorphicConvex(cornerRadius = 6.dp, elevation = 2.dp))
                .background(bgColor, RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (checked) Text("✓", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = colors.background)
        }
        if (label.isNotEmpty()) { Spacer(Modifier.width(10.dp)); Text(label, fontSize = 15.sp, color = colors.textPrimary) }
    }
}
