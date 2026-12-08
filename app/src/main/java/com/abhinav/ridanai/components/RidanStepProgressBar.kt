package com.abhinav.ridanai.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

private const val SegmentTransitionMillis = 240

@Composable
fun RidanStepProgressBar(
    totalSteps: Int,
    currentStep: Int,
    modifier: Modifier = Modifier
) {
    if (totalSteps <= 0) return

    val activeSteps = currentStep.coerceIn(0, totalSteps)

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(RidanDimensions.ProgressSegmentSpacing)
    ) {
        for (index in 1..totalSteps) {
            val isActive = index <= activeSteps
            val segmentColor by animateColorAsState(
                targetValue = if (isActive) {
                    RidanTheme.colors.progressActive
                } else {
                    RidanTheme.colors.progressInactive
                },
                animationSpec = tween(durationMillis = SegmentTransitionMillis),
                label = index.toString()
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(RidanDimensions.ProgressSegmentHeight)
                    .clip(RidanShapeTokens.ProgressSegment)
                    .background(segmentColor)
            )
        }
    }
}
