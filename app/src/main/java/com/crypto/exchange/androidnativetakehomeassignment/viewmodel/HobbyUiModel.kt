package com.crypto.exchange.androidnativetakehomeassignment.viewmodel

import androidx.compose.runtime.Immutable
import com.crypto.exchange.androidnativetakehomeassignment.core.model.StringResource

/**
 * UI model for displaying hobby information
 * Separates presentation concerns from data layer entities
 */
@Immutable
data class HobbyUiModel(
    val name: String,
    val displayName: StringResource,
    val numberOfSelections: StringResource
)

