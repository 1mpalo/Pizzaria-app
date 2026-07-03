package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.usecases.auth.AuthUseCases
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.LoginScreenEvents
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.util.Constants.OWNER_EMAIL
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases,
    private val authUseCases: AuthUseCases
) : ViewModel() {

    val tag: String = "LoginScreenViewModel"
    private var _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val _effectFlow = MutableSharedFlow<UiEffect>(replay = 0)
    val effectFlow = _effectFlow.asSharedFlow()

    fun onEvent(event: LoginScreenEvents) {
        when(event) {
            is LoginScreenEvents.OnEmailChange -> onEmailChange(email = event.email)
            is LoginScreenEvents.OnPasswordChange -> onPasswordChange(password = event.password)
            is LoginScreenEvents.OnLoginButtonClicked -> onLoginClicked()
        }
    }

    private fun onEmailChange(email: String) {
        _state.value = _state.value.copy(email = email)
    }

    private fun onPasswordChange(password: String) {
        _state.value = _state.value.copy(password = password)
    }

    private fun onLoginClicked() {

        if(state.value.isLoading) return

        viewModelScope.launch {

            _state.value = _state.value.copy(isLoading = true)

            val result = firebaseUseCases.login(
                email = state.value.email,
                password = state.value.password
            )

            handleLoginResult(result)

            _state.value = _state.value.copy(isLoading = false)
        }
    }

    private suspend fun handleLoginResult(result: Result<Boolean>) {
        result.fold (
            onSuccess =  {
                val syncResult = authUseCases.syncUserSession(state.value.email)

                syncResult.fold(
                    onSuccess = {
                        _effectFlow.emit(UiEffect.ShowToast("Добро пожаловать"))
                        val targetScreen = if(state.value.email == OWNER_EMAIL) {
                            Screen.OwnerHomeScreen
                        }
                        else {
                            Screen.HomeScreen
                        }
                        _effectFlow.emit(UiEffect.NavigateTo(targetScreen))
                    },
                    onFailure = {
                        _effectFlow.emit(UiEffect.ShowToast("Ошибка синхронизации данных"))
                    }
                )

            },
            onFailure = { exception ->
                val errorMessage = when(exception) {
                    is FirebaseAuthInvalidUserException -> "Пользователь не найден"
                    is FirebaseAuthInvalidCredentialsException -> "Неверный логин или пароль"
                    else -> {
                        Log.d(tag, exception?.message.toString())
                        "Неизвестная ошибка"
                    }
                }
                _effectFlow.emit(UiEffect.ShowToast(errorMessage))
            }
        )
    }
}