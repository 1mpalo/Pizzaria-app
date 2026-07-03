package com.example.pizzeriaapp.domain.usecases.auth

import android.util.Patterns
import com.example.pizzeriaapp.features.authentication.presentation.AuthState

class ValidateRegistrationInput {

    operator fun invoke(authState: AuthState): Result<Unit> {
        val trimmedUsername = authState.username.trim()
        val trimmedEmail = authState.email.trim()
        val trimmedPassword = authState.password.trim()

        when {
            trimmedUsername.isBlank() -> {
                return Result.failure(IllegalArgumentException("Имя пользователя не может быть пустым"))
            }
            trimmedUsername.length < 3 -> {
                return Result.failure(IllegalArgumentException("Имя должно быть не короче 3 символов"))
            }
            trimmedUsername.length > 20 -> {
                return Result.failure(IllegalArgumentException("Имя слишком длинное (максимум 20 символов)"))
            }
        }

        when {
            trimmedEmail.isBlank() -> {
                return Result.failure(IllegalArgumentException("Почта не может быть пустой"))
            }
            !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() -> {
                return Result.failure(IllegalArgumentException("Неверный формат почты"))
            }
        }

        when {
            trimmedPassword.isBlank() -> {
                return Result.failure(IllegalArgumentException("Пароль не может состоять из пробелов"))
            }
            trimmedPassword.length < 6 -> {
                return Result.failure(IllegalArgumentException("Пароль должен содержать минимум 6 символов"))
            }
            trimmedPassword.length > 50 -> {
                return Result.failure(IllegalArgumentException("Пароль слишком длинный (максимум 50 символов)"))
            }
        }

        return Result.success(Unit)
    }

}