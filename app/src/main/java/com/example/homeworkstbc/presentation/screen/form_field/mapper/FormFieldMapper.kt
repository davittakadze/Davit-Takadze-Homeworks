package com.example.homeworkstbc.presentation.screen.form_field.mapper

import com.example.homeworkstbc.domain.model.GetFormField
import com.example.homeworkstbc.presentation.screen.form_field.model.FieldType
import com.example.homeworkstbc.presentation.screen.form_field.model.FormFieldUI

fun GetFormField.toPresentation() = FormFieldUI(
    fieldId = fieldId,
    hint = hint,
    fieldType = when(fieldType) {
        "chooser" -> FieldType.CHOOSER
        else -> FieldType.INPUT
    },
    keyboard = keyboard,
    required = required,
    isActive = isActive,
    icon = icon
)

