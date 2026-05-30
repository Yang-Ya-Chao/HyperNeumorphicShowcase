package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.token.neumorphicTap

@Composable
fun NeumorphicListItem(
    headline: String,
    modifier: Modifier = Modifier,
    supporting: String? = null,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    val colors = LocalHyperColors.current
    Row(
        modifier = modifier.fillMaxWidth()
            .then(if (onClick != null) Modifier.neumorphicTap(onClick = onClick) else Modifier)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leading != null) { leading(); Spacer(Modifier.width(14.dp)) }
        Column(Modifier.weight(1f)) {
            Text(headline, fontSize = 16.sp, fontWeight = FontWeight.Medium, color = colors.textPrimary)
            if (supporting != null) { Spacer(Modifier.height(2.dp)); Text(supporting, fontSize = 13.sp, color = colors.textSecondary) }
        }
        if (trailing != null) { Spacer(Modifier.width(12.dp)); trailing() }
    }
}
