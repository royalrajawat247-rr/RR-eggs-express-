package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val RREggColorScheme =
  lightColorScheme(
    primary = TrustGreen,
    onPrimary = PureWhite,
    primaryContainer = TrustGreenContainer,
    onPrimaryContainer = CharcoalText,
    secondary = GoldenAmber,
    onSecondary = CharcoalText,
    secondaryContainer = GoldenContainer,
    onSecondaryContainer = CharcoalText,
    background = CreamBackground,
    onBackground = CharcoalText,
    surface = PureWhite,
    onSurface = CharcoalText,
  )

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = RREggColorScheme,
    typography = Typography,
    content = content,
  )
}
