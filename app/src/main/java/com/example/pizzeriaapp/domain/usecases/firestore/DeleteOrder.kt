package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository

class DeleteOrder(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(orderId : String) : Result<Unit> {
        return firestoreRepository.deleteOrder(orderId)
    }

}