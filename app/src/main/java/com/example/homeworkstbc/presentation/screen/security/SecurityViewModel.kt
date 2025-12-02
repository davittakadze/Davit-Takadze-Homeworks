package com.example.homeworkstbc.presentation.screen.security

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.use_case.VerifyPasscodeUseCase
import com.example.homeworkstbc.presentation.screen.security.SecurityEvent.*
import com.example.homeworkstbc.presentation.screen.security.passcode.PasscodeKey
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SecurityViewModel @Inject constructor(private val verifyPasscodeUseCase: VerifyPasscodeUseCase) : ViewModel() {
    private val _sideEffect = MutableSharedFlow<SecuritySideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    private val _state = MutableStateFlow(SecurityState())
    val state = _state.asStateFlow()

    fun onEvent(event: SecurityEvent) {
        when(event) {
            is LoadPasscodeKeys -> loadPasscodeKeys()
            is HandleKeyPress -> handleKeyPress(event.key)
        }
    }

    private fun loadPasscodeKeys() {
        val defaultKeys = listOf(
            PasscodeKey.Number(1), PasscodeKey.Number(2), PasscodeKey.Number(3),
            PasscodeKey.Number(4), PasscodeKey.Number(5), PasscodeKey.Number(6),
            PasscodeKey.Number(7), PasscodeKey.Number(8), PasscodeKey.Number(9),
            PasscodeKey.Fingerprint, PasscodeKey.Number(0), PasscodeKey.Backspace
        )
        _state.update { it.copy(passcodeKeys = defaultKeys) }
    }

    private fun handleKeyPress(key: PasscodeKey) {
        val currentPasscode = _state.value.enteredPasscode

        when (key) {
            is PasscodeKey.Number -> {
                if (currentPasscode.length < 4) {
                    val newPasscode = currentPasscode + key.value.toString()
                    _state.update {
                        it.copy(
                            enteredPasscode = newPasscode,
                            filledDotsCount = newPasscode.length
                        )
                    }

                    if (newPasscode.length == 4) {
                        verifyPasscode(newPasscode)
                    }
                }
            }
            is PasscodeKey.Backspace -> {
                if (currentPasscode.isNotEmpty()) {
                    val newPasscode = currentPasscode.dropLast(1)
                    _state.update {
                        it.copy(
                            enteredPasscode = newPasscode,
                            filledDotsCount = newPasscode.length
                        )
                    }
                }
            }
            is PasscodeKey.Fingerprint -> {}
        }
    }

    private fun verifyPasscode(passcode: String) {
        if (verifyPasscodeUseCase(passcode)) {
            viewModelScope.launch {
                _sideEffect.emit(SecuritySideEffect.Success)
            }

        } else {
            viewModelScope.launch {
                _sideEffect.emit(SecuritySideEffect.Wrong)
            }
            _state.update {
                it.copy(
                    enteredPasscode = "",
                    filledDotsCount = 0
                )
            }
        }
    }
}