package com.example.pizzeriaapp.features.authentication.presentation

sealed interface RegistrationScreenEvents {
    data class OnUsernameChange(val username: String) : RegistrationScreenEvents
    data class OnEmailChange(val email: String) : RegistrationScreenEvents
    data class OnPasswordChange(val password: String) : RegistrationScreenEvents
    data object OnRegistrationButtonClicked: RegistrationScreenEvents
}