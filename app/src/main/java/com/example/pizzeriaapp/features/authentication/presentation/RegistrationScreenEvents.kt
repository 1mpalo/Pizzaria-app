package com.example.pizzeriaapp.features.authentication.presentation

sealed class RegistrationScreenEvents {

    data class onUsernameChange(var username: String) : RegistrationScreenEvents()
    data class onEmailChange(var email: String) : RegistrationScreenEvents()
    data class onPasswordChange(var password: String) : RegistrationScreenEvents()
    object onRegistrationButtonClicked: RegistrationScreenEvents()

}