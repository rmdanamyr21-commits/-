package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme =
  darkColorScheme(
    primary = AmberPrimary,
    onPrimary = AmberOnPrimary,
    primaryContainer = AmberPrimaryContainer,
    onPrimaryContainer = Color(0xFFFDE68A),
    secondary = CyanSecondary,
    onSecondary = CyanOnSecondary,
    secondaryContainer = CyanSecondaryContainer,
    onSecondaryContainer = Color(0xFFA5F3FC),
    tertiary = CopperTertiary,
    onTertiary = Color(0xFF281000),
    tertiaryContainer = CopperTertiaryContainer,
    onTertiaryContainer = Color(0xFFFED7AA),
    background = CarbonBg,
    onBackground = Color(0xFFF1F5F9),
    surface = CarbonSurface,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = CarbonSurfaceVariant,
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = CarbonOutline,
    outlineVariant = Color(0xFF1F2937),
    error = DiagnosticRed,
    onError = Color.White,
    errorContainer = DiagnosticRedBg,
    onErrorContainer = Color(0xFFFCA5A5),
  )

private val LightColorScheme =
  lightColorScheme(
    primary = AmberLightPrimary,
    onPrimary = Color.White,
    primaryContainer = AmberLightContainer,
    onPrimaryContainer = Color(0xFF451A03),
    secondary = CyanLightSecondary,
    onSecondary = Color.White,
    secondaryContainer = CyanLightContainer,
    onSecondaryContainer = Color(0xFF083344),
    tertiary = Color(0xFFEA580C),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFEDD5),
    onTertiaryContainer = Color(0xFF431407),
    background = WorkshopBg,
    onBackground = Color(0xFF0F172A),
    surface = WorkshopSurface,
    onSurface = Color(0xFF0F172A),
    surfaceVariant = WorkshopSurfaceVariant,
    onSurfaceVariant = Color(0xFF475569),
    outline = WorkshopOutline,
    outlineVariant = Color(0xFFE2E8F0),
    error = Color(0xFFDC2626),
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF7F1D1D),
  )

val AppShapes =
  Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun AutoElectricsTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = AppShapes,
    content = content,
  )
}
