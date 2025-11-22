package com.example.pizzeriaapp.domain.repository

interface AuthRepository {

    suspend fun register(username: String, email: String, password: String) : Result<Boolean>
    suspend fun login(email: String, password: String) : Result<Boolean>

    fun isLoggedIn() : Boolean

    fun logOut()

    fun getUsersUid() : String

}