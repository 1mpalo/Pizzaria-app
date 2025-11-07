package com.example.pizzeriaapp.features.home.presentation.viewmodels

import androidx.compose.runtime.asIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor() : ViewModel() {

    private var _cartDishes = mutableStateListOf<ItemOfFood>()
    val cartDishes = _cartDishes

    private var _finalPrice = mutableIntStateOf(0)
    val finalPrice = _finalPrice.asIntState()

    private var _toastFlow = MutableSharedFlow<String>()
    val toastFlow = _toastFlow.asSharedFlow()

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
            is HomeScreenEvents.OnCheckoutClicked -> {
                /*TODO*/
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
}