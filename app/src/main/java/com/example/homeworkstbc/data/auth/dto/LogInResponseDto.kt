package com.example.homeworkstbc.data.auth.dto

import kotlinx.serialization.Serializable

@Serializable
data class LogInResponseDto(
    val token: String
)