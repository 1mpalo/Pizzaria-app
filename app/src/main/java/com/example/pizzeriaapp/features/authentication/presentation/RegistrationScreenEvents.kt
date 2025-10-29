package com.example.pizzeriaapp.features.authentication.presentation

sealed class RegistrationScreenEvents {

    data class OnUsernameChange(var username: String) : RegistrationScreenEvents()
    data class OnEmailChange(var email: String) : RegistrationScreenEvents()
    data class OnPasswordChange(var password: String) : RegistrationScreenEvents()
    object OnRegistrationButtonClicked: RegistrationScreenEvents()

}