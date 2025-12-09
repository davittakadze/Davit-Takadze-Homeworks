package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.presentation.screen.home.post.PostModel
import com.example.homeworkstbc.presentation.screen.home.story.StoryModel

sealed class HomeSideEffect {
    data class SuccessStory(val data: List<StoryModel>) : HomeSideEffect()
    data class SuccessPost(val data: List<PostModel>) : HomeSideEffect()
    data class ShowError(val message: String) : HomeSideEffect()
}