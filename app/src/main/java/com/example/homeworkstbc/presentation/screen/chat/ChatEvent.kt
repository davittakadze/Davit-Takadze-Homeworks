package com.example.homeworkstbc.presentation.screen.chat

sealed class ChatEvent {
    data class OnSearchQueryChange(val newQuery: String) : ChatEvent()
    data object GetChats : ChatEvent()
}