package com.example.homeworkstbc.presentation.screen.activity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.common.Resource
import com.example.homeworkstbc.domain.use_case.notification.GetFCMTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainActivityViewModel @Inject constructor(private val getFCMTokenUseCase: GetFCMTokenUseCase) : ViewModel() {
    private val _sideEffect by lazy { Channel<MainActivitySideEffect> {  }  }
    val sideEffect: Flow<MainActivitySideEffect> by lazy { _sideEffect.receiveAsFlow() }

    fun onEvent(event: MainActivityEvent) {
        when (event) {
            MainActivityEvent.GetFCMToken -> getFCMToken()
        }
    }

    private fun getFCMToken() {
        viewModelScope.launch {
            getFCMTokenUseCase.invoke().collect { resource ->
                when (resource) {
                    is Resource.Error -> {}
                    is Resource.Loader -> {}
                    is Resource.Success -> {
                        _sideEffect.send(MainActivitySideEffect.SendToken(resource.data))
                    }
                }
            }
        }
    }
}