package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus

class UpdateStatus(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(
        orderId: String,
        newStatus: OrderStatus
    ) : Result<Unit> {
        return firestoreRepository.updateStatus(orderId,newStatus)
    }

}