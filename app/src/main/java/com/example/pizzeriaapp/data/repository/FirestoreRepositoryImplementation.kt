package com.example.pizzeriaapp.data.repository

import android.util.Log
import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.util.Constants.FIRESTORE_ORDERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.FIRESTORE_USERS_COLLECTION
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

@Suppress("kotlin:S6310")
class FirestoreRepositoryImplementation(
    private val firebaseFirestore: FirebaseFirestore,
    private val firebaseMessaging: FirebaseMessaging,
): FirestoreRepository {

    override suspend fun createOrder(order: OrderState): Result<String> =
        withContext(Dispatchers.IO) {
            try {
                val docRef = firebaseFirestore.collection(FIRESTORE_ORDERS_COLLECTION).document()
                val orderWithId = order.copy(orderId = docRef.id)
                docRef.set(orderWithId).await()

                Result.success(docRef.id)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    override fun createListener(): Flow<Result<List<OrderState>>> = callbackFlow {
        val registration = firebaseFirestore
            .collection(FIRESTORE_ORDERS_COLLECTION)
            .whereIn("status", listOf(OrderStatus.PENDING.name, OrderStatus.ACCEPTED.name))
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Result.failure(error))
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val orders = snapshot.documents.mapNotNull { document ->
                        val data = document.data ?: return@mapNotNull null
                        OrderState.fromMap(data)
                    }
                    trySend(Result.success(orders))
                }
            }

        awaitClose {
            registration.remove()
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun deleteOrder(orderId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            firebaseFirestore.collection(FIRESTORE_ORDERS_COLLECTION)
                .document(orderId)
                .delete()
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createUser(user: CoreState): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            firebaseFirestore.collection(FIRESTORE_USERS_COLLECTION)
                .document(user.userId)
                .set(user)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getInitialMessagingFcmToken(
        maxAttempts: Int,
        delayMs: Long
    ): String = withContext(Dispatchers.IO) {

        repeat(maxAttempts) { attempt ->
            try {
                val token = firebaseMessaging.token.await()
                if (!token.isNullOrBlank()) {
                    return@withContext token
                }
            } catch (e: Exception) {
                Log.e("FCM_TOKEN", "Попытка ${attempt + 1} провалилась: ${e.message}")
            }

            if (attempt < maxAttempts - 1) {
                delay(delayMs)
            }
        }

        return@withContext firebaseMessaging.token.await()
    }


    override suspend fun <T : Any> updateField(
        collectionPath: String,
        documentId: String,
        field: String,
        newValue: T
    ): Result<Unit> = withContext(Dispatchers.IO){
        try {
            firebaseFirestore
                .collection(collectionPath)
                .document(documentId)
                .update(field, newValue)
                .await()

            Result.success(Unit)
        }  catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun <T : Any> getUsersField(
        uid: String,
        field: String,
        clazz: Class<T>
    ): Result<T> = withContext(Dispatchers.IO) {
        try {
            val snapshot = firebaseFirestore
                .collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .get()
                .await()

            val value = snapshot.get(field, clazz)

            if (value != null) Result.success(value)
            else Result.failure(Exception("$field is null or wrong type"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


}