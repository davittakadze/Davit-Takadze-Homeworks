package com.example.homeworkstbc.data.source.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "map_items")
data class MapItemEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String?
)