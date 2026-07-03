package com.example.pizzeriaapp.features.owner_home.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OwnerHomeScreenViewModel @Inject constructor(
    private val firestoreUseCases: FirestoreUseCases,
    private val firebaseUseCases: FirebaseUseCases
): ViewModel() {

    private val _orders = MutableStateFlow<List<OrderState>>(emptyList())
    val orders = _orders.asStateFlow()

    private val _effectFlow = MutableSharedFlow<UiEffect>()
    val effectFlow = _effectFlow.asSharedFlow()

    init {
        viewModelScope.launch {
            observeOrders()
        }
    }

    fun onEvent(events: OwnerHomeScreenEvents) {
        when(events) {
            is OwnerHomeScreenEvents.OnLogOutClicked -> {
                firebaseUseCases.logOut()
                viewModelScope.launch {
                    _effectFlow.emit(UiEffect.NavigateTo(Screen.WelcomingScreen))
                }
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

    private suspend fun observeOrders() {
        firestoreUseCases.createListener().collect { result ->
            result.fold(
                onSuccess = { orderList->
                    _orders.value = orderList.sortedWith(
                        compareBy<OrderState>{ order ->
                            when(order.status){
                                OrderStatus.ACCEPTED -> 0
                                OrderStatus.PENDING -> 1
                                else -> 2
                                //дальше можно добавить сравнение более низкого
                                //приоритета, например по времени
                                //.thenByDescending
                            }
                        }
                    )
                },
                onFailure = { exception ->
                    val errorMsg = exception.localizedMessage ?: "Ошибка загрузки заказов"
                    _effectFlow.emit(UiEffect.ShowToast(errorMsg))
                }
            )
        }
    }

    private fun updateStatus(order: OrderState, newStatus: OrderStatus) {
        viewModelScope.launch {
            firestoreUseCases.updateStatus(order.orderId, newStatus).fold(
                onSuccess = {
                    if(newStatus == OrderStatus.REJECTED || newStatus == OrderStatus.DELIVERED){
                        val deleteResult = firestoreUseCases.deleteOrder(order.orderId)
                        if(deleteResult.isFailure) {
                            val deleteError = deleteResult.exceptionOrNull()?.localizedMessage ?: "Ошибка при удалении заказа"
                            _effectFlow.emit(UiEffect.ShowToast(deleteError))
                            return@launch
                        }
                    }

                    val toastMessage = when(newStatus) {
                        OrderStatus.ACCEPTED -> "Заказ был принят"
                        OrderStatus.REJECTED -> "Заказ был отклонен"
                        OrderStatus.DELIVERED -> "заказ успешно доставлен"
                        else -> "Статус заказа обновлен"
                    }
                    _effectFlow.emit(UiEffect.ShowToast(toastMessage))
                },
                onFailure = { exception ->
                    val errorMsg = exception.localizedMessage ?: "Не удалось обновить статус заказа"
                    _effectFlow.emit(UiEffect.ShowToast(errorMsg))
                }
            )
        }
    }
}