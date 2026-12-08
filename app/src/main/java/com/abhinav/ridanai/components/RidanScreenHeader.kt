package com.abhinav.ridanai.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanScreenHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = RidanTheme.textStyles.Headline,
            color = RidanTheme.colors.ink
        )
        Spacer(modifier = Modifier.height(RidanDimensions.Space16))
        Text(
            text = subtitle,
            style = RidanTheme.textStyles.BodyLarge,
            color = RidanTheme.colors.inkSecondary
        )
    }
}
