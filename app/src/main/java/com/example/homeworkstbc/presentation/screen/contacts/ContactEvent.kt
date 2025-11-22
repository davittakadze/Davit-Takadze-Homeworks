package com.example.homeworkstbc.presentation.screen.contacts

sealed class ContactEvent {
    data object FetchChatList : ContactEvent()
    data class FilterList(val owner: String) : ContactEvent()
}