package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.repository.FirestoreRepository

class CreateUser(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(user: CoreState) {
        firestoreRepository.createUser(user)
    }

}