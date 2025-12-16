package com.example.pizzeriaapp.features.owner_home.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OwnerHomeScreenViewModel @Inject constructor(
    private val firestoreUseCases: FirestoreUseCases,
    private val firebaseUseCases: FirebaseUseCases
): ViewModel() {

    private var _orders = mutableStateListOf<OrderState>()
    val orders = _orders

    private var _toastFlow = MutableSharedFlow<String>()
    val toastFlow = _toastFlow.asSharedFlow()

    init {
        viewModelScope.launch {
            observeOrders()
        }
    }

    fun onEvent(events: OwnerHomeScreenEvents, backStack: SnapshotStateList<Screen>) {
        when(events) {
            is OwnerHomeScreenEvents.OnLogOutClicked -> {
                firebaseUseCases.logOut()
                backStack.clear()
                backStack.add(Screen.WelcomingScreen)
            }
            is OwnerHomeScreenEvents.OnAcceptOrderClicked -> {
                updateStatus(events.order, OrderStatus.ACCEPTED)
            }
            is OwnerHomeScreenEvents.OnDeclineOrderClicked -> {
                updateStatus(events.order, OrderStatus.REJECTED)
            }
            is OwnerHomeScreenEvents.OnFinishOrderClicked -> {
                updateStatus(events.order, OrderStatus.DELIVERED)
            }
        }
    }

    private fun observeOrders() {
        viewModelScope.launch {
            firestoreUseCases.createListener().collect { result ->
                if (result.isSuccess) {
                    val ordersList = result.getOrNull() ?: emptyList()
                    _orders.clear()
                    _orders.addAll(ordersList)
                } else {
                    _toastFlow.emit(result.exceptionOrNull()?.message ?: "Ошибка загрузки")
                }
            }
        }
    }

    private fun updateStatus(order: OrderState, newStatus: OrderStatus) {
        viewModelScope.launch {
            val orderId = order.orderId
            val uid = order.userUid
            val result = firestoreUseCases.updateStatus(orderId, newStatus)
            if (result.isFailure) {
                Log.d("change status", "${result.exceptionOrNull()?.message}")
                _toastFlow.emit(result.exceptionOrNull()?.message ?: "Ошибка загрузки")
            }

            val index = _orders.indexOfFirst { it.orderId == orderId }
            if (index != -1) {
                _orders[index] = _orders[index].copy(status = newStatus)
            }
            statusChangeHandler(newStatus, orderId, uid)
        }
    }

    private suspend fun statusChangeHandler(newStatus: OrderStatus, orderId: String, uid: String) {
        when (newStatus) {
            OrderStatus.PENDING -> {}
            OrderStatus.ACCEPTED -> {
                _toastFlow.emit("Заказ был принят")
                val tokenRes = firestoreUseCases.getFcmToken(uid)

                tokenRes.getOrNull()?.let { token ->
                    firestoreUseCases.sendNotification(
                        token = token,
                        title = "Статус заказа",
                        body = "Ваш заказ был принят"
                    )
                }
            }

            OrderStatus.REJECTED -> {
                _toastFlow.emit("Заказ был отклонен")
                val tokenRes = firestoreUseCases.getFcmToken(uid)

                tokenRes.getOrNull()?.let { token ->
                    firestoreUseCases.sendNotification(
                        token = token,
                        title = "Статус заказа",
                        body = "Ваш заказ был отклонен"
                    )
                }

                val rejectionResult = firestoreUseCases.deleteOrder(orderId)
                if (rejectionResult.isFailure) {
                    val rejectionEx = rejectionResult.exceptionOrNull()
                    _toastFlow.emit("${rejectionEx?.message}")
                }
            }

            OrderStatus.DELIVERED -> {
                _toastFlow.emit("Заказ был успешно доставлен")
                val deliveryResult = firestoreUseCases.deleteOrder(orderId)
                if (deliveryResult.isFailure) {
                    val deliveryEx = deliveryResult.exceptionOrNull()
                    _toastFlow.emit("${deliveryEx?.message}")
                }
            }
        }
    }
}