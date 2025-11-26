package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository

class GetInitialMessagingFcmToken(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke() : String {
        return firestoreRepository.getInitialMessagingFcmToken()
    }

}