package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import com.abhinav.ridanai.theme.RidanColors
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RidanSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null
) {
    val span = valueRange.endInclusive - valueRange.start
    if (span <= 0f) return

    val safeValue = value.coerceIn(valueRange.start, valueRange.endInclusive)
    val safeSteps = steps.coerceAtLeast(0)

    Slider(
        value = safeValue,
        onValueChange = onValueChange,
        onValueChangeFinished = onValueChangeFinished,
        valueRange = valueRange,
        steps = safeSteps,
        modifier = modifier.fillMaxWidth(),
        thumb = {
            Box(
                modifier = Modifier
                    .size(RidanDimensions.SliderThumbSize)
                    .shadow(
                        elevation = RidanDimensions.ElevationCard,
                        shape = RidanShapeTokens.Pill,
                        ambientColor = RidanTheme.colors.shadowTint,
                        spotColor = RidanTheme.colors.shadowTint
                    )
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanTheme.colors.ink)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = RidanColors.White,
                        shape = RidanShapeTokens.Pill
                    )
            )
        },
        track = { sliderState ->
            val fraction = ((sliderState.value - sliderState.valueRange.start) / span).coerceIn(0f, 1f)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(RidanDimensions.SliderTrackHeight)
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanTheme.colors.progressInactive),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(RidanDimensions.SliderTrackHeight)
                        .clip(RidanShapeTokens.Pill)
                        .background(RidanTheme.colors.progressActive)
                )
            }
        }
    )
}
