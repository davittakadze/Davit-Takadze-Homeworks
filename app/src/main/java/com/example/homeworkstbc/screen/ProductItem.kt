package com.example.homeworkstbc.screen

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ProductItem (
    val image: Int,
    val title: String,
    val price: String,
    val categoryType: String
) : Parcelable