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

private val DhiTekhneDarkColorScheme = darkColorScheme(
    primary = CyanPrimaryDark,
    onPrimary = OnCyanPrimaryDark,
    primaryContainer = CyanContainerDark,
    onPrimaryContainer = OnCyanContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = OnAmberSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = OnAmberContainerDark,
    tertiary = EmeraldTertiaryDark,
    onTertiary = OnEmeraldTertiaryDark,
    tertiaryContainer = EmeraldContainerDark,
    onTertiaryContainer = OnEmeraldContainerDark,
    background = MidnightBackground,
    onBackground = SlateTextPrimary,
    surface = MidnightSurface,
    onSurface = SlateTextPrimary,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = SlateTextSecondary,
    surfaceContainerLowest = MidnightBackground,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = MidnightSurfaceVariant,
    surfaceContainerHigh = MidnightSurfaceElevated,
    outline = MidnightOutline,
    outlineVariant = MidnightOutlineVariant,
    error = RoseErrorDark,
    onError = OnRoseErrorDark,
    errorContainer = RoseErrorContainerDark,
    onErrorContainer = OnRoseErrorContainerDark
)

private val DhiTekhneLightColorScheme = lightColorScheme(
    primary = CyanPrimaryLight,
    onPrimary = OnCyanPrimaryLight,
    primaryContainer = CyanContainerLight,
    onPrimaryContainer = OnCyanContainerLight,
    secondary = AmberSecondaryLight,
    onSecondary = OnAmberSecondaryLight,
    secondaryContainer = AmberContainerLight,
    onSecondaryContainer = OnAmberContainerLight,
    tertiary = EmeraldTertiaryLight,
    onTertiary = OnEmeraldTertiaryLight,
    tertiaryContainer = EmeraldContainerLight,
    onTertiaryContainer = OnEmeraldContainerLight,
    background = LabBackgroundLight,
    onBackground = InkTextPrimary,
    surface = LabSurfaceLight,
    onSurface = InkTextPrimary,
    surfaceVariant = LabSurfaceVariantLight,
    onSurfaceVariant = InkTextSecondary,
    surfaceContainerLowest = LabSurfaceLight,
    surfaceContainerLow = LabBackgroundLight,
    surfaceContainer = LabSurfaceVariantLight,
    surfaceContainerHigh = LabSurfaceVariantLight,
    outline = LabOutlineLight,
    outlineVariant = LabOutlineVariantLight,
    error = RoseErrorLight,
    onError = OnRoseErrorLight,
    errorContainer = RoseErrorContainerLight,
    onErrorContainer = OnRoseErrorContainerLight
)

val DhiTekhneShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

private val DhiTekhneEyeComfortColorScheme = lightColorScheme(
    primary = Color(0xFF2F6B4F), onPrimary = Color(0xFFFFF8E7),
    primaryContainer = Color(0xFFDCE8D4), onPrimaryContainer = Color(0xFF24382B),
    secondary = Color(0xFF7A5518), onSecondary = Color(0xFFFFF8E7),
    secondaryContainer = Color(0xFFEADFC4), onSecondaryContainer = Color(0xFF3A3428),
    tertiary = Color(0xFF24563F), onTertiary = Color(0xFFFFF8E7),
    tertiaryContainer = Color(0xFFDCE8D4), onTertiaryContainer = Color(0xFF24382B),
    error = Color(0xFF8C1D18), onError = Color(0xFFFFF8E7),
    errorContainer = Color(0xFFF2D8C9), onErrorContainer = Color(0xFF4A1710),
    inverseSurface = Color(0xFF3A3428), inverseOnSurface = Color(0xFFF5ECD7),
    inversePrimary = Color(0xFFB7D3C0), scrim = Color(0xFF3A3428),
    background = Color(0xFFF5ECD7), onBackground = Color(0xFF3A3428),
    surface = Color(0xFFFBF3DF), onSurface = Color(0xFF3A3428),
    surfaceVariant = Color(0xFFEADFC4), onSurfaceVariant = Color(0xFF5C5546),
    surfaceContainerLowest = Color(0xFFFBF3DF), surfaceContainerLow = Color(0xFFF5ECD7),
    surfaceContainer = Color(0xFFEFE3C8), surfaceContainerHigh = Color(0xFFEADFC4),
    outline = Color(0xFF7A6F55), outlineVariant = Color(0xFFB8A888)
)

@Composable
fun DhiTekhneTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    eyeComfort: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        eyeComfort -> DhiTekhneEyeComfortColorScheme
        darkTheme -> DhiTekhneDarkColorScheme
        else -> DhiTekhneLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = DhiTekhneShapes,
        content = content
    )
}
