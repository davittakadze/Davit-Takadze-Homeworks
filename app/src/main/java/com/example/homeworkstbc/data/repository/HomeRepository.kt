package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.auth.ApiService.UserApiService
import com.example.homeworkstbc.data.auth.model.UserListResponseDto
import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HomeRepository @Inject constructor(
    private val apiService: UserApiService,
    private val handleRepository: HandleResponse
) {

    fun loadUsers(): Flow<Resource<UserListResponseDto>> {
        val result = handleRepository.safeApiCall {
            apiService.getUsers(page = 1)
        }

        return result
    }
}
