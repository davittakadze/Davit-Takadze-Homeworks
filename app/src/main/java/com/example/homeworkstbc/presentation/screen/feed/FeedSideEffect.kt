package com.example.homeworkstbc.presentation.screen.feed

sealed class FeedSideEffect {
    data class ShowError(val message: String) : FeedSideEffect()
}