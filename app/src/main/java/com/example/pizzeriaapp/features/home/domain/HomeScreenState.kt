package com.example.pizzeriaapp.features.home.domain

data class HomeScreenState(
    val cartDishes: List<ItemOfFood> = emptyList(),
    val orderState: OrderState = OrderState(),
    val smsCode: String = "",
    val isPhoneNumberVerified: Boolean = false,
    val isLoading: Boolean = false,
    val isSmsFieldVisible: Boolean = false,
    val isCartOverlayVisible: Boolean = false,
    val isCheckOutBottomSheetVisible: Boolean = false
) {
    val finalPrice: Int
        get() = cartDishes.sumOf { it.price * it.quantity }
}