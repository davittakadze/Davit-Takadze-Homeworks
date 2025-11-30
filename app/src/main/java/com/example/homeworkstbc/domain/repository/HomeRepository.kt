package com.example.homeworkstbc.domain.repository


import androidx.paging.PagingData
import com.example.homeworkstbc.domain.model.GetUsers
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun getUsersPagingStream(): Flow<PagingData<GetUsers.GetUser>>
}