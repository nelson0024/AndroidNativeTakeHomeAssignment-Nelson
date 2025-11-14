package com.crypto.exchange.androidnativetakehomeassignment.data.api.response

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class HobbyResponse(
    @Json(name = "name")
    val name: String,
    @Json(name = "localisation_key")
    val localisationKey: String,
    @Json(name = "number_of_selections")
    val numberOfSelections: Int
)