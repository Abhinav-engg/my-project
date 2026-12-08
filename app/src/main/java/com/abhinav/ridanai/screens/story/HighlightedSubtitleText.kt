package com.abhinav.ridanai.screens.story

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import com.abhinav.ridanai.theme.RidanTheme

@Composable
fun HighlightedSubtitleText(
    fullText: String,
    highlightedPart: String,
    modifier: Modifier = Modifier,
    style: TextStyle = RidanTheme.textStyles.BodyLarge
) {
    val startIndex = if (highlightedPart.isNotEmpty()) {
        fullText.indexOf(highlightedPart)
    } else {
        -1
    }

    val annotatedText = buildAnnotatedString {
        append(fullText)
        if (startIndex >= 0) {
            addStyle(
                style = SpanStyle(
                    color = RidanTheme.colors.ink,
                    fontWeight = FontWeight.SemiBold
                ),
                start = startIndex,
                end = startIndex + highlightedPart.length
            )
        }
    }

    Text(
        text = annotatedText,
        style = style,
        color = RidanTheme.colors.inkSecondary,
        modifier = modifier
    )
}
