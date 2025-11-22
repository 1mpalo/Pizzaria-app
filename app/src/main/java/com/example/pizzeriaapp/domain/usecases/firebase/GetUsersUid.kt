package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository

class GetUsersUid(
    private val authRepository: AuthRepository
) {

    operator fun invoke() : String {
        return authRepository.getUsersUid()
    }

}