package com.example.homeworkstbc.presentation.screen.home.post

data class PostModel(
    val id: String,
    val avatar: String,
    val formattedDate: String,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String
)