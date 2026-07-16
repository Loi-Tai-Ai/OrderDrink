package com.example.orderdrink

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TealPrimary = Color(0xFF2E7D6B)
private val TealDark = Color(0xFF1B5245)
private val Background = Color(0xFFFAFAFA)
private val SurfaceColor = Color(0xFFFFFFFF)

private val OrderDrinkColors = lightColorScheme(
    primary = TealPrimary,
    onPrimary = Color.White,
    primaryContainer = TealDark,
    background = Background,
    surface = SurfaceColor,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF1A1A1A)
)

@Composable
fun OrderDrinkTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = OrderDrinkColors,
        content = content
    )
}
