package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors =
  lightColorScheme(
    primary = RoyalBlue,
    onPrimary = Color.White,
    primaryContainer = SoftBlueTint,
    onPrimaryContainer = DeepNavyBlue,
    secondary = VibrantBlue,
    onSecondary = Color.White,
    secondaryContainer = SoftAmberTint,
    onSecondaryContainer = SlateInk,
    tertiary = DeepAmber,
    onTertiary = Color.White,
    background = CoolGrayBg,
    onBackground = SlateInk,
    surface = CardWhite,
    onSurface = SlateInk,
    surfaceVariant = SoftSurfaceGray,
    onSurfaceVariant = MutedSlate,
    outline = DividerSlate,
    error = DiscountRed,
    onError = Color.White,
    errorContainer = SoftRedTint,
    onErrorContainer = DiscountRed,
  )

private val DarkColors =
  darkColorScheme(
    primary = Color(0xFF60A5FA),
    onPrimary = DeepNavyBlue,
    primaryContainer = RoyalBlue,
    onPrimaryContainer = Color.White,
    secondary = WarmAmber,
    onSecondary = SlateInk,
    background = Color(0xFF0B1220),
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF131D31),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF334155),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
  )

val HomeServiceShapes =
  Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp),
  )

@Composable
fun HomeServiceTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColors else LightColors
  MaterialTheme(
    colorScheme = colorScheme,
    typography = HomeServiceTypography,
    shapes = HomeServiceShapes,
    content = content,
  )
}
