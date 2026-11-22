package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SekbudLightColorScheme = lightColorScheme(
    primary = BrandRed,
    onPrimary = Color.White,
    primaryContainer = BrandRedSoft,
    onPrimaryContainer = BrandRedDark,
    secondary = InkHeading,
    onSecondary = Color.White,
    secondaryContainer = SidebarSurface,
    onSecondaryContainer = BodyInk,
    background = CreamBackground,
    onBackground = BodyInk,
    surface = CardSurface,
    onSurface = BodyInk,
    surfaceVariant = SidebarSurface,
    onSurfaceVariant = MutedSepia,
    outline = WarmBorder,
    outlineVariant = SubtleBorder
)

private val SekbudShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(6.dp),
    large = RoundedCornerShape(10.dp)
)

@Composable
fun SekolahKajianBudayaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SekbudLightColorScheme,
        typography = SekbudTypography,
        shapes = SekbudShapes,
        content = content
    )
}
