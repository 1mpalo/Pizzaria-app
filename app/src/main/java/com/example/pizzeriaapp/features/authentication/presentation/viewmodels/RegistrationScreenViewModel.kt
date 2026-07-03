package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.scene.Scene
import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.usecases.auth.AuthUseCases
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.RegistrationScreenEvents
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.navigation.Screen
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RegistrationScreenViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases,
    private val firestoreUseCases: FirestoreUseCases,
    private val authUseCases: AuthUseCases
) : ViewModel() {

    private val tag = "RegistrationScreenViewModel"

    private var _authState = MutableStateFlow(AuthState())
    var authState = _authState.asStateFlow()

    private val _effectFlow = MutableSharedFlow<UiEffect>(replay = 0)
    val effectFlow = _effectFlow.asSharedFlow()

    fun onEvent(event: RegistrationScreenEvents) {
        when(event) {
            is RegistrationScreenEvents.OnUsernameChange -> onUsernameChange(username = event.username)
            is RegistrationScreenEvents.OnEmailChange -> onEmailChange(email = event.email)
            is RegistrationScreenEvents.OnPasswordChange ->onPasswordChange(password = event.password)
            is RegistrationScreenEvents.OnRegistrationButtonClicked -> onRegistrationClicked()
        }
    }

    private fun onUsernameChange(username: String) {
        _authState.value = _authState.value.copy(username = username)
    }

    private fun onEmailChange(email: String) {
        _authState.value = _authState.value.copy(email = email)
    }

    private fun onPasswordChange(password: String) {
        _authState.value = _authState.value.copy(password = password)
    }

    private fun onRegistrationClicked() {

        if(authState.value.isLoading) return

        authUseCases.validateRegistrationInput(authState.value).fold(
            onSuccess = {
                viewModelScope.launch {

                    _authState.value = _authState.value.copy(isLoading = true)

                    val result = firebaseUseCases.register(
                        username = authState.value.username,
                        email = authState.value.email,
                        password = authState.value.password
                    )
                    handleRegistrationResult(result)

                    _authState.value = _authState.value.copy(isLoading = false)
                }
            },
            onFailure = { exception ->
                viewModelScope.launch {
                    _effectFlow.emit(UiEffect.ShowToast(exception.message ?: "Ошибка валидации"))
                }
            }
        )
    }

    private suspend fun handleRegistrationResult(result: Result<Boolean>) {
        result.fold (
            onSuccess =  {
                _effectFlow.emit(UiEffect.ShowToast("Добро пожаловать"))

                val uid = firebaseUseCases.getUsersUid()
                val fcmToken = firestoreUseCases.getInitialMessagingFcmToken()
                firestoreUseCases.createUser(
                    CoreState(
                        userId = uid,
                        username = authState.value.username.trim(),
                        email = authState.value.email.trim(),
                        fcmToken = fcmToken
                    )
                )

                val syncResult = authUseCases.syncUserSession(authState.value.email.trim(), authState.value.username.trim())

                syncResult.fold(
                    onSuccess = {
                        _effectFlow.emit(UiEffect.NavigateTo(Screen.HomeScreen))
                    },
                    onFailure = {
                        _effectFlow.emit(UiEffect.ShowToast("Ошибка сохранения локальной сессии"))
                    }
                )
            },
            onFailure =  { exception ->
                val errorMessage = when(exception) {
                    is FirebaseAuthUserCollisionException -> "Пользователь с такой почтой уже существует"
                    is FirebaseAuthInvalidCredentialsException -> "Неверный формат почты"
                    else -> {
                        Log.d(tag, exception.message.toString())
                        "Неправильно введена почта или пароль"
                    }
                }
                _effectFlow.emit(UiEffect.ShowToast(errorMessage))
            }
        )
    }
}