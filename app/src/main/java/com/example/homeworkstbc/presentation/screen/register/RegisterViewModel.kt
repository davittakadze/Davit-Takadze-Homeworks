package com.example.homeworkstbc.presentation.screen.register

import android.util.Patterns.EMAIL_ADDRESS
import com.example.homeworkstbc.domain.usecase.register.RegisterUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmailValidatorUseCase
import com.example.homeworkstbc.domain.usecase.validator.EmptyFieldsValidator
import com.example.homeworkstbc.domain.usecase.validator.PasswordValidatorUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.common.StringEnum
import com.example.homeworkstbc.presentation.screen.login.LoginSideEffect
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val emailValidatorUseCase: EmailValidatorUseCase,
    private val passwordValidatorUseCase: PasswordValidatorUseCase,
    private val emptyFieldsValidator: EmptyFieldsValidator
) : BaseViewModel<RegisterState, RegisterEvent, RegisterSideEffect>(
    initialState = RegisterState()
) {
    override fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.EmailChanged -> {
                updateState { it.copy(email = event.value) }
            }
            is RegisterEvent.PasswordChanged -> {
                updateState { it.copy(password = event.value) }
            }
            is RegisterEvent.NextClicked -> {
                checkRegister()
            }
        }
    }

    private fun checkRegister() {
        val currentEmail = state.value.email
        val currentPassword = state.value.password

        val isEmailValid = emailValidatorUseCase.invoke(currentEmail)
        val isPasswordValid = passwordValidatorUseCase.invoke(currentPassword)
        val emptyFieldsValidator = emptyFieldsValidator.invoke(currentEmail, currentPassword)

        when {
            emptyFieldsValidator -> {
                emitSideEffect(RegisterSideEffect.ShowSnackbar(StringEnum.EMPTY_FIELDS))
                return
            }
            !isEmailValid -> {
                emitSideEffect(RegisterSideEffect.ShowSnackbar(StringEnum.INCORRECT_EMAIL))
                return
            }
            !isPasswordValid -> {
                emitSideEffect(RegisterSideEffect.ShowSnackbar(StringEnum.INCORRECT_PASSWORD))
                return
            }
        }

        handleResponse(
            apiCall = { registerUseCase.invoke(currentEmail, currentPassword) },
            onSuccess = {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(RegisterSideEffect.NavigateToHome)
            },
            onError = {
                updateState { it.copy(isLoading = false) }
                emitSideEffect(RegisterSideEffect.ShowSnackbar(StringEnum.SOMETHING_WRONG))
            },
            onLoading = {
                updateState { it.copy(isLoading = it.isLoading) }
            }
        )

    }
}