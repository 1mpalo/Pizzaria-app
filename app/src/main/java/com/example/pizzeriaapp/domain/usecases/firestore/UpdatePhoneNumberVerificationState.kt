package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.IS_PHONE_NUMBER_VERIFIED

class UpdatePhoneNumberVerificationState(
    private var firestoreRepository: FirestoreRepository
) {
    suspend operator fun invoke(uid: String, newValue: Boolean) {
        firestoreRepository.updateUsersBooleanField(uid, IS_PHONE_NUMBER_VERIFIED, newValue)
    }

}