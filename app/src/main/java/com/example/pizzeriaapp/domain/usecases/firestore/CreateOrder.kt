package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderState

class CreateOrder(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(order: OrderState) : Result<String> {
         return firestoreRepository.createOrder(order)
    }

}