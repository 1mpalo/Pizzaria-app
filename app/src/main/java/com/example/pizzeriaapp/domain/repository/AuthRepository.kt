package com.example.pizzeriaapp.domain.repository

import android.app.Activity
import com.google.firebase.auth.FirebaseUser

interface AuthRepository {

    suspend fun register(username: String, email: String, password: String) : Result<Boolean>
    suspend fun login(email: String, password: String) : Result<Boolean>

    fun isLoggedIn() : Boolean

    fun logOut()

    fun getUsersUid() : String

    suspend fun sendVerificationCode(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: (verificationId: String) -> Unit,
        onVerificationCompleted: (String) -> Unit,
        onError: (String) -> Unit
    )

    fun verifyCode(
        verificationId: String,
        code: String,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    )

}