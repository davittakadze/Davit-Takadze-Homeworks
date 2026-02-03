package com.example.data.mapper

import com.example.data.remote.model.FormFieldDto
import com.example.domain.model.GetFormField

fun FormFieldDto.toDomain() = GetFormField(
    fieldId = fieldId,
    hint = hint,
    fieldType = fieldType,
    keyboard = keyboard,
    required = required,
    isActive = isActive,
    icon = icon
)