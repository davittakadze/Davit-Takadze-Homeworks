package com.example.homeworkstbc.presentation.screen.contacts

import com.example.homeworkstbc.data.ChatItem

sealed class ChatListState {
    object Loading : ChatListState()
    data class Success(val chats: List<ChatItem>) : ChatListState()
    data class Error(val message: String) : ChatListState()
    object Idle : ChatListState()
}