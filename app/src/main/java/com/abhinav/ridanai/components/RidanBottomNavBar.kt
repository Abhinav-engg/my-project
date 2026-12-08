package com.abhinav.ridanai.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.abhinav.ridanai.theme.RidanDimensions

@Composable
fun RidanBottomNavBar(
    primaryText: String,
    onPrimaryClick: () -> Unit,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    primaryEnabled: Boolean = true,
    showArrow: Boolean = true,
    primaryLeadingContent: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBackClick != null) {
            RidanBackButton(onClick = onBackClick)
            Spacer(modifier = Modifier.width(RidanDimensions.Space16))
        }
        RidanPrimaryButton(
            text = primaryText,
            onClick = onPrimaryClick,
            enabled = primaryEnabled,
            showArrow = showArrow,
            leadingContent = primaryLeadingContent,
            modifier = Modifier.weight(1f)
        )
    }
}
