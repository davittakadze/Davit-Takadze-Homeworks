package com.example.homeworkstbc.presentation.screen.form_field.model

data class FormFieldUI (
    val fieldId: Int,
    val hint: String,
    val fieldType: FieldType,
    val keyboard: String? = null,
    val required: Boolean,
    val isActive: Boolean,
    val icon: String,
)

