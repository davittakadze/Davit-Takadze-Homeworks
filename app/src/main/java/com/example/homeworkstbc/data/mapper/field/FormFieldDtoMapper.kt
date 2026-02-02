package com.example.homeworkstbc.data.mapper.field

import com.example.homeworkstbc.data.remote.model.FormFieldDto
import com.example.homeworkstbc.domain.model.GetFormField

fun FormFieldDto.toDomain() = GetFormField(
    fieldId = fieldId,
    hint = hint,
    fieldType = fieldType,
    keyboard = keyboard,
    required = required,
    isActive = isActive,
    icon = icon
)