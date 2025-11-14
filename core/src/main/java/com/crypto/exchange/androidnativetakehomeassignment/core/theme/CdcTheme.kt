package com.crypto.exchange.androidnativetakehomeassignment.core.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun CdcTheme(
    typography: CdcTypography = CdcTheme.typography,
    colors: CdcColor = CdcTheme.color,
    content: @Composable () -> Unit
) {
    val darkColorScheme = darkColorScheme(
        primary = colors.backgroundApp,
        onPrimary = colors.contentPrimary,
        primaryContainer = colors.backgroundSurfacePrimary,
        onPrimaryContainer = colors.contentPrimary,
        secondary = colors.backgroundSurfaceSecondary,
        onSecondary = colors.contentSecondary,
        background = colors.backgroundApp,
        surface = colors.backgroundApp,
    )
    
    CompositionLocalProvider(
        LocalTypography provides typography,
        LocalColor provides colors,
    ) {
        MaterialTheme(
            colorScheme = darkColorScheme,
            typography = Typography(),
            content = {
                Box(modifier = Modifier.semantics { testTagsAsResourceId = true }) {
                    content()
                }
            }
        )
    }
}

object CdcTheme {
    val color: CdcColor
        @Composable
        @ReadOnlyComposable
        get() = LocalColor.current

    val typography: CdcTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current
}

