package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository

class UpdateFcmToken(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String, newFcmToken: String) : Result<Unit> {
        return firestoreRepository.updateFcmToken(uid,newFcmToken)
    }

}