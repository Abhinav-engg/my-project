package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.abhinav.ridanai.R
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RidanBottomSheet(
    title: String,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val closeLabel = stringResource(R.string.cd_close)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = RidanShapeTokens.SheetTop,
        containerColor = RidanTheme.colors.sheetSurface,
        scrimColor = RidanTheme.colors.sheetScrim,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(top = RidanDimensions.Space16, bottom = RidanDimensions.Space8)
                    .size(
                        width = RidanDimensions.SheetHandleWidth,
                        height = RidanDimensions.SheetHandleHeight
                    )
                    .clip(RidanShapeTokens.Pill)
                    .background(RidanTheme.colors.sheetHandle)
            )
        },
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(
                    start = RidanDimensions.ScreenHorizontalPadding,
                    end = RidanDimensions.ScreenHorizontalPadding,
                    bottom = RidanDimensions.ScreenBottomPadding
                )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = RidanTheme.textStyles.SheetTitle,
                    color = RidanTheme.colors.ink,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(RidanDimensions.SheetCloseButtonSize)
                        .clip(RidanShapeTokens.Pill)
                        .background(RidanTheme.colors.pillNeutralSurface)
                        .semantics {
                            contentDescription = closeLabel
                        }
                        .clickable(
                            role = Role.Button,
                            onClick = onDismissRequest
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    RidanCloseIcon(color = RidanTheme.colors.ink)
                }
            }

            Spacer(modifier = Modifier.height(RidanDimensions.Space16))

            content()
        }
    }
}
