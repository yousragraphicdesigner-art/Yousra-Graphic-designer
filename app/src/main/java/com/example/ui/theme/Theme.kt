package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val BrandColorScheme = darkColorScheme(
    primary = BrandNeonCyan,
    onPrimary = BrandDeepNight,
    primaryContainer = Color(0xFF3E1C6B),
    onPrimaryContainer = BrandNeonCyan,
    secondary = BrandNeonMagenta,
    onSecondary = BrandDeepNight,
    secondaryContainer = Color(0xFF4A155E),
    onSecondaryContainer = BrandNeonCyan,
    tertiary = BrandGoldYellow,
    onTertiary = BrandDeepNight,
    tertiaryContainer = Color(0xFF4B3000),
    onTertiaryContainer = BrandGoldYellow,
    background = BrandPurpleBg,
    onBackground = Color.White,
    surface = BrandPurpleSurface,
    onSurface = Color.White,
    surfaceVariant = BrandPurpleCardHigh,
    onSurfaceVariant = BrandNeonCyan,
    surfaceContainerLow = BrandPurpleCard,
    surfaceContainer = BrandPurpleCardHigh,
    surfaceContainerHigh = Color(0xFF401F6B),
    outline = BrandNeonCyan.copy(alpha = 0.55f),
    outlineVariant = BrandNeonCyan.copy(alpha = 0.45f),
    error = ErrorRed,
)

val StudioShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun YousraStudioTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = BrandColorScheme,
        typography = MersalTypography,
        shapes = StudioShapes,
    ) {
        CompositionLocalProvider(LocalContentColor provides Color.White) {
            content()
        }
    }
}
