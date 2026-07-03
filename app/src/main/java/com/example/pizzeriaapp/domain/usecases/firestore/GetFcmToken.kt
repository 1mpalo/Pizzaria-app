package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.domain.repository.getUserField
import com.example.pizzeriaapp.util.Constants.FCM_TOKEN

class GetFcmToken(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String) : Result<String> {
        return firestoreRepository.getUserField(uid, FCM_TOKEN)
    }

}