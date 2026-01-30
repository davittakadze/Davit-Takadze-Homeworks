package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.post.PostRepository
import javax.inject.Inject

class GetPostUseCase @Inject constructor(private val postRepository: PostRepository) {
    operator fun invoke() = postRepository.getPosts()
}