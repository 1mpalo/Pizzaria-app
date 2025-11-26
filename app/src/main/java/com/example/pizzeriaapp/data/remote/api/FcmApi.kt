package com.example.pizzeriaapp.data.remote.api

import com.example.pizzeriaapp.data.remote.dto.NotificationBody
import com.example.pizzeriaapp.data.remote.dto.SendMessageDto
import retrofit2.http.Body
import retrofit2.http.POST

interface FcmApi {

    @POST("/send")
    suspend fun sendMessage(
        @Body body: SendMessageDto
    )

    @POST("/broadcast")
    suspend fun broadcast(
        @Body body: SendMessageDto
    )

}