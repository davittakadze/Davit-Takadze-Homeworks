package com.example.homeworkstbc.presentation.screen.feed

sealed class FeedEvent {
    data object LoadStories : FeedEvent()
    data object LoadPosts : FeedEvent()
}