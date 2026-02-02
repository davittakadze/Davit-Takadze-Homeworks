package com.example.homeworkstbc.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FormFieldDto(
    @SerialName("field_id")
    val fieldId: Int,
    val hint: String,
    @SerialName("field_type")
    val fieldType: String,
    val keyboard: String? = null,
    val required: Boolean,
    @SerialName("is_active")
    val isActive: Boolean,
    val icon: String,
)