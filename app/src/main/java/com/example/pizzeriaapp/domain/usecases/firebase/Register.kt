package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository

class Register (
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(
        username: String,
        email: String,
        password: String
    ) : Result<Boolean> {
        return authRepository.register(username,email,password)
    }

}