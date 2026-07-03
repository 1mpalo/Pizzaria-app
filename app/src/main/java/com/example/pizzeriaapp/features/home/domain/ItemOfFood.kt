package com.example.pizzeriaapp.features.home.domain

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.ui.graphics.painter.Painter
import com.example.pizzeriaapp.R

@Immutable
@Stable
data class ItemOfFood(
    val painter: String,
    val name: String,
    val description: String,
    val price: Int,
    val quantity: Int = 1,
    @DrawableRes val imageRes: Int
) {
    companion object  {
        private val imagesCatalog = mapOf(
            "italian_pizza_image" to R.drawable.italian_pizza_image,
            "mexican_pizza_image" to R.drawable.mexican_pizza_image,
            "tonno_pizza_image" to R.drawable.tonno_pizza_image,
            "tonicipolla_pizza_image" to R.drawable.tonicipolla_pizza_image,
            "caneliano_pizza_image" to R.drawable.caneliano_pizza_image,
            "pepperoni_pizza_image" to R.drawable.pepperoni_pizza_image,
            "napoli_pizza_image" to R.drawable.napoli_pizza_image,
            "madjore_pizza_image" to R.drawable.madjore_pizza_image,
            "bonna_pizza_image" to R.drawable.bonna_pizza_image,
            "quatro_cheese_pizza_image" to R.drawable.quatro_cheese_pizza_image,
            "bianka_pizza_image" to R.drawable.bianka_pizza_image,
            "polo_pizza_image" to R.drawable.polo_pizza_image,
            "furnella_pizza_image" to R.drawable.furnella_pizza_image,
            "hot_dog_pizza_image" to R.drawable.hot_dog_pizza_image,
            "quatro_statei_pizza_image" to R.drawable.quatro_statei_pizza_image,
            "mona_lisa_pizza_image" to R.drawable.mona_lisa_pizza_image,
            "cheese_sail_pizza_image" to R.drawable.cheese_sail_pizza_image,
            "bacon_pizza_image" to R.drawable.bacon_pizza_image,
            "liguria_pizza_image" to R.drawable.liguria_pizza_image,
        )

        fun fromMap(map: Map<String,Any>) : ItemOfFood {
            val painterName = map["painter"] as? String ?: ""

            val resolvedResId = imagesCatalog[painterName] ?: R.drawable.ic_launcher_foreground

            return ItemOfFood(
                painter = painterName,
                name = map["name"] as? String ?: "",
                description = map["description"] as? String ?: "",
                price = (map["price"] as? Long)?.toInt() ?: 0,
                quantity = (map["quantity"] as? Long)?.toInt() ?: 1,
                imageRes = resolvedResId
            )
        }
    }
}
