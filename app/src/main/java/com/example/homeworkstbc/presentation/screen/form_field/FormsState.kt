package com.example.homeworkstbc.presentation.screen.form_field

import com.example.homeworkstbc.presentation.screen.form_field.model.FormFieldUI

data class FormsState (
    val formFields: List<List<FormFieldUI>> = emptyList(),
    val userAnswers: Map<Int, String> = emptyMap(),
    val errorFields: Set<Int> = emptySet(),
    val loader: Boolean = false,
    val selectedChooserField: FormFieldUI? = null,
    val showDatePicker: Boolean = false,
    val showGenderPicker: Boolean = false
)