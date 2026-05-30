package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun NeumorphicChip(
    label: String,
    selected: Boolean = false,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val colors = LocalHyperColors.current
    val bg = when {
        selected -> colors.primary.copy(alpha = 0.12f)
        else -> Color.Transparent
    }
    val textColor = if (selected) colors.primary else colors.textSecondary

    Row(
        modifier = modifier
            .then(if (selected) Modifier.neumorphicConvex(cornerRadius = 16.dp, elevation = 3.dp) else Modifier)
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .neumorphicTap(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) { leadingIcon(); Spacer(Modifier.width(6.dp)) }
        Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = textColor)
    }
}

@Composable
fun NeumorphicChipGroup(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(8.dp),
) {
    Row(modifier = modifier, horizontalArrangement = horizontalArrangement) {
        options.forEachIndexed { i, label ->
            NeumorphicChip(label = label, selected = i == selectedIndex, onClick = { onSelect(i) })
        }
    }
}
