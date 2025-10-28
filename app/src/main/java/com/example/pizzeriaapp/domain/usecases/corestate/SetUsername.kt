package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.util.Constants.USERNAME

class SetUsername (
    private val dataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(username: String) {
        dataStoreRepository.setString(key = USERNAME, value = username)
    }

}