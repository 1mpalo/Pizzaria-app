package com.example.pizzeriaapp.data.repository

import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.util.Constants.FIRESTORE_ORDERS_COLLECTION
import com.example.pizzeriaapp.util.Constants.FIRESTORE_USERS_COLLECTION
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirestoreRepositoryImplementation(
    private val firebaseFirestore: FirebaseFirestore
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

    override suspend fun updateFcmToken(
        uid: String,
        newFcmToken: String
    ) : Result<Unit> {
        return try {
            firebaseFirestore.collection(FIRESTORE_USERS_COLLECTION)
                .document(uid)
                .update("fcmToken", newFcmToken)
                .await()

            Result.success(Unit)
        } catch(e: Exception) {
            Result.failure(e)
        }
    }

}