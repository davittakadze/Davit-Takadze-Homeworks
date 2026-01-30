package com.example.homeworkstbc.data.mapper.post

import com.example.homeworkstbc.data.remote.model.PostDto
import com.example.homeworkstbc.domain.model.GetPost

fun PostDto.toDomain() = GetPost(
    id = id,
    avatar = avatar,
    postDate = postDate,
    firstName = firstName,
    lastName = lastName,
    images = images,
    commentsCount = commentsCount,
    likesCount = likesCount,
    postDesc = postDesc,
    canComment = canComment,
    canPostPhoto = canPostPhoto
)