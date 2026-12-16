package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = TerracottaLight,
    onPrimary = Color(0xFF690005),
    primaryContainer = TerracottaDarkContainer,
    onPrimaryContainer = Color(0xFFFFDAD4),
    secondary = JadeLight,
    onSecondary = Color(0xFF00382E),
    secondaryContainer = JadeDarkContainer,
    onSecondaryContainer = Color(0xFFA8F2E0),
    tertiary = AmberLight,
    onTertiary = Color(0xFF472A00),
    tertiaryContainer = AmberDarkContainer,
    onTertiaryContainer = Color(0xFFFFDDB0),
    background = NightInkBackground,
    onBackground = InkLightText,
    surface = NightInkSurface,
    onSurface = InkLightText,
    surfaceVariant = NightInkContainer,
    onSurfaceVariant = InkLightMuted,
    surfaceContainerLow = NightInkSurface,
    surfaceContainer = NightInkContainer,
    surfaceContainerHigh = NightInkContainerHigh,
    outline = Color(0xFF564942),
    outlineVariant = Color(0xFF3E342E)
)

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = Color.White,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = JadeSecondary,
    onSecondary = Color.White,
    secondaryContainer = JadeContainer,
    onSecondaryContainer = OnJadeContainer,
    tertiary = AmberTertiary,
    onTertiary = Color.White,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = RicePaper,
    onBackground = InkDark,
    surface = RicePaperSurface,
    onSurface = InkDark,
    surfaceVariant = RicePaperContainer,
    onSurfaceVariant = InkMuted,
    surfaceContainerLow = RicePaperSurface,
    surfaceContainer = RicePaperContainer,
    surfaceContainerHigh = RicePaperContainerHigh,
    outline = OutlineWarm,
    outlineVariant = OutlineSubtle
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HoaNguDaiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
