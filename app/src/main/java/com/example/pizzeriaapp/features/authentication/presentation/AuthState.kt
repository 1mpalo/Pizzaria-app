package com.example.pizzeriaapp.features.authentication.presentation

data class AuthState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)
