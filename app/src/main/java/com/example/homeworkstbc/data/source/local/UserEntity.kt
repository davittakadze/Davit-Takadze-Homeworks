package com.example.homeworkstbc.data.source.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: Int,
    @ColumnInfo(name = "full_name")
    val fullName: String,
    val email: String,
    @ColumnInfo(name = "profile_image_url")
    val profileImageUrl: String?,
    @ColumnInfo(name = "activation_status")
    val activationStatus: Int,
    @ColumnInfo(name = "last_active_description")
    val lastActiveDesc: String
)