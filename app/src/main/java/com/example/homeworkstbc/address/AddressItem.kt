package com.example.homeworkstbc.address

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AddressItem(
    val id: Int,
    val title: String,
    val fullAddress: String,
    val isSelected: Boolean = false
) : Parcelable