package com.example.pizzeriaapp.features.home.domain

import androidx.compose.ui.graphics.painter.Painter

data class ItemOfFood(
    val painter: Painter,
    val name: String,
    val description: String,
    val price: Int,
    val quantity: Int = 1
)
