package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.UserApiService
import com.example.homeworkstbc.data.auth.model.UserListResponseDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.common.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class HomeRepository @Inject constructor(private val apiService: UserApiService) {

    fun loadUsers(): Flow<Resource<UserListResponseDto>>  {
        val result = safeApiCall {
            apiService.getUsers(page = 1)
        }

        return result
    }
}
