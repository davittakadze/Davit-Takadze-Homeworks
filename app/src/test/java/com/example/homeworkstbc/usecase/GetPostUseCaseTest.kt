package com.example.homeworkstbc.usecase

import app.cash.turbine.test
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.repository.post.PostRepository
import com.example.homeworkstbc.domain.usecase.GetPostUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetPostUseCaseTest {
    private val postRepository: PostRepository = mockk()

    private val getPostUseCase = GetPostUseCase(postRepository)

    @Test
    fun `invoke SHOULD call repository and return success`() = runTest {
        // Given
        val mockPosts = listOf(
            GetPost(
                id = 3,
                avatar = null,
                postDate = 1706601600000,
                firstName = "Saba",
                lastName = "Chalatashvili",
                images = listOf(
                    "https://pohcdn.com/sites/default/files/styles/paragraph__live_banner__lb_image__1880bp/public/live_banner/batumi-1.jpg",
                    "https://www.georgianholidays.com/storage/vc7se5NyjkI0mV4JhDdsAcfVZFPeQ68McYMUlmPw.jpeg",
                    "https://eurasia.travel/wp-content/uploads/2025/04/1.-Gudauri-ski-resort-Georgia.jpg"
                ),
                commentsCount = 1,
                likesCount = 3,
                postDesc = null,
                canComment = false,
                canPostPhoto = true
            )
        )

        coEvery { postRepository.getPosts() } returns flow {
            emit(Resource.Success(mockPosts))
        }

        // When
        val resultFlow = getPostUseCase.invoke()

        // Then
        resultFlow.test {
            val emission = awaitItem()

            assertTrue(emission is Resource.Success)

            val data = (emission as Resource.Success).data
            assertEquals(1, data.size)
            assertEquals("Saba", data[0].firstName)

            awaitComplete()
        }

        coVerify(exactly = 1) { postRepository.getPosts() }
    }

    @Test
    fun `invoke SHOULD return error when repository fails`() = runTest {
        // Given
        val errorMessage = "Network Error"

        coEvery { postRepository.getPosts() } returns flow {
            emit(Resource.Error(errorMessage))
        }

        // When
        val resultFlow = getPostUseCase()

        // Then
        resultFlow.test {
            val emission = awaitItem()

            assertTrue(emission is Resource.Error)

            val message = (emission as Resource.Error).message
            assertEquals(errorMessage, message)

            awaitComplete()
        }

        coVerify(exactly = 1) { postRepository.getPosts() }
    }
}