package com.example.pizzeriaapp.domain.usecases.firebase

import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser

class VerifyCode(
    private val authRepository: AuthRepository
) {

    operator fun invoke(
        verificationId: String,
        code: String,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    ) {

        authRepository.verifyCode(
            verificationId,
            code,
            onSuccess,
            onError
        )

    }

}