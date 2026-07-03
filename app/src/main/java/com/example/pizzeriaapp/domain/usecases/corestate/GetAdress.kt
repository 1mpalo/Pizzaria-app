package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.getValue
import com.example.pizzeriaapp.util.Constants.ADRESS
import kotlinx.coroutines.flow.Flow

class GetAdress(
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    operator fun invoke() : Flow<String> {
        return localDataStoreRepository.getValue(ADRESS, "")
    }

}