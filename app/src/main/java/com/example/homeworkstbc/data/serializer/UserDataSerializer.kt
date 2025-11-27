package com.example.homeworkstbc.data.serializer

import androidx.datastore.core.Serializer
import com.example.homeworkstbc.data.UserData
import java.io.InputStream
import java.io.OutputStream

object UserDataSerializer: Serializer<UserData> {
    override val defaultValue: UserData = UserData.getDefaultInstance()

    override suspend fun readFrom(input: InputStream): UserData {
        return UserData.parseFrom(input)
    }

    override suspend fun writeTo(
        t: UserData,
        output: OutputStream
    ) {
        t.writeTo(output)
    }
}