package com.example.pizzeriaapp.features.home

import com.example.pizzeriaapp.features.home.domain.ItemOfFood

sealed class HomeScreenEvents {
    data class OnAddToCartClicked(val dish: ItemOfFood) : HomeScreenEvents()
    data class OnCartAddClicked(val cartDish: ItemOfFood) : HomeScreenEvents()
    data class OnCartRemoveClicked(val cartDish: ItemOfFood) : HomeScreenEvents()
    object OnCheckoutClicked : HomeScreenEvents()
}