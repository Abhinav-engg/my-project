package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import com.abhinav.ridanai.R
import com.abhinav.ridanai.components.RidanBottomSheet
import com.abhinav.ridanai.components.RidanPrimaryButton
import com.abhinav.ridanai.components.RidanTextField
import com.abhinav.ridanai.state.OnboardingDefaults
import com.abhinav.ridanai.theme.RidanDimensions
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun RequestAppSheet(
    appName: String,
    canSubmit: Boolean,
    onAppNameChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onDismiss: () -> Unit
) {
    RidanBottomSheet(
        title = stringResource(R.string.feed_request_sheet_title),
        onDismissRequest = onDismiss
    ) {
        RidanTextField(
            value = appName,
            onValueChange = onAppNameChange,
            placeholder = stringResource(R.string.feed_request_sheet_placeholder),
            singleLine = true,
            maxLength = OnboardingDefaults.RequestedAppNameMaxLength,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (canSubmit) onSubmit()
                }
            )
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space12))

        Text(
            text = stringResource(R.string.feed_request_sheet_note),
            style = RidanTheme.textStyles.BodySmall,
            color = RidanTheme.colors.inkSubtle
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space20))

        RidanPrimaryButton(
            text = stringResource(R.string.feed_request_sheet_submit),
            onClick = onSubmit,
            enabled = canSubmit,
            showArrow = false
        )
    }
}
