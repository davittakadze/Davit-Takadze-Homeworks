package com.example.homeworkstbc.domain.usecase

import com.example.homeworkstbc.domain.repository.story.StoryRepository
import jakarta.inject.Inject

class GetStoryUseCase @Inject constructor(
    private val storyRepository: StoryRepository
) {
    operator fun invoke() = storyRepository.getStories()
}