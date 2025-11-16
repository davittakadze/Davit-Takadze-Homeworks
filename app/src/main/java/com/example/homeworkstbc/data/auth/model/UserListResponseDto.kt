package com.example.homeworkstbc.data.auth.model

import kotlinx.serialization.Serializable

@Serializable
data class UserListResponseDto(
    val page: Int,
    val total: Int,
    val data: List<UserDto>
)