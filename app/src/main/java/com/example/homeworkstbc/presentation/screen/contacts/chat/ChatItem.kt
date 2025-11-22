package com.example.homeworkstbc.presentation.screen.contacts.chat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ChatItem(
    val id: Int,
    val image: String?,
    val owner: String,
    @SerialName("last_message")
    val lastMessage: String,
    @SerialName("last_active")
    val lastActive: String,
    @SerialName("unread_messages")
    val unreadMessages: Long,
    @SerialName("is_typing")
    val isTyping: Boolean,
    @SerialName("laste_message_type")
    val lasteMessageType: String,
)