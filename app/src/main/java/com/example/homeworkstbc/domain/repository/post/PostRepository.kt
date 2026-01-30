package com.example.homeworkstbc.domain.repository.post

import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetPost
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    fun getPosts() : Flow<Resource<List<GetPost>>>
}