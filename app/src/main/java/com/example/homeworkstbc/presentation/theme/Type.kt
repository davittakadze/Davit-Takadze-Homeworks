package com.example.homeworkstbc.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.homeworkstbc.R
private val sfProDisplayRegular = FontFamily(Font(R.font.sf_pro_display_regular))

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = sfProDisplayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    titleLarge = TextStyle(
        fontFamily = sfProDisplayRegular,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = sfProDisplayRegular,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = sfProDisplayRegular,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = sfProDisplayRegular,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    )
)