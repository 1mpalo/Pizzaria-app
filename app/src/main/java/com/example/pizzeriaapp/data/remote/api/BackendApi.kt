package com.example.pizzeriaapp.data.remote.api

import com.example.pizzeriaapp.data.remote.dto.SendSmsDto
import com.example.pizzeriaapp.data.remote.dto.VerifySmsDto
import retrofit2.http.Body
import retrofit2.http.POST

interface BackendApi {

    @POST("/sms/send")
    suspend fun sendSms(
        @Body phoneNumber: SendSmsDto
    )

    @POST("/sms/verify")
    suspend fun verifySms(
        @Body body: VerifySmsDto
    )

}