package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class LingoAccents(
    val primaryDepth: Color = EmeraldPrimaryDark,
    val secondaryDepth: Color = SkySecondaryDark,
    val gold: Color = GoldTertiary,
    val goldDepth: Color = GoldDark,
    val streak: Color = StreakFlame,
    val energy: Color = EnergyBolt,
    val danger: Color = EnergyDanger,
    val cefrViolet: Color = CefrViolet,
    val cefrVioletDepth: Color = CefrVioletDark,
    val adminIndigo: Color = AdminIndigo
)

val LocalLingoAccents = staticCompositionLocalOf { LingoAccents() }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = SkySecondary,
    onSecondary = Color.White,
    secondaryContainer = SkyContainer,
    onSecondaryContainer = OnSkyContainer,
    tertiary = GoldTertiary,
    onTertiary = Color(0xFF332200),
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = OnGoldContainer,
    error = EnergyDanger,
    onError = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF34D989),
    onPrimary = Color(0xFF00391D),
    primaryContainer = Color(0xFF0B5330),
    onPrimaryContainer = Color(0xFFD8F8E7),
    secondary = Color(0xFF4CC6FF),
    onSecondary = Color(0xFF00344D),
    secondaryContainer = Color(0xFF0B4E6E),
    onSecondaryContainer = Color(0xFFD6F1FF),
    tertiary = Color(0xFFFFCE3B),
    onTertiary = Color(0xFF3D2900),
    tertiaryContainer = Color(0xFF5A3F00),
    onTertiaryContainer = Color(0xFFFFF2C2),
    error = Color(0xFFFF6B6B),
    onError = Color(0xFF490000),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline
)

val LingoShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun LingoSprintTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(LocalLingoAccents provides LingoAccents()) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = LingoShapes,
            content = content
        )
    }
}
