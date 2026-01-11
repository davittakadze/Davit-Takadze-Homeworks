package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
data class LogInResponseDto(
    val token: String
)