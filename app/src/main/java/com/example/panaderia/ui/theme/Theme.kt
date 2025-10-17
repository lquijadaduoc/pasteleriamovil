package com.example.panaderia.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val PanaderiaColorScheme = lightColorScheme(
    primary = Chocolate,
    onPrimary = CremaPastel,
    secondary = RosaSuave,
    onSecondary = MarronOscuro,
    tertiary = DoradoSuave,
    onTertiary = MarronOscuro,
    background = CremaPastel,
    onBackground = MarronOscuro,
    surface = CremaPastel,
    onSurface = MarronOscuro,
    surfaceVariant = RosaSuave,
    onSurfaceVariant = MarronOscuro,
    outline = Chocolate,
    error = Chocolate
)

@Composable
fun PanaderiaTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = PanaderiaColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            @Suppress("DEPRECATION")
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PanaderiaTypography,
        content = content
    )
}