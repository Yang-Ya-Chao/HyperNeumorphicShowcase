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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun NeumorphicTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    Box(
        modifier = modifier.fillMaxWidth().neumorphicConcave(cornerRadius = 16.dp, elevation = 2.dp)
            .padding(4.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            tabs.forEachIndexed { i, label ->
                val isSel = i == selectedIndex
                Box(
                    modifier = Modifier.weight(1f)
                        .then(if (isSel) Modifier.neumorphicConvex(cornerRadius = 13.dp, elevation = 3.dp) else Modifier)
                        .clip(RoundedCornerShape(13.dp))
                        .background(if (isSel) colors.cardBackground else Color.Transparent)
                        .neumorphicTap(onClick = { onSelect(i) })
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(label, fontSize = 14.sp, fontWeight = if (isSel) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (isSel) colors.primary else colors.textSecondary)
                }
            }
        }
    }
}
