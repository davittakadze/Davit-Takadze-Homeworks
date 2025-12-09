package com.example.homeworkstbc.domain.model

data class GetPost(
    val id: String,
    val avatar: String,
    val postDate: Long,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String
)