package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DataForgeDarkColorScheme = darkColorScheme(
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

private val DataForgeLightColorScheme = lightColorScheme(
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

val DataForgeShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DataForgeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DataForgeDarkColorScheme else DataForgeLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = DataForgeShapes,
        content = content
    )
}
