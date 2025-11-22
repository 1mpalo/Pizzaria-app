package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.usecases.firebase.GetUsersUid

data class CoreStateUseCases(
    val setUsername: SetUsername,
    val getUsername: GetUsername,
    val setEmail: SetEmail,
    val getEmail: GetEmail,
    val setUserId: SetUserId,
    val getUserId: GetUserId
)
