package com.example.odontoinfo.models


import androidx.compose.ui.graphics.ImageBitmap

data class QuizQuestion(
    val tooth: Tooth,
    val imagemBitmap: ImageBitmap
)