package com.example.homeworkstbc.users

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserItem(
    val firstName: String,
    val lastName: String,
    val age: String,
    val email: String
) : Parcelable