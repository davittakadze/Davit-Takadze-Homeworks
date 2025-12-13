package com.example.homeworkstbc.data.source.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class IngredientDto(
    @SerialName("quantity")
    val quantity: String?, // მაგ: "1 1/2"
    @SerialName("unit")
    val unit: String?,     // მაგ: "cups"
    @SerialName("description")
    val description: String // მაგ: "flour"
)