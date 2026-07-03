package com.example.pizzeriaapp.domain.usecases.home

import com.example.pizzeriaapp.data.remote.api.BackendApi
import com.example.pizzeriaapp.data.remote.dto.SendSmsDto

class SendSms(
    private val api: BackendApi
) {

    suspend operator fun invoke(phoneNumber: String) : Result<Unit> {
        return try {
            api.sendSms(phoneNumber = SendSmsDto(phoneNumber))
            Result.success(Unit)
        } catch (e: retrofit2.HttpException) {
            val errorBody = e.response()?.errorBody()?.string() ?: "Ошибка сервера"
            Result.failure(Exception(errorBody))
        } catch (e: java.io.IOException) {
            Result.failure(Exception("Проблема с соединением. Проверьте интернет."))
        } catch (e: Exception) {
            Result.failure(Exception("Неизвестная ошибка: ${e.localizedMessage}"))
        }
    }

}