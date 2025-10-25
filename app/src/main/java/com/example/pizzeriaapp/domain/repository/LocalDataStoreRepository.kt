package com.example.pizzeriaapp.domain.repository

import kotlinx.coroutines.flow.Flow

interface LocalDataStoreRepository {

    suspend fun setInt(key: String, value: Int)
    fun getInt(key: String) : Flow<Int>

    suspend fun setDouble(key: String, value: Double)
    fun getDouble(key: String) : Flow<Double>

    suspend fun setBoolean(key: String, value: Boolean)
    fun getBoolean(key: String) : Flow<Boolean>

    suspend fun setString(key: String, value: String)
    fun getString(key: String) : Flow<String>

}