package com.example.homeworkstbc.presentation.screen.login

import android.util.Log
import android.util.Patterns.EMAIL_ADDRESS
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.homeworkstbc.domain.usecase.log_in.LogInUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmailValidatorUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmptyFieldsValidator
import com.example.homeworkstbc.domain.usecase.validator.PasswordValidatorUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.common.StringEnum
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val emailValidatorUseCase: EmailValidatorUseCase,
    private val passwordValidatorUseCase: PasswordValidatorUseCase,
    private val logInUseCase: LogInUseCase,
    private val emptyFieldsValidator: EmptyFieldsValidator
) : BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(
    initialState = LoginState()
) {
    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> {
                updateState { it.copy(email = event.value) }
            }
            is LoginEvent.PasswordChanged -> {
                updateState { it.copy(password = event.value) }
            }
            is LoginEvent.LoginClicked -> {
                checkLogin()
            }
        }
    }

    private fun checkLogin() {
        val currentEmail = state.value.email
        val currentPassword = state.value.password

        val isEmailValid = emailValidatorUseCase.invoke(currentEmail)
        val isPasswordValid = passwordValidatorUseCase.invoke(currentPassword)
        val emptyFieldsValidator = emptyFieldsValidator.invoke(currentEmail, currentPassword)

        when {
            emptyFieldsValidator -> {
                emitSideEffect(LoginSideEffect.ShowSnackbar(StringEnum.EMPTY_FIELDS))
                return
            }
            !isEmailValid -> {
                emitSideEffect(LoginSideEffect.ShowSnackbar(StringEnum.INCORRECT_EMAIL))
                return
            }
            !isPasswordValid -> {
                emitSideEffect(LoginSideEffect.ShowSnackbar(StringEnum.INCORRECT_PASSWORD))
                return
            }
        }

        handleResponse(
            apiCall = { logInUseCase.invoke(currentEmail, currentPassword) },
            onSuccess = {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(LoginSideEffect.NavigateToHome)
            },
            onError = {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(LoginSideEffect.ShowSnackbar(StringEnum.SOMETHING_WRONG))
            },
            onLoading = {
                updateState { it.copy(isLoading = it.isLoading) }
            }
        )
    }
}