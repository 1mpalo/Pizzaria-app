package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.usecases.firebase.GetUsersUid

data class CoreStateUseCases(
    val setUsername: SetUsername,
    val getUsername: GetUsername,
    val setEmail: SetEmail,
    val setName: SetName,
    val setAdress: SetAdress,
    val getEmail: GetEmail,
    val setUserId: SetUserId,
    val getUserId: GetUserId,
    val getName: GetName,
    val getAdress: GetAdress
)
