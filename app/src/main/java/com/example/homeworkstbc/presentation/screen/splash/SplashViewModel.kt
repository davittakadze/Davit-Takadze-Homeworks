package com.example.homeworkstbc.presentation.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.data_store_module.SessionManager
import com.example.homeworkstbc.data.repository.SplashRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val splashRepository: SplashRepository) : ViewModel() {
    private var splashJob: Job? = null

    private val _sideEffect = MutableSharedFlow<SplashSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(SplashState())
    val state = _state.asStateFlow()

    fun onEvent(event: SplashEvent) {
        when(event) {
            SplashEvent.OnStartSplash -> onStartSplash()
            SplashEvent.OnStopSplash -> onStopSplash()
        }
    }

    private fun onStartSplash() {
        splashJob = viewModelScope.launch {
            _state.update { it.copy(loader = true) }
            delay(DELAY_SEC)

            val isAuthorized = splashRepository.isUserAuthorized()

            if (isAuthorized) {
                _sideEffect.emit(SplashSideEffect.NavigateToAcc)
                _state.update { it.copy(loader = false) }
            } else {
                _sideEffect.emit(SplashSideEffect.NavigateToLogIn)
                _state.update { it.copy(loader = false) }
            }
        }
    }

    private fun onStopSplash() {
        splashJob?.cancel()
    }

    companion object {
        const val DELAY_SEC = 2000L
    }
}