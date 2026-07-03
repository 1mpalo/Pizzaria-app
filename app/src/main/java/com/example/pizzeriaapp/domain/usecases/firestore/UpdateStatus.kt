package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.util.Constants.FIRESTORE_ORDERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.STATUS

class UpdateStatus(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(
        orderId: String,
        newStatus: OrderStatus
    ) : Result<Unit> {
        return firestoreRepository.updateField(
            FIRESTORE_ORDERS_COLLECTION,
            orderId,
            STATUS,
            newStatus
        )
    }

}