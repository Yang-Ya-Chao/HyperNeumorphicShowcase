package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.neumorphic.showcase.designsystem.theme.LocalHyperColors
import com.example.neumorphic.showcase.designsystem.theme.neumorphicConvex

@Composable
fun NeumorphicBottomSheet(
    visible: Boolean, onDismiss: () -> Unit,
    title: String = "",
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!visible) return
    val colors = LocalHyperColors.current

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Column(
                modifier = Modifier.fillMaxWidth().neumorphicConvex(cornerRadius = 24.dp, elevation = 6.dp, isOverlay = true).padding(24.dp)
            ) {
                Box(Modifier.align(Alignment.CenterHorizontally).width(36.dp).height(4.dp).clip(RoundedCornerShape(2.dp)).background(colors.textTertiary))
                Spacer(Modifier.height(16.dp))
                if (title.isNotEmpty()) { Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = colors.textPrimary); Spacer(Modifier.height(16.dp)) }
                content()
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
