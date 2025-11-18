package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.UserApiService
import com.example.homeworkstbc.data.auth.model.UserListResponseDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.common.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class HomeRepository(private val apiService: UserApiService) {

    fun loadUsers(): Flow<Resource<UserListResponseDto>> = flow {
        emit(Resource.Loader(isLoading = true))

        val result = safeApiCall {
            apiService.getUsers(page = 1)
        }
        emit(result)

    }.flowOn(Dispatchers.IO)
}
