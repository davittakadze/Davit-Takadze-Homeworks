package com.example.homeworkstbc.presentation.screen.feed.mapper

import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.presentation.screen.feed.model.Post

fun GetPost.toPresentation() = Post(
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