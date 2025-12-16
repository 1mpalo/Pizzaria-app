package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.PHONE_NUMBER

class UpdatePhoneNumber(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String, phoneNumber: String) : Result<Unit> {
        return firestoreRepository.updateUsersStringField(uid = uid, newValue = phoneNumber, field = PHONE_NUMBER)
    }

}