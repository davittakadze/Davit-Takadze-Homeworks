package com.example.homeworkstbc.data.repository.post

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.mapper.base.asResource
import com.example.homeworkstbc.data.mapper.post.toDomain
import com.example.homeworkstbc.data.remote.api_service.PostApiService
import com.example.homeworkstbc.data.remote.model.PostDto
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.repository.post.PostRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class PostRepositoryImpl @Inject constructor(
    private val postApiService: PostApiService,
    private val handleResponse: HandleResponse
) : PostRepository {
    override fun getPosts(): Flow<Resource<List<GetPost>>> {
        return handleResponse.safeApiCall {
            postApiService.getPosts()
        }.asResource { it.map(PostDto::toDomain) }
    }
}