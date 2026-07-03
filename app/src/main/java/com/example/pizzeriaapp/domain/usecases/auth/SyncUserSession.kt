package com.example.pizzeriaapp.domain.usecases.auth

import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import kotlin.coroutines.cancellation.CancellationException

class SyncUserSession (
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases,
    private val firestoreUseCases: FirestoreUseCases
) {

    suspend operator fun invoke(email: String, username: String = ""): Result<Unit> {
        return runCatching {
            val uid = firebaseUseCases.getUsersUid()
            val fcmToken = firestoreUseCases.getInitialMessagingFcmToken()
            coreStateUseCases.setEmail(email)
            coreStateUseCases.setUserId(uid)
            firestoreUseCases.updateFcmToken(uid = uid, newFcmToken = fcmToken)
            if(username != "") coreStateUseCases.setUsername(username)
        }.onFailure { throwable ->
            if(throwable is CancellationException) throw throwable
        }
    }

}