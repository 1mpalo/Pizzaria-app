package com.example.pizzeriaapp.features.home

import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.domain.OrderState

sealed class HomeScreenEvents {
    data class OnAddToCartClicked(val dish: ItemOfFood) : HomeScreenEvents()
    data class OnCartAddClicked(val cartDish: ItemOfFood) : HomeScreenEvents()
    data class OnCartRemoveClicked(val cartDish: ItemOfFood) : HomeScreenEvents()
    data class OnOrderNameChanged(val name: String) : HomeScreenEvents()
    data class OnOrderPhoneNumberChanged(val phoneNumber: String) : HomeScreenEvents()
    data class OnOrderAdressChanged(val adress: String): HomeScreenEvents()
    data class OnOrderClicked(val order: OrderState) : HomeScreenEvents()
}