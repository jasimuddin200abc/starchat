package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme =
  darkColorScheme(
    primary = StarGold,
    onPrimary = IndigoNight,
    primaryContainer = StarGoldContainer,
    onPrimaryContainer = StarGold,
    secondary = LavenderGlow,
    onSecondary = IndigoNight,
    secondaryContainer = LavenderContainer,
    onSecondaryContainer = LavenderGlow,
    tertiary = MintSuccess,
    onTertiary = IndigoNight,
    background = IndigoNight,
    onBackground = CloudLight,
    surface = IndigoDeep,
    onSurface = CloudLight,
    surfaceVariant = IndigoSurface,
    onSurfaceVariant = LavenderMuted,
    surfaceContainerHigh = IndigoSurfaceHigh,
  )

private val LightColorScheme =
  lightColorScheme(
    primary = IndigoDeep,
    onPrimary = CloudSurface,
    primaryContainer = LavenderContainer,
    onPrimaryContainer = LavenderGlow,
    secondary = StarGoldDeep,
    onSecondary = CloudSurface,
    secondaryContainer = CloudSurfaceVariant,
    onSecondaryContainer = IndigoDeep,
    tertiary = MintSuccessDark,
    onTertiary = CloudSurface,
    background = CloudLight,
    onBackground = InkDark,
    surface = CloudSurface,
    onSurface = InkDark,
    surfaceVariant = CloudSurfaceVariant,
    onSurfaceVariant = InkMuted,
    surfaceContainerHigh = CloudSurfaceVariant,
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
