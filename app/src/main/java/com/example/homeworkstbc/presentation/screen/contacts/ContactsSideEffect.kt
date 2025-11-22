package com.example.homeworkstbc.presentation.screen.contacts

import com.example.homeworkstbc.presentation.screen.contacts.chat.ChatItem

sealed class ContactsSideEffect {
    data class Success(val list: List<ChatItem>) : ContactsSideEffect()
    data class Error(val errorMessage: String) : ContactsSideEffect()
    data class FilterList(val list: List<ChatItem>) : ContactsSideEffect()
}