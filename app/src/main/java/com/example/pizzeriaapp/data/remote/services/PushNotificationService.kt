package com.example.pizzeriaapp.data.remote.services

import android.util.Log
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.google.firebase.messaging.FirebaseMessagingService
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PushNotificationService : FirebaseMessagingService() {

    @Inject lateinit var firestoreUseCases: FirestoreUseCases
    @Inject lateinit var firebaseUseCases: FirebaseUseCases

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        val uid = firebaseUseCases.getUsersUid()

        if (uid.isBlank()) {
            Log.d("FCM", "Token received, but user is not logged in yet. Skipping Firestore update.")
            return
        }

        serviceScope.launch {
            val result = firestoreUseCases.updateFcmToken(uid, token)
            result.onFailure { exception ->
                Log.e("FCM", "Failed to update FCM token: ${exception.message}")
            }
            result.onSuccess {
                Log.d("FCM", "FCM Token successfully updated for user: $uid")
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // обязательно отменяем все активные корутины при уничтожении сервиса
        serviceScope.cancel()
    }

}