package com.example.pizzeriaapp.features.navigation

sealed class Screen {
    data object WelcomingScreen: Screen()
    data object LoginScreen: Screen()
    data object RegistrationScreen: Screen()
    data object HomeScreen: Screen()
    data object OwnerHomeScreen: Screen()
}