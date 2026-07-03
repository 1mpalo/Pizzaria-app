package com.example.pizzeriaapp.domain.repository

import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import kotlinx.coroutines.flow.Flow

interface FirestoreRepository {
    suspend fun createOrder(order: OrderState) : Result<String>
    fun createListener() : Flow<Result<List<OrderState>>>
    suspend fun deleteOrder(orderId: String) : Result<Unit>

    suspend fun createUser(user: CoreState) : Result<Unit>
    suspend fun getInitialMessagingFcmToken(maxAttempts: Int = 5, delayMs: Long = 1000) : String
    suspend fun <T : Any> getUsersField(uid: String, field: String, clazz: Class<T>) : Result<T>


    suspend fun <T : Any> updateField(collectionPath: String, documentId: String, field: String, newValue: T) : Result<Unit>

}

suspend inline fun <reified T : Any> FirestoreRepository.getUserField(
    uid: String,
    field: String
) : Result<T> {
    return getUsersField(uid, field, T::class.java)
}