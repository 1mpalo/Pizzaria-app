package com.example.pizzeriaapp.features.owner_home

import com.example.pizzeriaapp.features.owner_home.domain.OrderState

sealed interface OwnerHomeScreenEvents {
    data class OnAcceptOrderClicked(val order: OrderState): OwnerHomeScreenEvents
    data class OnDeclineOrderClicked(val order: OrderState): OwnerHomeScreenEvents
    data class OnFinishOrderClicked(val order: OrderState): OwnerHomeScreenEvents
    data object OnLogOutClicked : OwnerHomeScreenEvents
}