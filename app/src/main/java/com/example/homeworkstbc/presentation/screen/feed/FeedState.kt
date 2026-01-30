package com.example.homeworkstbc.presentation.screen.feed

import com.example.homeworkstbc.presentation.screen.feed.model.Post
import com.example.homeworkstbc.presentation.screen.feed.model.Story

data class FeedState (
    val stories: List<Story> = emptyList(),
    val posts: List<Post> = emptyList(),
    val loader: Boolean = false
)