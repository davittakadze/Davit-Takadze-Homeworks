package com.example.homeworkstbc.domain.repository

import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface PostRepository {
    fun getPosts() : Flow<Resource<List<GetPost>>>
}