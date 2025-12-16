package com.example.pizzeriaapp.domain.usecases.firestore

data class FirestoreUseCases(
    val createOrder: CreateOrder,
    val createListener: CreateListener,
    val updateStatus: UpdateStatus,
    val deleteOrder: DeleteOrder,
    val createUser: CreateUser,
    val updateFcmToken: UpdateFcmToken,
    val getFcmToken: GetFcmToken,
    val getInitialMessagingFcmToken: GetInitialMessagingFcmToken,
    val sendNotification: SendNotification,
    val getPhoneNumberVerificationState: GetPhoneNumberVerificationState,
    val updatePhoneNumberVerificationState: UpdatePhoneNumberVerificationState,
    val getPhoneNumber: GetPhoneNumber,
    val updatePhoneNumber: UpdatePhoneNumber
)