package com.example.homeworkstbc.data.auth.model

import kotlinx.serialization.Serializable


@Serializable
data class RegisterResponseDto(
    val id: Int,
    val token: String
)