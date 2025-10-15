package com.example.homeworkstbc

object UserManager {
    val users = mutableListOf<User>()

    fun addUser(user: User) {
        users.add(user)
    }
}

data class User(val id: Int,
                val firstName: String,
                val lastName: String,
                val birthday: String,
                val address: String,
                val email: String)

