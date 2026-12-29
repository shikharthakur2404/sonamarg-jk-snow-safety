package com.shikharthakur2404.sonamarg.jksafety.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFF24584A),
    onPrimary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFFD5E9DF),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFF0A2019),
    secondary = androidx.compose.ui.graphics.Color(0xFF4B626C),
    onSecondary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFFDDE8ED),
    onSecondaryContainer = androidx.compose.ui.graphics.Color(0xFF15252C),
    tertiary = androidx.compose.ui.graphics.Color(0xFF805500),
    onTertiary = androidx.compose.ui.graphics.Color(0xFFFFFFFF),
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFFFFDEA6),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFF281900),
    error = androidx.compose.ui.graphics.Color(0xFFBA1A1A),
    background = androidx.compose.ui.graphics.Color(0xFFF5F7F5),
    surface = androidx.compose.ui.graphics.Color(0xFFF5F7F5),
    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFE3E8E5),
)

private val DarkColors = darkColorScheme(
    primary = androidx.compose.ui.graphics.Color(0xFFA8D2C2),
    onPrimary = androidx.compose.ui.graphics.Color(0xFF0F372B),
    primaryContainer = androidx.compose.ui.graphics.Color(0xFF315D4D),
    onPrimaryContainer = androidx.compose.ui.graphics.Color(0xFFC5E8D9),
    secondary = androidx.compose.ui.graphics.Color(0xFFB8CCD4),
    onSecondary = androidx.compose.ui.graphics.Color(0xFF23343B),
    secondaryContainer = androidx.compose.ui.graphics.Color(0xFF3A4B52),
    onSecondaryContainer = androidx.compose.ui.graphics.Color(0xFFD4E7EF),
    tertiary = androidx.compose.ui.graphics.Color(0xFFEAC078),
    onTertiary = androidx.compose.ui.graphics.Color(0xFF432C00),
    tertiaryContainer = androidx.compose.ui.graphics.Color(0xFF614000),
    onTertiaryContainer = androidx.compose.ui.graphics.Color(0xFFFFDEA6),
)

@Composable
fun SafetyTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colors = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && darkTheme ->
            dynamicDarkColorScheme(context)
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            dynamicLightColorScheme(context)
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colors,
        content = content,
    )
}
