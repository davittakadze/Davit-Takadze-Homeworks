package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.PostRepository
import jakarta.inject.Inject


class GetPostsUseCase @Inject constructor(private val postRepository: PostRepository) {
    operator fun invoke() = postRepository.getPosts()
}