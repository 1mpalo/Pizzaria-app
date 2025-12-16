package com.example.pizzeriaapp.domain.models

data class CoreState(
    var userId: String,
    var username: String,
    var email: String,
    var phoneNumber: String = "",
    var isPhoneNumberVerified: Boolean = false,
    var fcmToken: String
)
