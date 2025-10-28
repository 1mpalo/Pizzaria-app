package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.RegistrationScreenEvents
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class RegistrationScreenViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases
) : ViewModel() {

    private val tag = "RegistrationScreenViewModel"

    private var _authState = MutableStateFlow(AuthState())
    var authState = _authState.asStateFlow()

    private var _toastFlow = MutableStateFlow(String())
    var toastFlow = _toastFlow.asStateFlow()

    fun onEvent(event: RegistrationScreenEvents) {
        when(event) {
            is RegistrationScreenEvents.onUsernameChange -> {
                onUsernameChange(username = event.username)
            }

            is RegistrationScreenEvents.onEmailChange -> {
                onEmailChange(email = event.email)
            }

            is RegistrationScreenEvents.onPasswordChange -> {
                onPasswordChange(password = event.password)
            }

            is RegistrationScreenEvents.onRegistrationButtonClicked -> {
                onRegistrationClicked()
            }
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
        viewModelScope.launch {

            if(isPasswordSuitable(authState.value.password)) {
                val result = firebaseUseCases.register(
                    username = authState.value.username,
                    email = authState.value.email,
                    password = authState.value.password
                )

                errorHandling(result)

            } else {
                _toastFlow.emit("Пароль должен содержать минимум 6 символов")
            }
        }
    }

    private suspend fun errorHandling(result: Result<Boolean>) {
        when {
            result.isSuccess -> {
                _toastFlow.emit("Добро пожаловать")
                coreStateUseCases.setUsername(authState.value.username)
            }
            result.isFailure -> {
                val exception = result.exceptionOrNull()

                when(exception) {
                    is FirebaseAuthUserCollisionException -> {
                        _toastFlow.emit(
                            "Пользоватьель с такой почтой уже существует"
                        )
                    }
                    is FirebaseAuthInvalidCredentialsException -> {
                        _toastFlow.emit(
                            "Неверный формат почты"
                        )
                    }
                    else -> {
                        _toastFlow.emit("Неправильно введена почта или пароль")
                        Log.d(tag, exception?.message.toString())
                    }
                }
            }
        }
    }

    private fun isPasswordSuitable(password: String) : Boolean {
        return password.length >= 6
    }

}