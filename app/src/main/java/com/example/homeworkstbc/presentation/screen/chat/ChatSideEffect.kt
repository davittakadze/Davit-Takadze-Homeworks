package com.example.homeworkstbc.presentation.screen.chat

sealed class ChatSideEffect {
    data class ShowError(val message: String) : ChatSideEffect()
}
