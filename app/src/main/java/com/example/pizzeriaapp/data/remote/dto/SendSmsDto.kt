package com.example.pizzeriaapp.data.remote.dto

data class SendSmsDto(
    val phoneNumber: String
)

data class VerifySmsDto(
    val phoneNumber: String,
    val code: String
)