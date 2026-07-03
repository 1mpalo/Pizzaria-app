package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.setValue
import com.example.pizzeriaapp.util.Constants.NAME

class SetName(
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(name: String) {
        localDataStoreRepository.setValue(NAME, name)
    }

}