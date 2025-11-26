package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import android.util.Log
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.models.CoreState
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.RegistrationScreenEvents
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
    private val coreStateUseCases: CoreStateUseCases,
    private val firestoreUseCases: FirestoreUseCases
) : ViewModel() {

    private val tag = "RegistrationScreenViewModel"

    private var _authState = MutableStateFlow(AuthState())
    var authState = _authState.asStateFlow()

    private val _toastFlow = MutableSharedFlow<String>(replay = 0)
    val toastFlow = _toastFlow.asSharedFlow()

    fun onEvent(event: RegistrationScreenEvents, backStack: SnapshotStateList<Screen>) {
        when(event) {
            is RegistrationScreenEvents.OnUsernameChange -> {
                onUsernameChange(username = event.username)
            }

            is RegistrationScreenEvents.OnEmailChange -> {
                onEmailChange(email = event.email)
            }

            is RegistrationScreenEvents.OnPasswordChange -> {
                onPasswordChange(password = event.password)
            }

            is RegistrationScreenEvents.OnRegistrationButtonClicked -> {
                onRegistrationClicked(backStack)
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

    private fun onRegistrationClicked(backStack: SnapshotStateList<Screen>) {
        viewModelScope.launch {
            if(isPasswordSuitable(authState.value.password)) {
                val result = firebaseUseCases.register(
                    username = authState.value.username,
                    email = authState.value.email,
                    password = authState.value.password
                )
                errorHandling(result,backStack)
            } else {
                _toastFlow.emit("Пароль должен содержать минимум 6 символов")
            }
        }
    }

    private suspend fun errorHandling(result: Result<Boolean>,backStack: SnapshotStateList<Screen>) {
        when {
            result.isSuccess -> {
                _toastFlow.emit("Добро пожаловать")

                backStack.clear()
                backStack.add(Screen.HomeScreen)

                val uid = firebaseUseCases.getUsersUid()
                val fcmToken = firestoreUseCases.getInitialMessagingFcmToken()

                coreStateUseCases.setUsername(authState.value.username)
                coreStateUseCases.setEmail(authState.value.email)
                coreStateUseCases.setUserId(uid)
                firestoreUseCases.createUser(
                    CoreState(
                        userId = uid,
                        username = authState.value.username,
                        email = authState.value.email,
                        fcmToken = fcmToken
                    )
                )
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