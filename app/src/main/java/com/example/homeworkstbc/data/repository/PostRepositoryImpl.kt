package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.asResource
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.remote.apiService.PostApiService
import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.PostRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class PostRepositoryImpl @Inject constructor(
    private val apiService: PostApiService,
    private val handleResponse: HandleResponse
) : PostRepository {
    override fun getPosts(): Flow<Resource<List<GetPost>>> {
        val result = handleResponse.safeApiCall {
            apiService.getPosts()
        }.asResource {
            postDtoLst -> postDtoLst.map { it.toDomain() }
        }
        return result
    }

}