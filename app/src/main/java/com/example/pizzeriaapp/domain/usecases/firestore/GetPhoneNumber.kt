package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.data.repository.FirestoreRepositoryImplementation
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.util.Constants.PHONE_NUMBER

class GetPhoneNumber(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(uid: String) : Result<String> {
        return firestoreRepository.getUsersStringField(uid = uid, field = PHONE_NUMBER)
    }

}