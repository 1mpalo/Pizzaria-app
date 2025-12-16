package com.example.pizzeriaapp.data.remote.api

import com.example.pizzeriaapp.data.remote.dto.SendMessageDto
import com.example.pizzeriaapp.data.remote.dto.SendSmsDto
import com.example.pizzeriaapp.data.remote.dto.VerifySmsDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface BackendApi {

    @POST("/notifications/send")
    suspend fun sendMessage(
        @Body body: SendMessageDto
    )

    @POST("/notifications/broadcast")
    suspend fun broadcast(
        @Body body: SendMessageDto
    )

    @POST("/sms/send")
    suspend fun sendSms(
        @Body phoneNumber: SendSmsDto
    ) : Response<Unit>

    @POST("/sms/verify")
    suspend fun verifySms(
        @Body body: VerifySmsDto
    ) : Response<Unit>

}