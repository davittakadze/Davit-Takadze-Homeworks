package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
class PostDto(
    val avatar: String,
    val postDate: Long,
    val firstName: String,
    val lastName: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val postDesc: String
)