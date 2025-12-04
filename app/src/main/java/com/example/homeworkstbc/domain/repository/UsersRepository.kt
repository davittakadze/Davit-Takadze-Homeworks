package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.model.GetUser
import kotlinx.coroutines.flow.Flow

interface UsersRepository {
    fun getUsers(): Flow<Resource<List<GetUser>>>
}