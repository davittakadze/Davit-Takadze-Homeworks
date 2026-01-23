package com.example.homeworkstbc.presentation.screen.chat

import com.example.homeworkstbc.presentation.screen.chat.model.Chat

data class ChatState(
    val chats: List<Chat> = emptyList(),
    val filteredChats: List<Chat> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false
)