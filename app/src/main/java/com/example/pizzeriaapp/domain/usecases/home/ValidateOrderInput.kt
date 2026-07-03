package com.example.pizzeriaapp.domain.usecases.home

class ValidateOrderInput {

    operator fun invoke(name: String, phoneNumber: String, adress: String): Result<Unit> {
        if (name.isBlank() || adress.isBlank()) {
            return Result.failure(IllegalArgumentException("Пожалуйста, заполните все поля заказа."))
        }

        val numberPart = phoneNumber.removePrefix("+373")
        val isValidNumber = phoneNumber.startsWith("+373") &&
                numberPart.length == 8 &&
                numberPart.all { it.isDigit() }

        if (!isValidNumber) {
            return Result.failure(IllegalArgumentException("Введите номер в формате +373XXXXXXXX без пробелов."))
        }

        return Result.success(Unit)
    }
}