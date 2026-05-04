package com.sixthsense.ept.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Dark scheme – premium glossy look
private val DarkColorScheme = darkColorScheme(
    primary              = DeepPurple400,
    onPrimary            = White,
    primaryContainer     = DeepPurple800,
    onPrimaryContainer   = DeepPurple100,
    secondary            = Teal400,
    onSecondary          = Black,
    secondaryContainer   = Color(0xFF0D3D3A),
    onSecondaryContainer = Teal100,
    tertiary             = ElectricBlue500,
    onTertiary           = White,
    tertiaryContainer    = ElectricBlue700,
    onTertiaryContainer  = ElectricBlue100,
    error                = Red500,
    onError              = White,
    errorContainer       = Color(0xFF4A0000),
    onErrorContainer     = Red100,
    background           = DeepPurple950,
    onBackground         = Gray100,
    surface              = SurfaceElevated,
    onSurface            = Gray100,
    surfaceVariant       = DeepPurple800,
    onSurfaceVariant     = Gray400,
    outline              = DeepPurple400,
    outlineVariant       = DeepPurple700,
    inverseSurface       = Gray100,
    inverseOnSurface     = Gray900,
    inversePrimary       = DeepPurple700,
    scrim                = Black,
)

// Light scheme
private val LightColorScheme = lightColorScheme(
    primary              = DeepPurple600,
    onPrimary            = White,
    primaryContainer     = DeepPurple50,
    onPrimaryContainer   = DeepPurple700,
    secondary            = Teal500,
    onSecondary          = White,
    secondaryContainer   = Teal100,
    onSecondaryContainer = Color(0xFF0D5C57),
    tertiary             = ElectricBlue,
    onTertiary           = White,
    tertiaryContainer    = ElectricBlue100,
    onTertiaryContainer  = ElectricBlue700,
    error                = Red500,
    onError              = White,
    errorContainer       = Red100,
    onErrorContainer     = Red700,
    background           = Gray50,
    onBackground         = Gray900,
    surface              = White,
    onSurface            = Gray900,
    surfaceVariant       = DeepPurple50,
    onSurfaceVariant     = Gray600,
    outline              = Gray400,
    outlineVariant       = Gray200,
)

@Composable
fun EPTTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}
