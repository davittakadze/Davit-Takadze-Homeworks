package com.example.homeworkstbc.domain.data_store_module

import androidx.datastore.preferences.core.stringPreferencesKey

object SessionKeys {
    val AUTH_TOKEN = stringPreferencesKey("auth_token")
    val USER_EMAIL = stringPreferencesKey("user_email")
    val NOTIFICATION_TOKEN = stringPreferencesKey("notification_token")
}