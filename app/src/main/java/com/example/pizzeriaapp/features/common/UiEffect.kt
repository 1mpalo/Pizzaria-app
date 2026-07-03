package com.example.pizzeriaapp.features.common

import com.example.pizzeriaapp.features.navigation.Screen

sealed interface UiEffect {
    data class NavigateTo(val screen: Screen) : UiEffect
    data class ShowToast(val message: String) : UiEffect
}