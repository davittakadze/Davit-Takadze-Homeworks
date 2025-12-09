package com.example.homeworkstbc.domain.use_case

import com.example.homeworkstbc.domain.repository.StoryRepository
import javax.inject.Inject

class GetStoriesUseCase @Inject constructor(private val storyRepository: StoryRepository) {
    operator fun invoke() = storyRepository.getStories()
}