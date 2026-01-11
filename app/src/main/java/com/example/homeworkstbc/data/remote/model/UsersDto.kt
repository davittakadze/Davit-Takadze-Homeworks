package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UsersDto(
    val page: Int,
    val total: Int,
    val data: List<UserModelDto>,
    @SerialName("total_pages")
    val totalPages: Int,
    @SerialName("per_page")
    val perPage: Int
) {
    @Serializable
    data class UserModelDto(
        val id: Int,
        val email: String,
        @SerialName("first_name")
        val firstName: String,
        @SerialName("last_name")
        val lastName: String,
        val avatar: String
    )
}