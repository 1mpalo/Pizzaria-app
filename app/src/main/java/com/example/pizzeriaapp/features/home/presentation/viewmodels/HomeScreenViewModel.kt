package com.example.pizzeriaapp.features.home.presentation.viewmodels

import android.app.Activity
import android.util.Log
import androidx.compose.runtime.asIntState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.remote.api.BackendApi
import com.example.pizzeriaapp.data.remote.dto.SendSmsDto
import com.example.pizzeriaapp.data.remote.dto.VerifySmsDto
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
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases,
    private val api: BackendApi
) : ViewModel() {

    private var _cartDishes = mutableStateListOf<ItemOfFood>()
    val cartDishes = _cartDishes

    private var _finalPrice = mutableIntStateOf(0)
    val finalPrice = _finalPrice.asIntState()

    private var _toastFlow = MutableSharedFlow<String>()
    val toastFlow = _toastFlow.asSharedFlow()

    private var _infoFlow = MutableSharedFlow<Boolean>(replay = 1)
    val infoFlow = _infoFlow.asSharedFlow()

    private var _orderState = MutableStateFlow(OrderState())
    var orderState = _orderState.asStateFlow()

    private var _smsCode = MutableStateFlow("")
    val smsCode = _smsCode.asStateFlow()

    private var _isPhoneNumberVerified = MutableStateFlow(false)
    val isPhoneNumberVerified = _isPhoneNumberVerified.asStateFlow()

    private lateinit var uid: String

    init {
        viewModelScope.launch {
            uid = firebaseUseCases.getUsersUid()
            Log.d("isPhoneNumberVerified", "reached")
            val result = firestoreUseCases.getPhoneNumberVerificationState(uid)
            if (result.isSuccess) result.getOrNull()
                ?.let { _isPhoneNumberVerified.value = it }

            if (isPhoneNumberVerified.value) {
                val adress = coreStateUseCases.getAdress().first()
                val phoneNumber = firestoreUseCases.getPhoneNumber(uid).getOrNull()
                val name = coreStateUseCases.getName().first()

                onOrderNameChange(name)
                onOrderPhoneNumberChange(phoneNumber!!)
                onOrderAdressChange(adress)
            }
        }
    }

    fun onEvent(event: HomeScreenEvents, backStack: SnapshotStateList<Screen>) {
        when (event) {
            is HomeScreenEvents.OnLogOutClicked -> {
                firebaseUseCases.logOut()
                backStack.clear()
                backStack.add(Screen.WelcomingScreen)
            }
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
                    adress = event.order.adress,
                    activity = event.activity
                )
            }

            is HomeScreenEvents.OnSmsCodeChanged -> {
                Log.d("defaultable tag", "reached")
                onSmsCodeChanged(event.code)
            }

            is HomeScreenEvents.OnConfirmSmsCodeClicked -> {
                onConfirmSmsCodeClicked(event.phoneNumber, event.code)
            }
        }
    }

    private fun calculateFinalPrice(dishes: List<ItemOfFood>): Int {
        return dishes.sumOf { it.price * it.quantity }
    }

    private fun onAddToCartClicked(dish: ItemOfFood) {
        if (_cartDishes.contains(dish)) {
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
        if (dish.quantity == 1) {
            _cartDishes.remove(dish)
        } else {
            val index = _cartDishes.indexOf(dish)
            _cartDishes[index] = dish.copy(quantity = (dish.quantity - 1))
        }
        _finalPrice.intValue = calculateFinalPrice(_cartDishes)
    }

    private fun onCartAddClicked(dish: ItemOfFood) {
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

    private fun onSmsCodeChanged(code: String) {
        Log.d("defaultable tag", "reached")
        _smsCode.value = code
    }

    private fun onOrderClicked(
        name: String,
        phoneNumber: String,
        adress: String,
        activity: Activity
    ) {
        Log.d("defaultable tag", "reached")
        viewModelScope.launch {

            val validationResult = validateOrder(
                name = name,
                phoneNumber = phoneNumber,
                adress = adress,
                activity = activity
            )

            if (validationResult == true) {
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
    }

    private suspend fun validateOrder(
        name: String,
        phoneNumber: String,
        adress: String,
        activity: Activity
    ): Boolean {

        val numberPart = phoneNumber.removePrefix("+373")

        if (phoneNumber.startsWith("+373") &&
            numberPart.length == 8 &&
            numberPart.all { it.isDigit() } &&
            name.isNotEmpty() &&
            adress.isNotEmpty()
        ) {
            Log.d("isPhoneNumberVerified", "{${isPhoneNumberVerified.value}}")
            return if (!isPhoneNumberVerified.value) {
                _infoFlow.emit(true)//DEFINITELY NOT HERE
                val result = api.sendSms(
                    phoneNumber = SendSmsDto(
                        phoneNumber = phoneNumber
                    )
                )

                if (result.code().toString().first() == '2') {
                    _toastFlow.emit("СМС с подтверждением было отправлено")
                    //or here
                    //think about it
                } else {
                    _toastFlow.emit(result.message())
                }

                //PUT IT HERE _infoFlow.emit(true) HERE !!!!!!!!!!!
                //DO YOU SEE IT
                //PUT THAT FUCKING LINE HERE
                Log.d("info flow", "$infoFlow")
                false
            } else {
                true
            }

        } else {
            _infoFlow.emit(false)
            _toastFlow.emit("Заполните поля и номер в формате +373XXXXXXXX без пробелов.")
            return false
        }
    }


    private suspend fun errorHandling(result: Result<String>) {
        when {
            result.isSuccess -> {
                _toastFlow.emit("Заказ был успешно отправлен")
                val tokenRes = firestoreUseCases.getFcmToken(OWNER_UID)
                tokenRes.getOrNull()?.let { token ->
                    firestoreUseCases.sendNotification(
                        token = token,
                        title = "Новый заказ",
                        body = ""
                    )
                }
                saveLastCredentials()
                clearAllFields()
            }

            result.isFailure -> {
                val error = result.exceptionOrNull()
                _toastFlow.emit("${error?.message}")
            }
        }
    }

    private fun onConfirmSmsCodeClicked(phoneNumber: String, code: String) {
        viewModelScope.launch {
            val result = api.verifySms(
                body = VerifySmsDto(
                    phoneNumber = phoneNumber,
                    code = code
                )
            )
        }
    }

    private fun clearAllFields() {
        _cartDishes.clear()
        _finalPrice.intValue = 0
        _orderState.value = OrderState()
    }

    private suspend fun saveLastCredentials() {
        coreStateUseCases.setName(name = orderState.value.name)
        coreStateUseCases.setAdress(adress = orderState.value.adress)
        firestoreUseCases.updatePhoneNumber(uid = uid, phoneNumber = orderState.value.phoneNumber)
    }

}