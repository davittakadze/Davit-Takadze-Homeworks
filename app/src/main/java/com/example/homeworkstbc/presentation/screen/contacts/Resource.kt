package com.example.homeworkstbc.presentation.screen.contacts

import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatItem

sealed class Resource {
    object Loading : Resource()
    data class Success(val chats: List<ChatItem>) : Resource()
    data class Error(val message: String) : Resource()
    object Idle : Resource()
}