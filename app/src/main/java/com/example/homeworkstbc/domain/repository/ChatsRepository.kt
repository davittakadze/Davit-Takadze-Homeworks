package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetChat
import kotlinx.coroutines.flow.Flow

interface ChatsRepository {
    suspend fun getChats(): Flow<Resource<List<GetChat>>>
}