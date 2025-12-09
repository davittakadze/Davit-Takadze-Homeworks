package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.remote.model.PostDto
import com.example.homeworkstbc.domain.model.GetPost
import java.util.UUID

fun PostDto.toDomain() : GetPost {
    val uniqueId: String = UUID.randomUUID().toString()

    return GetPost(
        id = uniqueId,
        avatar = avatar,
        postDate = postDate,
        firstName = firstName,
        lastName = lastName,
        images = images,
        commentsCount = commentsCount,
        likesCount = likesCount,
        postDesc = postDesc
    )
}