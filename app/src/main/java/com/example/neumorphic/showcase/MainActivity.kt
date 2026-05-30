package com.example.neumorphic.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.neumorphic.showcase.designsystem.theme.AppSkin
import com.example.neumorphic.showcase.designsystem.theme.AppTheme
import com.example.neumorphic.showcase.ui.ShowcaseScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var skin by remember { mutableStateOf(AppSkin.NEUMORPHISM) }
            AppTheme(skin = skin) {
                ShowcaseScreen(
                    currentSkin = skin,
                    onToggleSkin = { skin = if (skin == AppSkin.NEUMORPHISM) AppSkin.GLASS else AppSkin.NEUMORPHISM }
                )
            }
        }
    }
}
