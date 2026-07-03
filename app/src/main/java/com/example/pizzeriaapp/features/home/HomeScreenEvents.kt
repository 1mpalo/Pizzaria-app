package com.example.pizzeriaapp.features.home

import android.app.Activity
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.domain.OrderState

sealed interface HomeScreenEvents {
    data class OnAddToCartClicked(val dish: ItemOfFood) : HomeScreenEvents
    data class OnCartAddClicked(val cartDish: ItemOfFood) : HomeScreenEvents
    data class OnCartRemoveClicked(val cartDish: ItemOfFood) : HomeScreenEvents
    data class OnOrderNameChanged(val name: String) : HomeScreenEvents
    data class OnOrderPhoneNumberChanged(val phoneNumber: String) : HomeScreenEvents
    data class OnOrderAdressChanged(val adress: String): HomeScreenEvents
    data object OnOrderClicked : HomeScreenEvents
    data class OnSmsCodeChanged(val code: String) : HomeScreenEvents
    data object OnConfirmSmsCodeClicked : HomeScreenEvents
    data object OnLogOutClicked : HomeScreenEvents
    data object OnFloatingActionButtonClicked : HomeScreenEvents
    data object OnContinueOrderClicked : HomeScreenEvents
    data object OnDismissCartOverlay : HomeScreenEvents
    data object OnDismissCheckOutBottomSheet : HomeScreenEvents
}