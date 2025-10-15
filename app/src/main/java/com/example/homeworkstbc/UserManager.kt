package com.example.homeworkstbc

import android.view.View
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.snackbar.SnackbarContentLayout

object UserManager {
    val users = mutableListOf<User>()

    fun addUser(user: User) {
        users.add(user)
    }
}

fun View.showSnackBar(title: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, title, duration).show()
}


data class User(val id: Int,
                val firstName: String,
                val lastName: String,
                val birthday: String,
                val address: String,
                val email: String)

