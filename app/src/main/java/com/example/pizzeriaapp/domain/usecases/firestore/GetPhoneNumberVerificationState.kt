package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.IS_PHONE_NUMBER_VERIFIED

class GetPhoneNumberVerificationState(
    private var firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String) : Result<Boolean> {
        return firestoreRepository.getUsersBooleanField(uid,IS_PHONE_NUMBER_VERIFIED)
    }

}