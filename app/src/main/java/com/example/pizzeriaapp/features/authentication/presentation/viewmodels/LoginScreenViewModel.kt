package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.LoginScreenEvents
import com.example.pizzeriaapp.features.navigation.Screen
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
    private val firebaseUseCases: FirebaseUseCases
) : ViewModel() {

    val tag: String = "LoginScreenViewModel"
    private var _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val _toastFlow = MutableSharedFlow<String>(replay = 0)
    val toastFlow = _toastFlow.asSharedFlow()

    fun onEvent(event: LoginScreenEvents, backStack: SnapshotStateList<Screen>) {
        when(event) {
            is LoginScreenEvents.OnEmailChange -> {
                onEmailChange(email = event.email)
            }
            is LoginScreenEvents.OnPasswordChange -> {
                onPasswordChange(password = event.password)
            }
            is LoginScreenEvents.OnLoginButtonClicked -> {
                onLoginClicked(backStack)
            }
        }
    }

    private fun onEmailChange(email: String) {
        _state.value = _state.value.copy(email = email)
    }

    private fun onPasswordChange(password: String) {
        _state.value = _state.value.copy(password = password)
    }

    private fun onLoginClicked(backStack: SnapshotStateList<Screen>) {
        viewModelScope.launch {
            val result = firebaseUseCases.login(
                email = state.value.email,
                password = state.value.password
            )
            errorHandling(result,backStack)
        }
    }

    private suspend fun errorHandling(result: Result<Boolean>, backStack: SnapshotStateList<Screen>) {
        when {
            result.isSuccess -> {
                _toastFlow.emit("Добро пожаловать")
                backStack.clear()
                backStack.add(Screen.HomeScreen)
            }
            result.isFailure -> {
                val exception = result.exceptionOrNull()

                when(exception) {
                    is FirebaseAuthInvalidUserException -> {
                        _toastFlow.emit("Пользователь не найден")
                    }
                    is FirebaseAuthInvalidCredentialsException -> {
                        _toastFlow.emit("Неверный логин или пароль")
                    }
                    else -> {
                        _toastFlow.emit("Неизвестная ошибка")
                        Log.d(tag, exception?.message.toString())
                    }
                }
            }
        }
    }

}