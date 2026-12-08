package com.abhinav.ridanai.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import com.abhinav.ridanai.R
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanShapeTokens
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RidanTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    maxLength: Int? = null,
    helperText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default
) {
    val shape = if (singleLine) {
        RidanShapeTokens.Input
    } else {
        RidanShapeTokens.MultilineInput
    }
    val minHeight = if (singleLine) {
        RidanDimensions.InputFieldHeight
    } else {
        RidanDimensions.MultilineInputMinHeight
    }
    val verticalPadding = if (singleLine) {
        RidanDimensions.Space12
    } else {
        RidanDimensions.Space16
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = minHeight)
            .clip(shape)
            .background(RidanTheme.colors.inputSurface)
            .border(
                width = RidanDimensions.BorderHairline,
                color = RidanTheme.colors.ink,
                shape = shape
            )
            .padding(
                horizontal = RidanDimensions.Space16,
                vertical = verticalPadding
            ),
        contentAlignment = if (singleLine) Alignment.CenterStart else Alignment.TopStart
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            BasicTextField(
                value = value,
                onValueChange = { updated ->
                    val filtered = if (maxLength != null && maxLength >= 0) {
                        updated.take(maxLength)
                    } else {
                        updated
                    }
                    onValueChange(filtered)
                },
                singleLine = singleLine,
                textStyle = RidanTheme.textStyles.BodyLarge.copy(color = RidanTheme.colors.ink),
                cursorBrush = SolidColor(RidanTheme.colors.ink),
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                modifier = Modifier.fillMaxWidth(),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            style = RidanTheme.textStyles.BodyLarge,
                            color = RidanTheme.colors.inkDisabled
                        )
                    }
                    innerTextField()
                }
            )

            if (!singleLine && (helperText != null || maxLength != null)) {
                Spacer(modifier = Modifier.height(RidanDimensions.Space12))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = helperText.orEmpty(),
                        style = RidanTheme.textStyles.BodySmall,
                        color = RidanTheme.colors.inkMuted
                    )
                    if (maxLength != null) {
                        Text(
                            text = stringResource(R.string.format_character_count, value.length, maxLength),
                            style = RidanTheme.textStyles.StepCounter,
                            color = RidanTheme.colors.inkMuted
                        )
                    }
                }
            }
        }
    }
}
