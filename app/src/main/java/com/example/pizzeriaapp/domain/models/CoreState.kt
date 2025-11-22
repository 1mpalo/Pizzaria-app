package com.example.pizzeriaapp.domain.models

data class CoreState(
    var userId: String,
    var username: String,
    var email: String,
    var fcmToken: String = ""
)
