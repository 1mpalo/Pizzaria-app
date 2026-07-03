package com.example.pizzeriaapp.domain.usecases.firestore

data class FirestoreUseCases(
    //Specific scenarios
    val createOrder: CreateOrder,
    val createListener: CreateListener,
    val deleteOrder: DeleteOrder,
    val createUser: CreateUser,
    val getInitialMessagingFcmToken: GetInitialMessagingFcmToken,

    //Verb-helpers for users fields(generics)
    val updateStatus: UpdateStatus,
    val updateFcmToken: UpdateFcmToken,
    val getFcmToken: GetFcmToken,
    val getPhoneNumberVerificationState: GetPhoneNumberVerificationState,
    val updatePhoneNumberVerificationState: UpdatePhoneNumberVerificationState,
    val getPhoneNumber: GetPhoneNumber,
    val updatePhoneNumber: UpdatePhoneNumber
)