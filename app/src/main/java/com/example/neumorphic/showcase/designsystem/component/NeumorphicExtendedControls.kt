package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun NeumorphicIconButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    selected: Boolean = false,
    size: Dp = 44.dp,
) {
    val colors = LocalHyperColors.current
    val shape = size / 2
    Box(
        modifier = modifier
            .size(size)
            .alpha(if (enabled) 1f else 0.48f)
            .then(
                if (selected) Modifier.neumorphicConcave(shape, 2.dp)
                else Modifier.neumorphicConvex(shape, 3.dp)
            )
            .clip(CircleShape)
            .background(if (selected) colors.primary.copy(alpha = 0.10f) else Color.Transparent)
            .neumorphicTap(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = if (selected) colors.primary else colors.textSecondary)
    }
}

@Composable
fun NeumorphicSegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicConcave(18.dp, 2.dp)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        options.forEachIndexed { index, option ->
            val selected = index == selectedIndex
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(38.dp)
                    .then(if (selected) Modifier.neumorphicConvex(14.dp, 3.dp) else Modifier)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (selected) colors.primary.copy(alpha = 0.10f) else Color.Transparent)
                    .neumorphicTap(onClick = { onSelect(index) }),
                contentAlignment = Alignment.Center
            ) {
                Text(option, fontSize = 13.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal, color = if (selected) colors.primary else colors.textSecondary)
            }
        }
    }
}

@Composable
fun NeumorphicSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "搜索组件",
) {
    val colors = LocalHyperColors.current
    NeumorphicInputField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        placeholder = placeholder,
        leadingIcon = { Text("搜", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = colors.textSecondary) },
        trailingContent = {
            if (query.isNotEmpty()) {
                NeumorphicIconButton(label = "×", onClick = { onQueryChange("") }, size = 32.dp)
            }
        },
        isFocused = query.isNotEmpty()
    )
}

@Composable
fun NeumorphicStepper(
    value: Int,
    onValueChange: (Int) -> Unit,
    range: IntRange,
    modifier: Modifier = Modifier,
    step: Int = 1,
    label: String? = null,
) {
    val colors = LocalHyperColors.current
    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        if (label != null) {
            Text(label, modifier = Modifier.weight(1f), color = colors.textPrimary, fontSize = 14.sp)
        }
        NeumorphicIconButton(label = "-", enabled = value > range.first, onClick = { onValueChange((value - step).coerceAtLeast(range.first)) })
        Box(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .width(72.dp)
                .height(44.dp)
                .neumorphicConcave(16.dp, 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(value.toString(), fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = colors.primary)
        }
        NeumorphicIconButton(label = "+", enabled = value < range.last, onClick = { onValueChange((value + step).coerceAtMost(range.last)) })
    }
}

@Composable
fun NeumorphicRatingBar(
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    max: Int = 5,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(max) { index ->
            val score = index + 1
            NeumorphicIconButton(label = if (score <= value) "*" else "+", selected = score <= value, onClick = { onValueChange(score) })
        }
    }
}

data class NeumorphicNavItem(val label: String, val icon: String, val badge: String? = null)

@Composable
fun NeumorphicTopAppBar(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = LocalHyperColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicConvex(24.dp, 4.dp)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        NeumorphicIconButton(label = "H", selected = true, onClick = {})
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary)
            Text(subtitle, fontSize = 12.sp, color = colors.textSecondary)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), content = actions)
    }
}

@Composable
fun NeumorphicNavigationBar(
    items: List<NeumorphicNavItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicConvex(24.dp, 4.dp)
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        items.forEachIndexed { index, item ->
            val selected = index == selectedIndex
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(58.dp)
                    .then(if (selected) Modifier.neumorphicConcave(18.dp, 2.dp) else Modifier)
                    .clip(RoundedCornerShape(18.dp))
                    .background(if (selected) colors.primary.copy(alpha = 0.08f) else Color.Transparent)
                    .neumorphicTap(onClick = { onSelect(index) }),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(item.icon, fontSize = 15.sp, color = if (selected) colors.primary else colors.textSecondary)
                Text(item.label, fontSize = 11.sp, color = if (selected) colors.primary else colors.textSecondary, maxLines = 1)
            }
        }
    }
}

@Composable
fun NeumorphicStatisticCard(
    title: String,
    value: String,
    delta: String,
    modifier: Modifier = Modifier,
    color: Color = LocalHyperColors.current.primary,
) {
    val colors = LocalHyperColors.current
    Column(
        modifier = modifier
            .height(104.dp)
            .neumorphicConvex(22.dp, 4.dp)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, fontSize = 12.sp, color = colors.textSecondary)
        Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary)
        NeumorphicBadge(text = delta, color = color)
    }
}

@Composable
fun NeumorphicErrorState(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit,
) {
    val colors = LocalHyperColors.current
    Column(modifier = modifier.padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(72.dp).neumorphicConvex(36.dp, 3.dp), contentAlignment = Alignment.Center) {
            Text("!", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = colors.error)
        }
        Spacer(Modifier.height(14.dp))
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = colors.textPrimary)
        Text(subtitle, fontSize = 13.sp, color = colors.textSecondary)
        Spacer(Modifier.height(18.dp))
        NeumorphicButton("重试", onClick = onRetry, height = 42.dp, cornerRadius = 20.dp)
    }
}

@Composable
fun NeumorphicSnackbar(
    message: String,
    actionText: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalHyperColors.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .neumorphicConvex(20.dp, 4.dp, isOverlay = true)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(message, modifier = Modifier.weight(1f), fontSize = 13.sp, color = colors.textPrimary)
        NeumorphicChip(label = actionText, selected = true, onClick = onAction)
    }
}
