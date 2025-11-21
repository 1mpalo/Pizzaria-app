package com.example.pizzeriaapp.features.home.domain

import androidx.compose.ui.graphics.painter.Painter

data class ItemOfFood(
    val painter: String,
    val name: String,
    val description: String,
    val price: Int,
    val quantity: Int = 1
) {
    companion object  {
        fun fromMap(map: Map<String,Any>) : ItemOfFood {
            return ItemOfFood(
                painter = map["painter"] as? String ?: "",
                name = map["name"] as? String ?: "",
                description = map["description"] as? String ?: "",
                price = (map["price"] as? Long)?.toInt() ?: 0,
                quantity = (map["quantity"] as? Long)?.toInt() ?: 0
            )
        }
    }
}
