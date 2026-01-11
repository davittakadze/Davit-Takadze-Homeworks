package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable


@Serializable
data class RegisterResponseDto(
    val id: Int,
    val token: String
)