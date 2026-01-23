package com.example.homeworkstbc.data.mapper.chat

import com.example.homeworkstbc.data.remote.model.ChatDto
import com.example.homeworkstbc.domain.model.GetChat

fun ChatDto.toDomain() = GetChat(
    id = id,
    image = image,
    owner = owner,
    lastMessage = lastMessage,
    lastActive = lastActive,
    unreadMessages = unreadMessages,
    isTyping = isTyping,
    lastMessageType = lastMessageType
)
