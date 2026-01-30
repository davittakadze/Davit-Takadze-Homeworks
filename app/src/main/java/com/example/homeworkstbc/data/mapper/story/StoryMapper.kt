package com.example.homeworkstbc.data.mapper.story

import com.example.homeworkstbc.data.remote.model.StoryDto
import com.example.homeworkstbc.domain.model.GetStory

fun StoryDto.toDomain() = GetStory(
    id = id,
    title = title,
    cover = cover
)