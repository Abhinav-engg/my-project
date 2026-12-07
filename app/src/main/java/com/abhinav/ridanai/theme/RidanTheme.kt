package com.abhinav.ridanai.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

object RidanTheme {
    val colors: RidanExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalRidanColors.current

    val dimensions: RidanDimensions
        get() = RidanDimensions

    val shapes: RidanShapeTokens
        get() = RidanShapeTokens

    val textStyles: RidanTextStyles
        get() = RidanTextStyles
}

@Composable
fun RidanTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val extendedColors = if (darkTheme) RidanDarkExtendedColors else RidanLightExtendedColors
    val colorScheme = if (darkTheme) RidanDarkColorScheme else RidanLightColorScheme

    CompositionLocalProvider(LocalRidanColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = RidanTypography,
            shapes = RidanShapes,
            content = content
        )
    }
}
