package com.example.homeworkstbc.presentation.screen.sign_up

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.data.auth.dto.AuthRequestDto
import com.example.homeworkstbc.data.common.Resource
import com.example.homeworkstbc.data.repository.RegisterRepository
import com.example.homeworkstbc.presentation.screen.log_in.LoginSideEffect
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(private val repository: RegisterRepository) : ViewModel() {

    private val _sideEffect = MutableSharedFlow<RegisterSideEffect>()
    val sideEffect: SharedFlow<RegisterSideEffect> = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    fun onEvent(event: RegisterEvent) {
        when(event) {
            is RegisterEvent.RegisterUser -> registerUser(event.email, event.password, event.repeatPassword)
        }
    }

    private fun registerUser(email: String, password: String, repeatPassword: String) {

        if (email.isBlank() || password.isBlank() || repeatPassword.isBlank()) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError("Fill fields"))
            }
            return
        }

        if (password != repeatPassword) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError("Repeated password is not same"))
            }
            return
        }

        if (password.length < 6) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError("Password should contain at least 6 characters"))
            }
            return
        }

        val isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()

        if (!isValid) {
            viewModelScope.launch {
                _sideEffect.emit(RegisterSideEffect.ShowError("Enter correct Email"))
            }
            return
        }


        viewModelScope.launch {
            val request = AuthRequestDto(email = email, password = password)

            repository.registerUser(request).collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _state.update { it.copy(loader = false) }
                        _sideEffect.emit(RegisterSideEffect.ShowError(resource.message))
                    }
                    is Resource.Loader -> _state.update { it.copy(loader = true) }
                    is Resource.Success -> {
                        _state.update { it.copy(loader = false) }

                        _sideEffect.emit(RegisterSideEffect.NavigateToLogin)
                    }
                }
            }
        }
    }
}