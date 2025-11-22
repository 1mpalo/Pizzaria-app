package com.example.pizzeriaapp.domain.repository

import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import kotlinx.coroutines.flow.Flow

interface FirestoreRepository {
    suspend fun createOrder(order: OrderState) : Result<String>
    fun createListener() : Flow<Result<List<OrderState>>>
    suspend fun updateStatus(orderId: String, newStatus: OrderStatus) : Result<Unit>
    suspend fun deleteOrder(orderId: String) : Result<Unit>

    suspend fun createUser(user: CoreState) : Result<Unit>
    suspend fun updateFcmToken(uid: String, newFcmToken: String) : Result<Unit>
}