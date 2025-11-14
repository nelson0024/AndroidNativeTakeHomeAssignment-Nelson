package com.crypto.exchange.androidnativetakehomeassignment.common.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.crypto.exchange.androidnativetakehomeassignment.core.theme.CdcTheme

/**
 * Primary button component following CDC design system
 * 
 * @param text The text to display on the button
 * @param onClick Callback when button is clicked
 * @param modifier Modifier for the button
 * @param enabled Whether the button is enabled
 */
@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val backgroundColor = when {
        !enabled -> CdcTheme.color.backgroundButtonPrimaryDefault.copy(alpha = 0.5f)
        isPressed -> CdcTheme.color.backgroundButtonPrimaryPressed
        else -> CdcTheme.color.backgroundButtonPrimaryDefault
    }
    
    Button(
        onClick = onClick,
        modifier = modifier.defaultMinSize(minHeight = 48.dp),
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = CdcTheme.color.commonWhite,
            disabledContainerColor = backgroundColor,
            disabledContentColor = CdcTheme.color.commonWhite.copy(alpha = 0.5f),
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp),
        interactionSource = interactionSource,
    ) {
        Text(
            text = text,
            style = CdcTheme.typography.bodyEmphasis,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1A1A1A)
@Composable
private fun PrimaryButtonPreview() {
    CdcTheme {
        PrimaryButton(
            text = "Primary Button",
            onClick = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF1A1A1A)
@Composable
private fun PrimaryButtonDisabledPreview() {
    CdcTheme {
        PrimaryButton(
            text = "Disabled Button",
            onClick = {},
            enabled = false,
        )
    }
}

