package com.example.homeworkstbc.usecase

import app.cash.turbine.test
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.repository.story.StoryRepository
import com.example.homeworkstbc.domain.usecase.GetStoryUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetStoryUseCaseTest {
    private val storyRepository: StoryRepository = mockk()
    private val getStoryUseCase = GetStoryUseCase(storyRepository)

    @Test
    fun `invoke SHOULD call repository and return success`() = runTest {
        // Given
        val mockStories = listOf(
            GetStory(id = 1, title = "Test Story", cover = "url_to_cover")
        )

        coEvery { storyRepository.getStories() } returns flow {
            emit(Resource.Success(mockStories))
        }

        // When
        val resultFlow = getStoryUseCase.invoke()

        // Then
        resultFlow.test {
            val emission = awaitItem()

            assertTrue(emission is Resource.Success)

            val data = (emission as Resource.Success).data
            assertEquals(1, data.size)
            assertEquals("Test Story", data[0].title)

            awaitComplete()
        }

        coVerify(exactly = 1) { storyRepository.getStories() }
    }

    @Test
    fun `invoke SHOULD return error when repository fails`() = runTest {
        // Given
        val errorMessage = "Failed to load stories"

        coEvery { storyRepository.getStories() } returns flow {
            emit(Resource.Error(errorMessage))
        }

        // When
        val resultFlow = getStoryUseCase()

        // Then
        resultFlow.test {
            val emission = awaitItem()

            assertTrue(emission is Resource.Error)

            val message = (emission as Resource.Error).message
            assertEquals(errorMessage, message)

            awaitComplete()
        }

        coVerify(exactly = 1) { storyRepository.getStories() }
    }
}