package com.example.pizzeriaapp.features.authentication.presentation

sealed class WelcomingScreenEvents {
    object OnLoginClicked : WelcomingScreenEvents()
    object OnRegisterClicked : WelcomingScreenEvents()
}