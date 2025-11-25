package com.example.homeworkstbc.data.auth.dto

import kotlinx.serialization.Serializable


@Serializable
data class RegisterResponseDto(
    val id: Int,
    val token: String
)