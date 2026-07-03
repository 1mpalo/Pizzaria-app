package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.getValue
import com.example.pizzeriaapp.util.Constants.EMAIL
import kotlinx.coroutines.flow.Flow

class GetEmail(
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    operator fun invoke() : Flow<String> {
        return localDataStoreRepository.getValue(EMAIL, "")
    }

}