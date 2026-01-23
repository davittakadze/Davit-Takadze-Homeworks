package com.example.homeworkstbc.presentation.screen.chat.mapper

import com.example.homeworkstbc.domain.model.GetChat
import com.example.homeworkstbc.presentation.screen.chat.model.Chat

fun GetChat.toPresentation() = Chat (
    id = id,
    image = image,
    owner = owner,
    lastMessage = lastMessage,
    lastActive = lastActive,
    unreadMessages = unreadMessages,
    isTyping = isTyping,
    lastMessageType = lastMessageType
)