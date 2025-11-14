package com.crypto.exchange.androidnativetakehomeassignment.core.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Core color definitions for the CDC theme
 */
data class CdcColor(
    // Background colors
    val backgroundApp: Color = ColorPalette.grey900,
    val backgroundSurfacePrimary: Color = ColorPalette.grey700,
    val backgroundSurfaceSecondary: Color = ColorPalette.grey800,

    // Button colors
    val backgroundButtonPrimaryDefault: Color = ColorPalette.blue400,
    val backgroundButtonPrimaryPressed: Color = ColorPalette.blue300,
    val backgroundButtonSecondaryDefault: Color = ColorPalette.blue400A20,
    val backgroundButtonSecondaryPressed: Color = ColorPalette.blue400A10,

    // Border colors
    val borderSurfaceDefault: Color = ColorPalette.whiteA10,
    val borderStatusActive: Color = ColorPalette.blue400,

    // Content colors
    val contentPrimary: Color = ColorPalette.white,
    val contentSecondary: Color = ColorPalette.grey300,
    val contentTertiary: Color = ColorPalette.grey400,
    val contentActive: Color = ColorPalette.blue400,
    val contentDanger: Color = ColorPalette.red500,
    val contentSuccess: Color = ColorPalette.green500,
    val contentWarning: Color = ColorPalette.yellow500,

    // Status colors
    val backgroundStatusActive: Color = ColorPalette.blue600,
    val backgroundStatusDanger: Color = ColorPalette.red700,
    val backgroundStatusSuccess: Color = ColorPalette.green700,

    // Common colors
    val commonWhite: Color = ColorPalette.white,
    val commonDark: Color = ColorPalette.grey900,
)

val LocalColor = staticCompositionLocalOf { CdcColor() }

