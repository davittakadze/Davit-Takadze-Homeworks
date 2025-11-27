package com.example.homeworkstbc.data.extension

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import com.example.homeworkstbc.data.UserData
import com.example.homeworkstbc.data.serializer.UserDataSerializer

private const val DATA_STORE_FILE_NAME = "users.pb"

val Context.dataStore: DataStore<UserData> by dataStore(
    fileName =  DATA_STORE_FILE_NAME,
    serializer = UserDataSerializer
)