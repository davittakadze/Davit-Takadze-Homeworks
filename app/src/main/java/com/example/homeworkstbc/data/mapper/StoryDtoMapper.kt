package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.remote.model.StoryDto
import com.example.homeworkstbc.domain.model.GetStory

fun StoryDto.toDomain() : GetStory {
    val id = listOf(title, cover).hashCode()

    return GetStory(
        id = id.toLong(),
        title = title,
        cover = cover
    )
}