package com.example.neumorphic.showcase.designsystem.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.neumorphic.showcase.designsystem.theme.neumorphic3D

@Composable
fun HyperOSDialog(
    title: String, message: String, confirmText: String, cancelText: String,
    onConfirm: () -> Unit, onCancel: () -> Unit,
) {
    Dialog(onDismissRequest = onCancel, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Box(Modifier.width(320.dp).wrapContentHeight().neumorphic3D(cornerRadius = 24.dp, elevation = 8.dp, isOverlay = true)) {
            Column(Modifier.padding(top = 32.dp, bottom = 24.dp, start = 24.dp, end = 24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(title, fontSize = 20.sp, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                Spacer(Modifier.height(16.dp))
                Text(message, fontSize = 15.sp, lineHeight = 22.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                Spacer(Modifier.height(32.dp))
                Row(Modifier.width(272.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    NeumorphicButton(cancelText, onCancel, isPrimary = false, modifier = Modifier.weight(1f))
                    NeumorphicButton(confirmText, onConfirm, isPrimary = true, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
