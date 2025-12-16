package com.example.pizzeriaapp.features.owner_home

import com.example.pizzeriaapp.features.owner_home.domain.OrderState

sealed class OwnerHomeScreenEvents {
    data class OnAcceptOrderClicked(val order: OrderState): OwnerHomeScreenEvents()
    data class OnDeclineOrderClicked(val order: OrderState): OwnerHomeScreenEvents()
    data class OnFinishOrderClicked(val order: OrderState): OwnerHomeScreenEvents()
    object OnLogOutClicked : OwnerHomeScreenEvents()
}