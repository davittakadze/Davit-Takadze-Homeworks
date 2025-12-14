package com.example.homeworkstbc.data.mapper

import com.example.homeworkstbc.data.source.local.MapItemEntity
import com.example.homeworkstbc.domain.model.MapItem

fun MapItemEntity.toUiModel(): MapItem {
    return MapItem(
        id = this.id,
        title = this.title,
        description = this.description,
        latitude = this.latitude,
        longitude = this.longitude,
        imageUrl = this.imageUrl,
    )
}

fun MapItemEntity.toDomain(): MapItem {
    return MapItem(
        id = this.id,
        title = this.title,
        description = this.description,
        latitude = this.latitude,
        longitude = this.longitude,
        imageUrl = this.imageUrl
    )
}