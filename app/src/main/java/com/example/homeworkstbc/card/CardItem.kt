package com.example.homeworkstbc.card

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CardItem(
    val id: Int,
    val holderName: String,
    val cardNumber: String,
    val validThru: String,
    val cardType: String
) : Parcelable