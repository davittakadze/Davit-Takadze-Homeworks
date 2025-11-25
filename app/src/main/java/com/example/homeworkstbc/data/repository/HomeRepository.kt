package com.example.homeworkstbc.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.homeworkstbc.data.auth.ApiService.UserApiService
import com.example.homeworkstbc.data.auth.UserPagingSource
import com.example.homeworkstbc.presentation.screen.home.user.UserDto
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HomeRepository @Inject constructor(
    private val apiService: UserApiService
) {
    fun getUsersPagingStream(): Flow<PagingData<UserDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                UserPagingSource(apiService)
            }
        ).flow
    }
}
