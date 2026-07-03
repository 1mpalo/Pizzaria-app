package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.FCM_TOKEN
import com.example.pizzeriaapp.util.Constants.FIRESTORE_USERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.PHONE_NUMBER

class UpdatePhoneNumber(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String, phoneNumber: String) : Result<Unit> {
        return firestoreRepository.updateField(
            FIRESTORE_USERS_COLLECTION,
            uid,
            PHONE_NUMBER,
            phoneNumber
        )
    }

}