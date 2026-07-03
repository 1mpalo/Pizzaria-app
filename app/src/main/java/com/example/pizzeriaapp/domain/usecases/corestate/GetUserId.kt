package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.getValue
import com.example.pizzeriaapp.util.Constants.USER_ID
import kotlinx.coroutines.flow.Flow

class GetUserId(
    private val dataStoreRepository: LocalDataStoreRepository
) {

    operator fun invoke(): Flow<String> {
        return dataStoreRepository.getValue(USER_ID, "")
    }

}