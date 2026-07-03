package com.example.pizzeriaapp.features.authentication.presentation

sealed interface LoginScreenEvents {

    data class OnEmailChange(val email: String) : LoginScreenEvents
    data class OnPasswordChange(val password: String) : LoginScreenEvents
    data object OnLoginButtonClicked : LoginScreenEvents
}