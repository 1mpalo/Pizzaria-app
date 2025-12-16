package com.example.pizzeriaapp.domain.usecases.firebase

data class FirebaseUseCases (
    val register: Register,
    val login: Login,
    val isLoggedIn: IsLoggedIn,
    val logOut: LogOut,
    val getUsersUid: GetUsersUid,
    val sendVerificationCode: SendVerificationCode,
    val verifyCode: VerifyCode
)
