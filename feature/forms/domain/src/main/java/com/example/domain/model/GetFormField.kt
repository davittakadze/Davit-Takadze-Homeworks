package com.example.domain.model

data class GetFormField (
    val fieldId: Int,
    val hint: String,
    val fieldType: String,
    val keyboard: String? = null,
    val required: Boolean,
    val isActive: Boolean,
    val icon: String,
)