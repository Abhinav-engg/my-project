package com.abhinav.ridanai.screens.setup

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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

@Composable
fun CustomReasonSheet(
    draft: String,
    canSave: Boolean,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit
) {
    RidanBottomSheet(
        title = stringResource(R.string.custom_reason_sheet_title),
        onDismissRequest = onDismiss
    ) {
        RidanTextField(
            value = draft,
            onValueChange = onDraftChange,
            placeholder = stringResource(R.string.custom_reason_sheet_placeholder),
            singleLine = false,
            maxLength = OnboardingDefaults.CustomReasonMaxLength,
            helperText = stringResource(R.string.custom_reason_sheet_helper),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (canSave) onSave()
                }
            )
        )

        Spacer(modifier = Modifier.height(RidanDimensions.Space16))

        RidanPrimaryButton(
            text = stringResource(R.string.custom_reason_sheet_save),
            onClick = onSave,
            enabled = canSave,
            showArrow = false
        )
    }
}
