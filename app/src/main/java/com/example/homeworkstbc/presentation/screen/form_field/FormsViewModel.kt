package com.example.homeworkstbc.presentation.screen.form_field

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.GetFormField
import com.example.homeworkstbc.domain.usecase.GetFormUseCase
import com.example.homeworkstbc.presentation.SnackBarController
import com.example.homeworkstbc.presentation.SnackbarEvent
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.form_field.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FormsViewModel @Inject constructor(private val getFormUseCase: GetFormUseCase) :
    BaseViewModel<FormsState, FormsEvent, FormsSideEffect>(FormsState()) {

    override fun onEvent(event: FormsEvent) {
        when (event) {
            is FormsEvent.GetForm -> getForm()
            is FormsEvent.OnValueChange -> onValueChange(event.fieldId, event.newValue)
            FormsEvent.OnRegisterClick -> onRegisterClick()
        }
    }

    private fun onValueChange(fieldId: Int, newValue: String) {
        updateState { state ->
            state.copy(
                userAnswers = state.userAnswers + (fieldId to newValue),
            )
        }
    }

    private fun getForm() {
        handleResponse(
            apiCall = { getFormUseCase.invoke() },
            onSuccess = { response ->
                val toPresentation = response.map {
                    it.map(GetFormField::toPresentation)
                }

                updateState { state -> state.copy(formFields = toPresentation, loader = false) }
            },
            onError = { errorMessage ->
                updateState { state -> state.copy(loader = false) }

                viewModelScope.launch {
                    SnackBarController.sendEvent(
                        SnackbarEvent(message = errorMessage)
                    )
                }
            },
            onLoading = { response ->
                updateState { state -> state.copy(loader = response.loading) }
            }
        )
    }

    private fun onRegisterClick() {
        val currentState = state.value
        val emptyRequiredFields = mutableListOf<String>()
        val errorIds = mutableSetOf<Int>()

        currentState.formFields.flatten().forEach { field ->
            val answer = currentState.userAnswers[field.fieldId]
            if (field.required && (answer == null || answer.isBlank())) {
                emptyRequiredFields.add(field.hint)
            }
        }

        viewModelScope.launch {
            if (emptyRequiredFields.isEmpty()) {
                SnackBarController.sendEvent(
                    SnackbarEvent(message = "Successful!")
                )
            } else {
                val errorMessage = "Fill in these fields: ${emptyRequiredFields.joinToString(", ")}"
                SnackBarController.sendEvent(
                    SnackbarEvent(message = errorMessage)
                )
            }
        }
    }
}