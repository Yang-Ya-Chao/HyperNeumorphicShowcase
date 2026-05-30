package com.example.neumorphic.showcase.designsystem.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    skin: AppSkin = AppSkin.NEUMORPHISM,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (darkTheme) dynamicDarkColorScheme(LocalContext.current) else dynamicLightColorScheme(LocalContext.current)
    } else {
        if (darkTheme) darkColorScheme(primary = MiBlue80, secondary = MiGreen80) else lightColorScheme(primary = MiBlue40, secondary = MiGreen40)
    }
    val hyperColors = if (darkTheme) DarkHyperColors else LightHyperColors
    val glassTokens = glassTokensFor(darkTheme)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalHyperColors provides hyperColors,
        LocalGlassTokens provides glassTokens,
        LocalAppSkin provides skin,
    ) {
        if (skin == AppSkin.GLASS) {
            Box(modifier = Modifier.fillMaxSize()) {
                GlassMeshBackground(glassTokens)
                MaterialTheme(colorScheme = colorScheme, typography = AppTypography, content = { content() })
            }
        } else {
            MaterialTheme(colorScheme = colorScheme, typography = AppTypography, content = content)
        }
    }
}
