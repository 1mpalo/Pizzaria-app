package com.example.pizzeriaapp.domain.usecases.firestore

import com.example.pizzeriaapp.domain.repository.FirestoreRepository

class SendNotification(
    private val firestoreRepository: FirestoreRepository
) {

    suspend operator fun invoke(
        token: String,
        title: String,
        body: String
    ) {
        firestoreRepository.sendNotification(token, title, body)
    }

}