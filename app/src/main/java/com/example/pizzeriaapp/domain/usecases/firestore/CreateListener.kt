package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import kotlinx.coroutines.flow.Flow

class CreateListener(
    private val firestoreRepository: FirestoreRepository
) {

    operator fun invoke() : Flow<Result<List<OrderState>>> {
        return firestoreRepository.createListener()
    }

}