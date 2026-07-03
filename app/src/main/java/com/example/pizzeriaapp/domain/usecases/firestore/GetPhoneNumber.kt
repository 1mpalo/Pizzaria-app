package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.domain.repository.getUserField
import com.example.pizzeriaapp.util.Constants.PHONE_NUMBER

class GetPhoneNumber(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String) : Result<String> {
        return firestoreRepository.getUserField(uid, PHONE_NUMBER)
    }

}