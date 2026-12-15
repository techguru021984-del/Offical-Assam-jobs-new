package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Comfortable Warm Paper Light Theme (Eye-Comfort, no harsh glare)
private val ComfortLightColorScheme =
  lightColorScheme(
    primary = RoyalBlue900, // #1E3A8A Deep Royal Blue
    onPrimary = Color.White,
    primaryContainer = RoyalBlue100, // #DBEAFE
    onPrimaryContainer = RoyalBlue900,
    secondary = AccentOrange, // #F97316
    onSecondary = Color.White,
    secondaryContainer = AccentOrangeLight,
    onSecondaryContainer = Color(0xFF9A3412),
    tertiary = RoyalBlue700,
    background = Color(0xFFF8FAFC), // Soft warm off-white #F8FAFC
    onBackground = Color(0xFF1E293B), // Dark slate #1E293B
    surface = Color(0xFFFAF9F6), // Warm off-white / cream paper card #FAF9F6
    onSurface = Color(0xFF1E293B), // Dark slate text #1E293B
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF334155), // Charcoal body text #334155
    outline = Color(0xFFE2E8F0) // Subtle border
  )

// Comfortable Dark Navy-Slate Theme (Soft on eyes, no pitch black)
private val ComfortDarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF93C5FD), // Bright ice blue
    onPrimary = Color(0xFF0F172A),
    primaryContainer = RoyalBlue800,
    onPrimaryContainer = Color.White,
    secondary = AccentOrange, // #F97316
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF7C2D12),
    onSecondaryContainer = Color(0xFFFFEDD5),
    tertiary = Color(0xFF38BDF8),
    background = Color(0xFF0F172A), // Soft dark navy-slate #0F172A
    onBackground = Color(0xFFF1F5F9), // Crisp light gray text #F1F5F9
    surface = Color(0xFF1E293B), // Elevated slate cards #1E293B
    onSurface = Color(0xFFF1F5F9), // Crisp light gray text #F1F5F9
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFCBD5E1), // Light slate body text #CBD5E1
    outline = Color(0xFF334155) // Slate card border
  )

@Composable
fun OfficialAssamJobsTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) ComfortDarkColorScheme else ComfortLightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}
