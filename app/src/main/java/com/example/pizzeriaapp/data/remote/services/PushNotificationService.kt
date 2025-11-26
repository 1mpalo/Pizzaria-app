package com.example.pizzeriaapp.data.remote.services

import android.util.Log
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.google.firebase.messaging.FirebaseMessagingService
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PushNotificationService : FirebaseMessagingService() {

    @Inject lateinit var firestoreUseCases: FirestoreUseCases
    @Inject lateinit var firebaseUseCases: FirebaseUseCases

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        val uid = firebaseUseCases.getUsersUid()

        CoroutineScope(Dispatchers.IO).launch {
            val result = firestoreUseCases.updateFcmToken(uid, token)
            if (result.isFailure) {
                Log.e("FCM", "Failed to update FCM token: ${result.exceptionOrNull()?.message}")
            }
        }
    }

}