package com.example.pizzeriaapp.domain.usecases.home

data class HomeUseCases (
    val validateOrderInput: ValidateOrderInput,
    val sendSms: SendSms
)