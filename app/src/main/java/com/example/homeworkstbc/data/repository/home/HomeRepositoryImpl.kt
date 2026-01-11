package com.example.homeworkstbc.data.repository.home

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.homeworkstbc.data.paging.UserPagingSource
import com.example.homeworkstbc.data.remote.apiService.UserApiService
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.domain.model.GetUsers
import com.example.homeworkstbc.domain.repository.home.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val apiService: UserApiService
) : HomeRepository {
    override fun getUsersPagingStream(): Flow<PagingData<GetUsers.GetUser>> {
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                UserPagingSource(apiService)
            }
        ).flow.map { pagingData ->
            pagingData.map { userModelDto ->
                userModelDto.toDomain()
            }
        }
    }
}