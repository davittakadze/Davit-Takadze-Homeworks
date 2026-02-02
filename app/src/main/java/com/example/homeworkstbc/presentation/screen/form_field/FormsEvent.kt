package com.example.homeworkstbc.presentation.screen.form_field

sealed class FormsEvent {
    data object GetForm : FormsEvent()
    data object OnRegisterClick : FormsEvent()
    data class OnValueChange(val fieldId: Int, val newValue: String) : FormsEvent()
}