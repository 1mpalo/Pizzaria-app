package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository

class LogOut (
    private val authRepository: AuthRepository
) {

    operator fun invoke() {
        authRepository.logOut()
    }

}