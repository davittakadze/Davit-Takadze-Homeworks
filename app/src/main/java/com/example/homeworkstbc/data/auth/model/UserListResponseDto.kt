package com.example.homeworkstbc.data.auth.model

import com.example.homeworkstbc.presentation.screen.home.user.UserDto
import kotlinx.serialization.Serializable

@Serializable
data class UserListResponseDto(
    val page: Int,
    val total: Int,
    val data: List<UserDto>
)