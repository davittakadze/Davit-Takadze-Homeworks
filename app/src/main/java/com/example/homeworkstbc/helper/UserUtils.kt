package com.example.homeworkstbc.helper

import com.example.homeworkstbc.users.UserItem

object UserManager {
    val usersContainer = mutableMapOf<String, UserItem>()
    val usersList = mutableListOf<UserItem>(
        UserItem("daviti", "takadze", "21", "davit@gmail.com"),
        UserItem("ilia", "topuria", "13", "aleksandre@gmail.com"),
        UserItem("khvicha", "kvaratskhelia", "42", "khvicha@gmail.com"),
        UserItem("vaxo", "bichikashvili", "68", "vaxo@gmail.com"),
        UserItem("gia", "jajanidze", "99", "giaa@gmail.com"),
        UserItem("desire", "due", "10", "desire@gmail.com"),
        UserItem("dana", "white", "56", "dana@gmail.com"),
    )

    var numberOfActiveUsers = 0
    var numberOfDeletedUsers = 0
    fun addUser(firstName: String, lastName: String, age: String, email: String) {
        usersContainer[email] = UserItem(firstName, lastName, age, email)
    }
    fun removeUser(email: String) {
        usersContainer.remove(email)
    }
    fun updateUser(firstName: String, lastName: String, age: String, email: String) {
        usersContainer[email] = UserItem(firstName, lastName, age, email)
    }
}
