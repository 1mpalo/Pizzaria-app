package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.FIRESTORE_USERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.IS_PHONE_NUMBER_VERIFIED

class UpdatePhoneNumberVerificationState(
    private val firestoreRepository: FirestoreRepository
) {
    suspend operator fun invoke(uid: String, newValue: Boolean) {
        firestoreRepository.updateField(
            FIRESTORE_USERS_COLLECTION,
            uid,
            IS_PHONE_NUMBER_VERIFIED,
            newValue
        )
    }

}