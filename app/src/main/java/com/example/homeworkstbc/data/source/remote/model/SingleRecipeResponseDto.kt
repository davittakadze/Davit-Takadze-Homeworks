package com.example.homeworkstbc.data.source.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SingleRecipeResponseDto(
    // Forkify API-ის შემთხვევაში, დეტალების ობიექტი მოთავსებულია "recipe" ველში
    @SerialName("recipe")
    val recipe: DetailedRecipeDto?
)