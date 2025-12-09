package com.example.homeworkstbc.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.ConnectivityObserver
import com.example.homeworkstbc.domain.use_case.GetPostsUseCase
import com.example.homeworkstbc.domain.use_case.GetStoriesUseCase
import com.example.homeworkstbc.domain.use_case.ObserveConnectivityUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getStoriesUseCase: GetStoriesUseCase,
    private val getPostsUseCase: GetPostsUseCase,
    private val observeConnectivityUseCase: ObserveConnectivityUseCase
) :
    BaseViewModel<HomeState, HomeSideEffect>(
        HomeState()
    ) {

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadStories -> loadStories()
            is HomeEvent.LoadPosts -> loadPosts()
            is HomeEvent.ObserveConnectivity -> observeConnectivity()
        }
    }

    private fun observeConnectivity() {
        viewModelScope.launch {
            observeConnectivityUseCase.invoke().collect { status ->
                if (status == ConnectivityObserver.Status.Available) {
                    loadPosts()
                    loadStories()
                }
            }
        }
    }

    private fun loadPosts() {
        viewModelScope.launch {
            getPostsUseCase.invoke().collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        updateState { it.copy(loader = false) }
                        emitSideEffect(HomeSideEffect.ShowError(resource.message))
                    }

                    is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> {
                        updateState { it.copy(loader = false) }
                        emitSideEffect(HomeSideEffect.SuccessPost(resource.data.map { it.toPresentation() }))
                    }
                }
            }
        }
    }

    private fun loadStories() {
        viewModelScope.launch {
            getStoriesUseCase.invoke().collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        updateState { it.copy(loader = false) }
                        emitSideEffect(HomeSideEffect.ShowError(resource.message))
                    }

                    is Resource.Loader -> updateState { it.copy(loader = resource.isLoading) }
                    is Resource.Success -> {
                        updateState { it.copy(loader = false) }
                        emitSideEffect(HomeSideEffect.SuccessStory(resource.data.map { it.toPresentation() }))
                    }
                }
            }
        }
    }

}