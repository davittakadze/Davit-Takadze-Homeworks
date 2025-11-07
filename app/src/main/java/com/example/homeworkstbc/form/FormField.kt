package com.example.homeworkstbc.form

import android.os.Parcelable
import com.squareup.moshi.Json
import kotlinx.parcelize.Parcelize

@Parcelize
data class FormField(
    @Json(name = "field_id") val fieldId: Int,
    @Json(name = "hint") val hint: String,
    @Json(name = "field_type") val fieldType: String,
    @Json(name = "keyboard") val keyboard: String?,
    @Json(name = "required") val required: Boolean?,
    @Json(name = "is_active") val isActive: Boolean,
    @Json(name = "icon") val icon: String?
) : Parcelable