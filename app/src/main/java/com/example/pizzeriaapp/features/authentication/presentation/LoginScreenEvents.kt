package com.example.pizzeriaapp.features.authentication.presentation

sealed class LoginScreenEvents {

    data class OnEmailChange(val email: String) : LoginScreenEvents()
    data class OnPasswordChange(val password: String) : LoginScreenEvents()
    object OnLoginButtonClicked : LoginScreenEvents()
}