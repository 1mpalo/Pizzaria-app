package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.setValue
import com.example.pizzeriaapp.util.Constants.USERNAME

class SetUsername (
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(username: String) {
        localDataStoreRepository.setValue(USERNAME, username)
    }

}