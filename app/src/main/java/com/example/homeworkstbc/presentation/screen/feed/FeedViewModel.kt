package com.example.homeworkstbc.presentation.screen.feed

import android.util.Log
import androidx.activity.result.launch
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.GetPost
import com.example.homeworkstbc.domain.model.GetStory
import com.example.homeworkstbc.domain.usecase.GetPostUseCase
import com.example.homeworkstbc.domain.usecase.GetStoryUseCase
import com.example.homeworkstbc.presentation.SnackBarController
import com.example.homeworkstbc.presentation.SnackbarEvent
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.feed.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FeedViewModel @Inject constructor(
    private val getStoryUseCase: GetStoryUseCase,
    private val getPostsUseCase: GetPostUseCase,
) : BaseViewModel<FeedState, FeedEvent, FeedSideEffect>(FeedState()) {


    override fun onEvent(event: FeedEvent) {
        when (event) {
            FeedEvent.LoadStories -> loadStories()
            FeedEvent.LoadPosts -> loadPosts()
        }
    }

    private fun loadPosts() {
        handleResponse(
            apiCall = { getPostsUseCase.invoke() },
            onSuccess = { response ->
                updateState {
                    it.copy(
                        posts = response.map(GetPost::toPresentation),
                        loader = false
                    )
                }
            },
            onError = { errorMessage ->
                updateState { it.copy(loader = false) }

                viewModelScope.launch {
                    SnackBarController.sendEvent(
                        SnackbarEvent(message = errorMessage)
                    )
                }
            },
            onLoading = {
                updateState { it.copy(loader = true) }
            }
        )
    }


    private fun loadStories() {
        handleResponse(
            apiCall = { getStoryUseCase.invoke() },
            onSuccess = { stories ->
                updateState {
                    it.copy(
                        stories = stories.map(GetStory::toPresentation),
                        loader = false
                    )
                }
            },
            onError = { errorMessage ->
                updateState { it.copy(loader = false) }

                viewModelScope.launch {
                    SnackBarController.sendEvent(
                        SnackbarEvent(message = errorMessage)
                    )
                }
            },
            onLoading = {
                updateState { it.copy(loader = true) }
            }
        )
    }

}