package com.example.pizzeriaapp.features.home.presentation.viewmodels

import androidx.compose.runtime.asIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.util.Constants.OWNER_UID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val firestoreUseCases: FirestoreUseCases,
    private val firebaseUseCases: FirebaseUseCases
) : ViewModel() {

    private var _cartDishes = mutableStateListOf<ItemOfFood>()
    val cartDishes = _cartDishes

    private var _finalPrice = mutableIntStateOf(0)
    val finalPrice = _finalPrice.asIntState()

    private var _toastFlow = MutableSharedFlow<String>()
    val toastFlow = _toastFlow.asSharedFlow()

    private var _orderState = MutableStateFlow(OrderState())
    var orderState = _orderState.asStateFlow()

    fun onEvent(event: HomeScreenEvents, backStack: SnapshotStateList<Screen>) {
        when(event) {
            is HomeScreenEvents.OnAddToCartClicked -> {
                onAddToCartClicked(event.dish)
            }
            is HomeScreenEvents.OnCartAddClicked -> {
                onCartAddClicked(event.cartDish)
            }
            is HomeScreenEvents.OnCartRemoveClicked -> {
                onCartRemoveClicked(event.cartDish)
            }
            is HomeScreenEvents.OnOrderNameChanged -> {
                onOrderNameChange(event.name)
            }
            is HomeScreenEvents.OnOrderPhoneNumberChanged -> {
                onOrderPhoneNumberChange(event.phoneNumber)
            }
            is HomeScreenEvents.OnOrderAdressChanged -> {
                onOrderAdressChange(event.adress)
            }
            is HomeScreenEvents.OnOrderClicked -> {
                onOrderClicked(
                    name = event.order.name,
                    phoneNumber = event.order.phoneNumber,
                    adress = event.order.adress
                )
            }
        }
    }

    private fun calculateFinalPrice(dishes: List<ItemOfFood>) : Int {
        return dishes.sumOf {it.price * it.quantity}
    }

    private fun onAddToCartClicked(dish: ItemOfFood) {
        if(_cartDishes.contains(dish)) {
            onCartAddClicked(dish)
        } else {
            _cartDishes.add(dish)
            viewModelScope.launch {
                _toastFlow.emit("Добавлено в корзину")
            }
        }
        _finalPrice.intValue = calculateFinalPrice(_cartDishes)
    }

    private fun onCartRemoveClicked(dish: ItemOfFood) {
        if(dish.quantity == 1) {
            _cartDishes.remove(dish)
        } else {
            val index = _cartDishes.indexOf(dish)
            _cartDishes[index] = dish.copy(quantity = (dish.quantity - 1))
        }
        _finalPrice.intValue = calculateFinalPrice(_cartDishes)
    }

    private fun onCartAddClicked(dish: ItemOfFood){
        val index = _cartDishes.indexOf(dish)
        _cartDishes[index] = dish.copy(quantity = (dish.quantity + 1))
        _finalPrice.intValue = calculateFinalPrice(_cartDishes)
    }

    private fun onOrderNameChange(name: String) {
        _orderState.value = _orderState.value.copy(name = name)
    }
    private fun onOrderPhoneNumberChange(phoneNumber: String) {
        _orderState.value = _orderState.value.copy(phoneNumber = phoneNumber)
    }
    private fun onOrderAdressChange(adress: String) {
        _orderState.value = _orderState.value.copy(adress = adress)
    }

    private fun onOrderClicked(
        name: String,
        phoneNumber: String,
        adress: String
    ) {
        viewModelScope.launch {
            val uid = firebaseUseCases.getUsersUid()

            val order = com.example.pizzeriaapp.features.owner_home.domain.OrderState(
                name = name,
                userUid = uid,
                phoneNumber = phoneNumber,
                adress = adress,
                price = finalPrice.intValue,
                dishes = cartDishes
            )

            val result = firestoreUseCases.createOrder(order)
            errorHandling(result)
        }
    }
    private suspend fun errorHandling(result: Result<String>) {
        when {
            result.isSuccess -> {
                clearAllFields()
                _toastFlow.emit("Заказ был успешно отправлен")
                val tokenRes = firestoreUseCases.getFcmToken(OWNER_UID)
                tokenRes.getOrNull()?.let { token ->
                    firestoreUseCases.sendNotification(
                        token = token,
                        title = "Новый заказ",
                        body = ""
                    )
                }
            }
            result.isFailure -> {
                val error = result.exceptionOrNull()
                _toastFlow.emit("${error?.message}")
            }
        }
    }

    private fun clearAllFields() {
        _cartDishes.clear()
        _finalPrice.intValue = 0
        _orderState.value = OrderState()
    }
}