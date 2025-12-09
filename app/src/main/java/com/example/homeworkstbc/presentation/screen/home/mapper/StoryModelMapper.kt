package com.example.homeworkstbc.presentation.screen.home.mapper

import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.presentation.screen.home.story.StoryModel

fun GetStory.toPresentation() : StoryModel {
    val id = listOf(title, cover).hashCode()

    return StoryModel(
        id = id.toLong(),
        title = title,
        cover = cover
    )
}