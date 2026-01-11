package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponseDto(
    val error: String
)