package com.example.homeworkstbc.domain.model

data class GetUsers(
    val page: Int,
    val total: Int,
    val data: List<GetUser>,
    val totalPages: Int,
    val perPage: Int
) {
    data class GetUser(
        val id: Int,
        val email: String,
        val firstName: String,
        val lastName: String,
        val avatar: String
    )
}