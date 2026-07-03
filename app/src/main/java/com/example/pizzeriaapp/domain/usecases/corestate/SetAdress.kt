package com.example.pizzeriaapp.domain.usecases.corestate

import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.repository.setValue
import com.example.pizzeriaapp.util.Constants.ADRESS

class SetAdress(
    private val localDataStoreRepository: LocalDataStoreRepository
) {

    suspend operator fun invoke(adress: String) {
        localDataStoreRepository.setValue(ADRESS, adress)
    }

}