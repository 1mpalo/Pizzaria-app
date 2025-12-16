package com.example.pizzeriaapp.domain.usecases.firebase

import android.app.Activity
import com.example.pizzeriaapp.domain.repository.AuthRepository

class SendVerificationCode(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: (verificationId: String) -> Unit,
        onVerificationCompleted: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        authRepository.sendVerificationCode(
            phoneNumber,
            activity,
            onCodeSent,
            onVerificationCompleted,
            onError
        )
    }

}