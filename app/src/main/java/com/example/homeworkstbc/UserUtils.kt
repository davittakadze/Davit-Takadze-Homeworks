package com.example.homeworkstbc

import android.annotation.SuppressLint
import android.os.Parcelable
import android.view.View
import com.google.android.material.snackbar.Snackbar
import kotlinx.parcelize.Parcelize

object UserManager {
    val usersContainer = mutableMapOf<String, User>()
    var numberOfActiveUsers = 0
    var numberOfDeletedUsers = 0
    fun addUser(firstName: String, lastName: String, age: String, email: String) {
        usersContainer[email] = User(firstName, lastName, age, email)
    }
    fun removeUser(email: String) {
        usersContainer.remove(email)
    }
    fun updateUser(firstName: String, lastName: String, age: String, email: String) {
        usersContainer[email] = User(firstName, lastName, age, email)
    }
}

fun View.showSnackBar(title: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, title, duration).show()
}

@Parcelize
data class User(
    val firstName: String,
    val lastName: String,
    val age: String,
    val email: String
) : Parcelable