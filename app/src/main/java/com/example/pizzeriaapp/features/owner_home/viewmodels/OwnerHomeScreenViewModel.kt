package com.example.pizzeriaapp.features.owner_home.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OwnerHomeScreenViewModel @Inject constructor(
    private val firestoreUseCases: FirestoreUseCases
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

    fun onEvent(events: OwnerHomeScreenEvents) {
        when(events) {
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
            val id = order.orderId

            val result = firestoreUseCases.updateStatus(id, newStatus)
            if (result.isFailure) {
                Log.d("change status", "${result.exceptionOrNull()?.message}")
                _toastFlow.emit(result.exceptionOrNull()?.message ?: "Ошибка загрузки")
            }

            val index = _orders.indexOfFirst { it.orderId == id }
            if (index != -1) {
                _orders[index] = _orders[index].copy(status = newStatus)
            }

            statusChangeHandler(newStatus, id)
        }
    }

    private suspend fun statusChangeHandler(newStatus: OrderStatus,id: String) {
        when (newStatus) {
            OrderStatus.PENDING -> {}
            OrderStatus.ACCEPTED -> {
                _toastFlow.emit("Заказ был принят")
                //Send notification to a customer
            }

            OrderStatus.REJECTED -> {
                _toastFlow.emit("Заказ был отклонен")
                //Send notification to a customer
            }

            OrderStatus.DELIVERED -> {
                _toastFlow.emit("Заказ был успешно доставлен")
                val deliveryResult = firestoreUseCases.deleteOrder(id)
                if (deliveryResult.isFailure) {
                    val deliveryEx = deliveryResult.exceptionOrNull()
                    _toastFlow.emit("${deliveryEx?.message}")
                }
            }
        }
    }
}