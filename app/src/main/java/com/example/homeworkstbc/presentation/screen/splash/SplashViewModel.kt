package com.example.homeworkstbc.presentation.screen.splash

import android.util.Log
import androidx.compose.ui.geometry.isEmpty
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.usecase.datastore.GetTokenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val getTokenUseCase: GetTokenUseCase) :
    ViewModel() {

    private val _sideEffect by lazy { Channel<SplashSideEffect>() }
    val sideEffect: Flow<SplashSideEffect> by lazy { _sideEffect.receiveAsFlow() }

    init {
        readSession()
    }

    private fun readSession() {
        viewModelScope.launch {
            val token = getTokenUseCase().first()
            Log.d("taya", "token: $token")
            if (token.isEmpty()) {
                _sideEffect.send(SplashSideEffect.NavigateToStart)
            } else {
                _sideEffect.send(SplashSideEffect.NavigateToHome)
            }
        }
    }
}