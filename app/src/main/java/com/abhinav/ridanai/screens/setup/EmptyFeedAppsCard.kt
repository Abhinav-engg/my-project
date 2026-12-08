package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanSecondaryButton
import com.abhinav.ridanai.components.RidanSurfaceCard
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun EmptyFeedAppsCard(
    onRequestAppClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inkColor = RidanTheme.colors.ink

    RidanSurfaceCard(
        shape = RidanShapeTokens.FeatureCard,
        contentPadding = PaddingValues(RidanDimensions.Space24),
        modifier = modifier.defaultMinSize(minHeight = RidanDimensions.EmptyStateCardMinHeight)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(RidanDimensions.EmptyStateIconSize)
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanTheme.colors.badgeButter)
                    .border(
                        width = RidanDimensions.StrokeMedium,
                        color = inkColor,
                        shape = RidanShapeTokens.Pill
                    ),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(RidanDimensions.Space24)) {
                    val strokePx = RidanDimensions.StrokeMedium.toPx()
                    val bodyWidth = size.width * 0.54f
                    val bodyHeight = size.height * 0.84f
                    val left = (size.width - bodyWidth) * 0.5f
                    val top = (size.height - bodyHeight) * 0.5f
                    val corner = CornerRadius(RidanDimensions.Space4.toPx(), RidanDimensions.Space4.toPx())
                    drawRoundRect(
                        color = inkColor,
                        topLeft = Offset(left, top),
                        size = Size(bodyWidth, bodyHeight),
                        cornerRadius = corner,
                        style = Stroke(width = strokePx)
                    )
                    drawCircle(
                        color = inkColor,
                        radius = RidanDimensions.Space2.toPx(),
                        center = Offset(size.width * 0.5f, top + bodyHeight * 0.80f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space20))

            Text(
                text = stringResource(R.string.feed_selection_empty_title),
                style = RidanTheme.textStyles.CardTitle,
                color = RidanTheme.colors.ink,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space8))

            Text(
                text = stringResource(R.string.feed_selection_empty_subtitle),
                style = RidanTheme.textStyles.BodyMedium,
                color = RidanTheme.colors.inkMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(RidanDimensions.Space24))

            RidanSecondaryButton(
                text = stringResource(R.string.feed_selection_request_app_cta),
                onClick = onRequestAppClick
            )
        }
    }
}
