package com.example.homeworkstbc.data.auth.dto

import com.example.homeworkstbc.presentation.screen.home.user.UserDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserListResponseDto(
    val page: Int,
    val total: Int,
    val data: List<UserDto>,
    @SerialName("total_pages")
    val totalPages: Int,
    @SerialName("per_page")
    val perPage: Int
)