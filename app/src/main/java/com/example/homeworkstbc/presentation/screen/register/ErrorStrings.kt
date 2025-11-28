package com.example.homeworkstbc.presentation.screen.register

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.homeworkstbc.R

data class ErrorStrings(
    @param:StringRes
    val emptyFields: Int = R.string.fill_all_fields,
    @param:StringRes
    val email: Int = R.string.enter_correct_email
)


