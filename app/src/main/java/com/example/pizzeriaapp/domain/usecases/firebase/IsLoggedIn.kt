package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class IsLoggedIn (
    private val authRepository: AuthRepository
) {

    operator fun invoke() : Boolean {
        return authRepository.isLoggedIn()
    }

}