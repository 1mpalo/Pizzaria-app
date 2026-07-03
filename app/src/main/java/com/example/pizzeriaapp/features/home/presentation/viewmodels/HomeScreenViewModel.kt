package com.example.pizzeriaapp.features.home.presentation.viewmodels

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.remote.api.BackendApi
import com.example.pizzeriaapp.data.remote.dto.VerifySmsDto
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.domain.usecases.home.HomeUseCases
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.HomeScreenState
import com.example.pizzeriaapp.features.home.domain.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val firestoreUseCases: FirestoreUseCases,
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases,
    private val homeUseCases: HomeUseCases,
    private val api: BackendApi
) : ViewModel() {


    private val _homeState = MutableStateFlow(HomeScreenState())
    val homeState = _homeState.asStateFlow()

    private val _effectFlow = MutableSharedFlow<UiEffect>()
    val effectFlow = _effectFlow.asSharedFlow()

    private lateinit var uid: String

    init {
        viewModelScope.launch {
            uid = firebaseUseCases.getUsersUid()

            val result = firestoreUseCases.getPhoneNumberVerificationState(uid)
            val isVerified = result.getOrNull() ?: false

            _homeState.update { it.copy(isPhoneNumberVerified = isVerified)}

            if (isVerified) {
                val adressDeferred = async { coreStateUseCases.getAdress().first() }
                val nameDeferred = async { coreStateUseCases.getName().first() }
                val phoneDeferred = async { firestoreUseCases.getPhoneNumber(uid).getOrNull() ?: "" }

                val adress = adressDeferred.await()
                val name = nameDeferred.await()
                val phoneNumber = phoneDeferred.await()

                _homeState.update { currentState ->
                    currentState.copy(
                        orderState = currentState.orderState.copy(
                            name = name,
                            phoneNumber = phoneNumber,
                            adress = adress
                        )
                    )
                }
            }
        }
    }

    fun onEvent(event: HomeScreenEvents) {
        when (event) {
            is HomeScreenEvents.OnLogOutClicked -> {
                firebaseUseCases.logOut()
                viewModelScope.launch {
                    _effectFlow.emit(UiEffect.NavigateTo(Screen.WelcomingScreen))
                }
            }
            is HomeScreenEvents.OnAddToCartClicked -> onAddToCartClicked(event.dish)
            is HomeScreenEvents.OnCartAddClicked -> onCartAddClicked(event.cartDish)
            is HomeScreenEvents.OnCartRemoveClicked -> onCartRemoveClicked(event.cartDish)
            is HomeScreenEvents.OnOrderNameChanged -> onOrderNameChange(event.name)
            is HomeScreenEvents.OnOrderPhoneNumberChanged -> onOrderPhoneNumberChange(event.phoneNumber)
            is HomeScreenEvents.OnOrderAdressChanged -> onOrderAdressChange(event.adress)
            is HomeScreenEvents.OnOrderClicked -> onOrderClicked()
            is HomeScreenEvents.OnSmsCodeChanged -> onSmsCodeChanged(event.code)
            is HomeScreenEvents.OnConfirmSmsCodeClicked -> onConfirmSmsCodeClicked()
            is HomeScreenEvents.OnFloatingActionButtonClicked -> {
                viewModelScope.launch {
                    if(homeState.value.cartDishes.isEmpty()) _effectFlow.emit(UiEffect.ShowToast("Корзина пуста"))
                    else _homeState.update { it.copy(isCartOverlayVisible = true) }
                }
            }
            is HomeScreenEvents.OnContinueOrderClicked -> {
                _homeState.update { it.copy(isCheckOutBottomSheetVisible = true) }
            }
            is HomeScreenEvents.OnDismissCartOverlay -> {
                _homeState.update { it.copy(isCartOverlayVisible = false) }
            }
            is HomeScreenEvents.OnDismissCheckOutBottomSheet -> {
                _homeState.update { it.copy(isCheckOutBottomSheetVisible = false) }
            }
        }
    }


    private fun onAddToCartClicked(dish: ItemOfFood) {
        val currentCart = _homeState.value.cartDishes
        val existingDish = currentCart.find { it.name == dish.name }

        if (existingDish != null) {
            onCartAddClicked(existingDish)
        } else {
            val updatedCart = currentCart + dish.copy(quantity = 1)

            _homeState.update { it.copy(cartDishes = updatedCart) }

            viewModelScope.launch {
                _effectFlow.emit(UiEffect.ShowToast("Добавлено в корзину"))
            }
        }
    }

    private fun onCartRemoveClicked(dish: ItemOfFood) {
        _homeState.update { currentState ->
            val updatedCart = if(dish.quantity == 1) {
                currentState.cartDishes.filter { it.name != dish.name }
            } else {
                currentState.cartDishes.map { item ->
                    if(item.name == dish.name) {
                        item.copy(quantity = item.quantity - 1)
                    } else {
                        item
                    }
                }
            }
            currentState.copy(cartDishes = updatedCart)
        }
    }

    private fun onCartAddClicked(dish: ItemOfFood) {
        _homeState.update { currentState ->
            val updatedCart = currentState.cartDishes.map { item ->
                if(item.name == dish.name){
                    item.copy(quantity = item.quantity + 1)
                } else {
                    item
                }
            }
            currentState.copy(cartDishes = updatedCart)
        }
    }

    private fun onOrderNameChange(name: String) {
        _homeState.update { currentState ->
            currentState.copy(orderState = currentState.orderState.copy(name = name))
        }
    }

    private fun onOrderPhoneNumberChange(phoneNumber: String) {
        _homeState.update { currentState ->
            currentState.copy(orderState = currentState.orderState.copy(phoneNumber = phoneNumber))
        }
    }

    private fun onOrderAdressChange(adress: String) {
        _homeState.update { currentState ->
            currentState.copy(orderState = currentState.orderState.copy(adress = adress))
        }
    }

    private fun onSmsCodeChanged(code: String) {
        _homeState.update { currentState ->
            currentState.copy(smsCode = code)
        }
    }

    private fun onOrderClicked() {
        val currentState = _homeState.value
        val orderData = currentState.orderState

        viewModelScope.launch {
            _homeState.update { it.copy(isLoading = true) }

            val isOrderValid = validateInput(orderData.name, orderData.phoneNumber, orderData.adress)

            if (!isOrderValid) {
                _homeState.update { it.copy(isLoading = false) }
                return@launch
            }

            if(!_homeState.value.isPhoneNumberVerified) {
                sendVerificationSms(orderData.phoneNumber)
                _homeState.update { it.copy(isLoading = false) }
                return@launch
            }

            val order = com.example.pizzeriaapp.features.owner_home.domain.OrderState(
                name = orderData.name,
                userUid = uid,
                phoneNumber = orderData.phoneNumber,
                adress = orderData.adress,
                price = currentState.finalPrice,
                dishes = currentState.cartDishes
            )


            firestoreUseCases.createOrder(order).fold(
                onSuccess = {
                    _effectFlow.emit(UiEffect.ShowToast("Заказ успешно оформлен!"))
                    saveLastCredentials()
                    clearAllFields()
                },
                onFailure = { exception ->
                    val errorMessage = exception.localizedMessage ?: "Не удалось создать заказ"
                    _effectFlow.emit(UiEffect.ShowToast("Ошибка: $errorMessage"))
                    _homeState.update { it.copy(isLoading = false) }
                }
            )
        }
    }

    private suspend fun validateInput(name: String, phoneNumber: String, adress: String): Boolean {
        return homeUseCases.validateOrderInput(name, phoneNumber, adress).fold(
            onSuccess = { true },
            onFailure = { exception ->
                val errorMessage = exception.message ?: "Ошибка валидации"
                _effectFlow.emit(UiEffect.ShowToast(errorMessage))
                false
            }
        )
    }

    private suspend fun sendVerificationSms(phoneNumber: String) {
        homeUseCases.sendSms(phoneNumber).fold(
            onSuccess = {
                _effectFlow.emit(UiEffect.ShowToast("СМС с подтверждением было отправлено"))
                _homeState.update { it.copy(isSmsFieldVisible = true) }
            },
            onFailure = { exception ->
                val errorMessage = exception.message ?: "Не удалось отправить СМС"
                _effectFlow.emit(UiEffect.ShowToast("Ошибка: $errorMessage"))
            }
        )
    }

    private fun onConfirmSmsCodeClicked() {
        viewModelScope.launch {
            val result = api.verifySms(
                body = VerifySmsDto(
                    phoneNumber = homeState.value.orderState.phoneNumber,
                    code = homeState.value.smsCode
                )
            )
        }
        //TODO()
    }

    private fun clearAllFields() {
       _homeState.update { currentState ->
           currentState.copy(
               cartDishes = emptyList(),
               orderState = OrderState(),
               smsCode = "",
               isLoading = false,
               isSmsFieldVisible = false,
               isCheckOutBottomSheetVisible = false,
               isCartOverlayVisible = false
           )
       }
    }

    private suspend fun saveLastCredentials() {
        val orderData = _homeState.value.orderState

        coreStateUseCases.setName(name = orderData.name)
        coreStateUseCases.setAdress(adress = orderData.adress)
        firestoreUseCases.updatePhoneNumber(uid = uid, phoneNumber = orderData.phoneNumber)
    }

}