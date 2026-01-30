package com.example.homeworkstbc.viewmodel

import app.cash.turbine.test
import com.example.homeworkstbc.common.BaseUnitTest
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.usecase.GetPostUseCase
import com.example.homeworkstbc.domain.usecase.GetStoryUseCase
import com.example.homeworkstbc.presentation.screen.feed.FeedEvent
import com.example.homeworkstbc.presentation.screen.feed.FeedViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test

@ExperimentalCoroutinesApi
class FeedViewModelTest : BaseUnitTest() {
    private lateinit var getStoryUseCase: GetStoryUseCase
    private lateinit var getPostsUseCase: GetPostUseCase
    private lateinit var viewModel: FeedViewModel

    override fun setUp() {
        super.setUp()

        getStoryUseCase = mockk()
        getPostsUseCase = mockk()
        viewModel = FeedViewModel(getStoryUseCase, getPostsUseCase)
    }

    @Test
    fun `loadStories SUCCESS - state should be updated with stories and loader false`() = runTest {
        // Given
        val stories = listOf(
            GetStory(
                id = 1,
                title = "Story 1",
                cover = "https://i.ibb.co/gbzpxcw6/Ushgulis-Limrie-large.png"
            )
        )
        coEvery { getStoryUseCase.invoke() } returns flow {
            emit(Resource.Loading(true))
            emit(Resource.Success(stories))
        }

        // When
        viewModel.onEvent(FeedEvent.LoadStories)

        // Then
        viewModel.state.test {
            skipItems(1)

            var state = awaitItem()
            Assert.assertTrue(state.loader)

            state = awaitItem()
            Assert.assertFalse(state.loader)
            Assert.assertEquals(1, state.stories.size)
            Assert.assertEquals("Story 1", state.stories[0].title)
        }
    }

    @Test
    fun `loadStories ERROR - state should have loader false and error message sent`() = runTest {
        // Given
        val errorMessage = "Network Error"
        coEvery { getStoryUseCase.invoke() } returns flow {
            emit(Resource.Loading(true))
            emit(Resource.Error(errorMessage))
        }

        // When
        viewModel.onEvent(FeedEvent.LoadStories)

        // Then
        viewModel.state.test {
            skipItems(1)

            var state = awaitItem()
            Assert.assertTrue(state.loader)

            state = awaitItem()
            Assert.assertFalse(state.loader)
            Assert.assertTrue(state.stories.isEmpty())
        }
    }

    @Test
    fun `loadPosts SUCCESS - state should be updated with posts and loader false`() = runTest {
        // Given
        val posts = listOf(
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

        coEvery { getPostsUseCase.invoke() } returns flow {
            emit(Resource.Loading(true))
            emit(Resource.Success(posts))
        }

        // When
        viewModel.onEvent(FeedEvent.LoadPosts)

        // Then
        viewModel.state.test {
            skipItems(1)

            var state = awaitItem()
            Assert.assertTrue(state.loader)

            state = awaitItem()
            Assert.assertFalse(state.loader)

            Assert.assertEquals(1, state.posts.size)
            Assert.assertEquals(3, state.posts[0].id)
            Assert.assertEquals("Saba", state.posts[0].firstName)
            Assert.assertEquals(null, state.posts[0].postDesc)
            Assert.assertEquals(3, state.posts[0].images.size)
            Assert.assertEquals(false, state.posts[0].canComment)
        }
    }

    @Test
    fun `loadPosts ERROR - state should have loader false`() = runTest {
        // Given
        val errorMessage = "Network Error for posts"
        coEvery { getPostsUseCase.invoke() } returns flow {
            emit(Resource.Loading(true))
            emit(Resource.Error(errorMessage))
        }

        // When
        viewModel.onEvent(FeedEvent.LoadPosts)

        // Then
        viewModel.state.test {
            skipItems(1)

            var state = awaitItem()
            Assert.assertTrue(state.loader)

            state = awaitItem()
            Assert.assertFalse(state.loader)
            Assert.assertTrue(state.posts.isEmpty())
        }
    }
}