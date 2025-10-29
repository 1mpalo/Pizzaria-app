package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.LoginScreenEvents
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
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

    private var _toastFlow = MutableStateFlow(String())
    val toastFlow = _toastFlow.asStateFlow()

    fun onEvent(event: LoginScreenEvents) {
        when(event) {
            is LoginScreenEvents.OnEmailChange -> {
                onEmailChange(email = event.email)
            }
            is LoginScreenEvents.OnPasswordChange -> {
                onPasswordChange(password = event.password)
            }
            is LoginScreenEvents.OnLoginButtonClicked -> {
                onLoginClicked()
            }
        }
    }

    private fun onEmailChange(email: String) {
        _state.value = _state.value.copy(email = email)
    }

    private fun onPasswordChange(password: String) {
        _state.value = _state.value.copy(password = password)
    }

    private fun onLoginClicked() {
        viewModelScope.launch {
            val result = firebaseUseCases.login(
                email = state.value.email,
                password = state.value.password
            )
            errorHandling(result)
        }
    }

    private suspend fun errorHandling(result: Result<Boolean>) {
        when {
            result.isSuccess -> {
                _toastFlow.emit("Добро пожаловать")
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