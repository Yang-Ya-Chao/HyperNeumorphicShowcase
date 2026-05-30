package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConcave

@Composable
fun NeumorphicInputField(
    value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier,
    placeholder: String = "", leadingIcon: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null, isFocused: Boolean = false,
) {
    val colors = LocalHyperColors.current
    Box(
        modifier = modifier.height(56.dp).fillMaxWidth()
            .neumorphicConcave(cornerRadius = 16.dp, elevation = 2.dp)
            .then(if (isFocused) Modifier.border(1.dp, colors.primary, RoundedCornerShape(16.dp)) else Modifier)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (leadingIcon != null) leadingIcon()
            BasicTextField(value, onValueChange, Modifier.weight(1f), textStyle = LocalTextStyle.current.copy(color = colors.textPrimary, fontSize = 16.sp),
                decorationBox = { inner -> if (value.isEmpty()) Text(placeholder, color = colors.textSecondary, fontSize = 16.sp); inner() })
            if (trailingContent != null) trailingContent()
        }
    }
}
