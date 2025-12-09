package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.Serializable

@Serializable
class StoryDto(
    val title: String,
    val cover: String
)