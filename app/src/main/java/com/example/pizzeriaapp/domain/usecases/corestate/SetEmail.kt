package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.setValue
import com.example.pizzeriaapp.util.Constants.EMAIL

class SetEmail(
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(email: String) {
        localDataStoreRepository.setValue(EMAIL, email)
    }

}