package com.example.pizzeriaapp.data.repository

import android.util.Log
import com.example.pizzeriaapp.data.remote.api.BackendApi
import com.example.pizzeriaapp.data.remote.dto.NotificationBody
import com.example.pizzeriaapp.data.remote.dto.SendMessageDto
import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.util.Constants.FIRESTORE_ORDERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.FIRESTORE_USERS_COLLECTION
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import okio.IOException
import retrofit2.HttpException

class FirestoreRepositoryImplementation(
    private val firebaseFirestore: FirebaseFirestore,
    private val firebaseMessaging: FirebaseMessaging,
    private val api: BackendApi
): FirestoreRepository {

    override suspend fun createOrder(order: OrderState) : Result<String> {
        try {
            val docRef = firebaseFirestore.collection(FIRESTORE_ORDERS_COLLECTION).document()
            val orderWithId = order.copy(orderId = docRef.id)
            docRef.set(orderWithId).await()

            return Result.success(docRef.id)
        } catch(e: Exception) {
            return Result.failure(e)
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
    }

    override suspend fun updateStatus(
        orderId: String,
        newStatus: OrderStatus
    ): Result<Unit> {
        return try {
            firebaseFirestore.collection(FIRESTORE_ORDERS_COLLECTION)
                .document(orderId)
                .update("status", newStatus.name)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteOrder(orderId: String): Result<Unit> {
        return try {
            firebaseFirestore.collection(FIRESTORE_ORDERS_COLLECTION)
                .document(orderId)
                .delete()
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createUser(user: CoreState): Result<Unit> {
        return try {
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
    ) : String {
        repeat(maxAttempts - 1) {
            val token = firebaseMessaging.token.await()
            if(!token.isNullOrBlank()) return token

            delay(delayMs)
        }

        return firebaseMessaging.token.await()
    }

    override suspend fun sendNotification(
        token: String,
        title: String,
        body: String
    ) {
        val messageDto = SendMessageDto(
            to = token,
            notification = NotificationBody(
                title = title,
                body = body
            )
        )

        try {
            api.sendMessage(messageDto)
        } catch (e: IOException) {
            Log.d("api failed sending message io", "${e.message}")
        } catch (e: HttpException) {
            Log.d("api failed sending message http", "${e.message}")
        }
    }

    override suspend fun getUsersStringField(uid: String, field: String): Result<String> {
        try {
            val snapshot = firebaseFirestore
                .collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .get()
                .await()

            val value = snapshot.getString(field)

            return if(value != null) Result.success(value)
            else Result.failure(Exception("$field is null"))
        } catch(e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun updateUsersStringField(
        uid: String,
        field: String,
        newValue: String
    ): Result<Unit> {
        try {
            firebaseFirestore
                .collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .update(field, newValue)
                .await()

            return Result.success(Unit)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun getUsersBooleanField(
        uid: String,
        field: String
    ): Result<Boolean> {
        try {
            val snapshot = firebaseFirestore
                .collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .get()
                .await()

            val value = snapshot.getBoolean(field)

            return if(value != null) Result.success(value)
            else Result.failure(Exception("$field is null"))
        } catch(e: Exception) {
            return Result.failure(e)
        }
    }

    override suspend fun updateUsersBooleanField(
        uid: String,
        field: String,
        newValue: Boolean
    ): Result<Unit> {
        try {
            firebaseFirestore
                .collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .update(field, newValue)
                .await()

            return Result.success(Unit)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }


}