package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.FCM_TOKEN

class UpdateFcmToken(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String, newFcmToken: String) : Result<Unit> {
        return firestoreRepository.updateUsersStringField(uid,FCM_TOKEN, newFcmToken)
    }

}