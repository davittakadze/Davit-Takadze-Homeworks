package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.source.local.MapItemEntity
import com.example.homeworkstbc.data.source.remote.model.MapItemDto

fun MapItemDto.toEntity(): MapItemEntity {
    return MapItemEntity(
        id = this.id,
        title = this.title,
        description = this.description,
        latitude = this.latitude,
        longitude = this.longitude,
        imageUrl = this.imageUrl
    )
}