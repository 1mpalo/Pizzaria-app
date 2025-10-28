package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository

class Login (
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke (
        email: String,
        password: String
    ) : Result<Boolean> {
        return authRepository.login(email,password)
    }

}