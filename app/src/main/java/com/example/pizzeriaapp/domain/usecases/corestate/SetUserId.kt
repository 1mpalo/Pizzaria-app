package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.setValue
import com.example.pizzeriaapp.util.Constants.USER_ID

class SetUserId(
    private val dataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(userId: String) {
        dataStoreRepository.setValue(USER_ID, userId)
    }


}