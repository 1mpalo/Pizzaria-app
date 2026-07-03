package com.example.pizzeriaapp.domain.usecases.auth

data class AuthUseCases(
    val syncUserSession: SyncUserSession,
    val validateRegistrationInput: ValidateRegistrationInput
)