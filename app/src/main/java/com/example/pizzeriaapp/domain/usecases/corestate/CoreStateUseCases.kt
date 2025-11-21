package com.example.pizzeriaapp.domain.usecases.corestate

data class CoreStateUseCases(
    val setUsername: SetUsername,
    val getUsername: GetUsername,
    val setEmail: SetEmail,
    val getEmail: GetEmail
)
