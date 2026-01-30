package com.example.homeworkstbc.presentation.screen.feed.mapper

import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.presentation.screen.feed.model.Story

fun GetStory.toPresentation() = Story(
    id = id,
    title = title,
    cover = cover
)