package com.example.homeworkstbc.data.data_store_module

import androidx.datastore.preferences.core.stringPreferencesKey

object SessionKeys {
    val AUTH_TOKEN = stringPreferencesKey("auth_token")
    val USER_EMAIL = stringPreferencesKey("user_email")
}