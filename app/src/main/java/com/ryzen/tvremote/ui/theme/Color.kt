
package com.ryzen.tvremote.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Premium navy and electric-blue brand palette.

val BrandDarkScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF4D9FFF),
    onPrimary = Color(0xFF001D36),
    primaryContainer = Color(0xFF174C80),
    onPrimaryContainer = Color(0xFFD4E8FF),
    inversePrimary = Color(0xFF0063A9),
    secondary = Color(0xFFB5C9E2),
    onSecondary = Color(0xFF203449),
    secondaryContainer = Color(0xFF304860),
    onSecondaryContainer = Color(0xFFD5E7FF),
    tertiary = Color(0xFF80DEEA),
    onTertiary = Color(0xFF00363D),
    tertiaryContainer = Color(0xFF004F58),
    onTertiaryContainer = Color(0xFFB5F2FA),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF5C1A1C),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF080F1B),
    onBackground = Color(0xFFE5EEFA),
    surface = Color(0xFF0B1422),
    onSurface = Color(0xFFE5EEFA),
    surfaceVariant = Color(0xFF27384D),
    onSurfaceVariant = Color(0xFFB7C7DB),
    outline = Color(0xFF71869F),
    outlineVariant = Color(0xFF293B51),
    inverseSurface = Color(0xFFE5EEFA),
    inverseOnSurface = Color(0xFF172333),
    surfaceDim = Color(0xFF080F1B),
    surfaceBright = Color(0xFF26364A),
    surfaceContainerLowest = Color(0xFF060B13),
    surfaceContainerLow = Color(0xFF0E1929),
    surfaceContainer = Color(0xFF122035),
    surfaceContainerHigh = Color(0xFF192941),
    surfaceContainerHighest = Color(0xFF22344D)
)

val BrandLightScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF1267D6),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCEAFF),
    onPrimaryContainer = Color(0xFF003366),
    inversePrimary = Color(0xFF8DBBFF),
    secondary = Color(0xFF52647A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8EEF6),
    onSecondaryContainer = Color(0xFF1C2B40),
    tertiary = Color(0xFF087E8B),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFD0F2F4),
    onTertiaryContainer = Color(0xFF004F58),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    background = Color(0xFFFFFFFF),
    onBackground = Color(0xFF172235),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF172235),
    surfaceVariant = Color(0xFFF0F3F7),
    onSurfaceVariant = Color(0xFF526176),
    outline = Color(0xFF8996A8),
    outlineVariant = Color(0xFFD9E0E9),
    inverseSurface = Color(0xFF253247),
    inverseOnSurface = Color(0xFFF3F6FA),
    surfaceDim = Color(0xFFE6EBF2),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFAFBFD),
    surfaceContainer = Color(0xFFF3F5F8),
    surfaceContainerHigh = Color(0xFFEBEFF4),
    surfaceContainerHighest = Color(0xFFE1E7EF)
)
fun ColorScheme.asPureBlack(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceDim = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color(0xFF080D15),
    surfaceContainer = Color(0xFF0D1522),
    surfaceContainerHigh = Color(0xFF141F30),
    surfaceContainerHighest = Color(0xFF1C2A3D)
)

data class StatusColors(
    val success: Color,
    val onSuccess: Color,
    val warning: Color
)

val DarkStatusColors = StatusColors(
    success = Color(0xFF63E6A5),
    onSuccess = Color(0xFF003820),
    warning = Color(0xFFFFCC70)
)

val LightStatusColors = StatusColors(
    success = Color(0xFF218653),
    onSuccess = Color(0xFFFFFFFF),
    warning = Color(0xFF8A5A00)
)

val LocalStatusColors = staticCompositionLocalOf { DarkStatusColors }
