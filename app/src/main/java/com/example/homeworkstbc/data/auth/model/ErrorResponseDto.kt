package com.example.homeworkstbc.data.auth.model

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponseDto(
    val error: String
)