package io.github.d4rthr4tz3.apviewer.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Every role is set, so no component falls back to the purple baseline of Material. The design's
 * tokens map to roles as listed in docs/product/design.md.
 */
private val ColorScheme = darkColorScheme(
    primary = ApColors.TextPrimary,
    onPrimary = ApColors.Background,
    primaryContainer = ApColors.SegmentActive,
    onPrimaryContainer = ApColors.TextPrimary,
    inversePrimary = ApColors.SegmentActive,
    secondary = ApColors.TextSecondary,
    onSecondary = ApColors.Background,
    secondaryContainer = ApColors.SegmentActive,
    onSecondaryContainer = ApColors.TextPrimary,
    tertiary = ApColors.TextSecondary,
    onTertiary = ApColors.Background,
    tertiaryContainer = ApColors.SegmentActive,
    onTertiaryContainer = ApColors.TextPrimary,
    background = ApColors.Background,
    onBackground = ApColors.TextPrimary,
    surface = ApColors.Background,
    onSurface = ApColors.TextPrimary,
    surfaceVariant = ApColors.Surface,
    onSurfaceVariant = ApColors.TextSecondary,
    // Surfaces are flat and gray: the tint would lighten raised surfaces such as sheets.
    surfaceTint = Color.Transparent,
    inverseSurface = ApColors.TextPrimary,
    inverseOnSurface = ApColors.Background,
    error = ApColors.Error,
    onError = ApColors.Background,
    errorContainer = ApColors.ErrorBorder,
    onErrorContainer = ApColors.Error,
    outline = ApColors.InputBorder,
    outlineVariant = ApColors.Divider,
    scrim = Color.Black,
    surfaceBright = ApColors.SegmentActive,
    surfaceDim = ApColors.Background,
    surfaceContainerLowest = ApColors.Background,
    surfaceContainerLow = ApColors.Surface,
    surfaceContainer = ApColors.Surface,
    surfaceContainerHigh = ApColors.Surface,
    surfaceContainerHighest = ApColors.SegmentActive,
)

/**
 * Controls use 8 dp corners, surfaces 12 dp. Dialogs, sheets and the extended button take the
 * surface radius instead of the larger Material defaults.
 */
private val ApShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(12.dp),
)

/** The app's only theme: dark neutral gray, Geist, no dynamic colors. */
@Composable
fun ApViewerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = ApTypography,
        shapes = ApShapes,
        content = content,
    )
}
