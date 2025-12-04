package com.example.homeworkstbc.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.ConnectivityObserver
import com.example.homeworkstbc.domain.use_case.GetUsersUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(private val getUsersUseCase: GetUsersUseCase, private val connectivityObserver: ConnectivityObserver) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(
    HomeState()
) {
    fun onEvent(event: HomeEvent) {
        when(event) {
            HomeEvent.LoadUsers -> loadUsers()
            HomeEvent.ObserveConnectivity -> observeConnectivity()
        }
    }

    private fun observeConnectivity() {
        viewModelScope.launch {
            connectivityObserver.observe().collect { status ->
                val message = when (status) {
                    ConnectivityObserver.Status.Available -> ActiveEnum.ONLINE
                    else -> ActiveEnum.OFFLINE
                }
                emitSideEffect(HomeSideEffect.ShowNetworkError(message))
            }
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            getUsersUseCase.invoke().collect { resource ->
                when(resource) {
                    is Resource.Success -> {
                        updateState { it.copy(users = resource.data.map { user -> user.toPresentation() }) }
                    }
                    is Resource.Error -> {
                        updateState { it.copy(loader = false) }
                        emitSideEffect(HomeSideEffect.ShowError(resource.message))
                    }
                    is Resource.Loader -> {
                        updateState { it.copy(loader = resource.isLoading) }
                    }
                }
            }
        }
    }
}