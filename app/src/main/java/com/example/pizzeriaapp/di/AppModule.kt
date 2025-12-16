package com.example.pizzeriaapp.di

import android.content.Context
import com.example.pizzeriaapp.data.remote.api.BackendApi
import com.example.pizzeriaapp.data.repository.AuthRepositoryImplementation
import com.example.pizzeriaapp.data.repository.FirestoreRepositoryImplementation
import com.example.pizzeriaapp.data.repository.LocalDataStoreImplementation
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.corestate.GetAdress
import com.example.pizzeriaapp.domain.usecases.corestate.GetEmail
import com.example.pizzeriaapp.domain.usecases.corestate.GetName
import com.example.pizzeriaapp.domain.usecases.corestate.GetUserId
import com.example.pizzeriaapp.domain.usecases.corestate.GetUsername
import com.example.pizzeriaapp.domain.usecases.corestate.SetAdress
import com.example.pizzeriaapp.domain.usecases.corestate.SetEmail
import com.example.pizzeriaapp.domain.usecases.corestate.SetName
import com.example.pizzeriaapp.domain.usecases.corestate.SetUserId
import com.example.pizzeriaapp.domain.usecases.corestate.SetUsername
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.GetUsersUid
import com.example.pizzeriaapp.domain.usecases.firebase.IsLoggedIn
import com.example.pizzeriaapp.domain.usecases.firebase.LogOut
import com.example.pizzeriaapp.domain.usecases.firebase.Login
import com.example.pizzeriaapp.domain.usecases.firebase.Register
import com.example.pizzeriaapp.domain.usecases.firebase.SendVerificationCode
import com.example.pizzeriaapp.domain.usecases.firebase.VerifyCode
import com.example.pizzeriaapp.domain.usecases.firestore.CreateListener
import com.example.pizzeriaapp.domain.usecases.firestore.CreateOrder
import com.example.pizzeriaapp.domain.usecases.firestore.CreateUser
import com.example.pizzeriaapp.domain.usecases.firestore.DeleteOrder
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.GetFcmToken
import com.example.pizzeriaapp.domain.usecases.firestore.GetInitialMessagingFcmToken
import com.example.pizzeriaapp.domain.usecases.firestore.GetPhoneNumber
import com.example.pizzeriaapp.domain.usecases.firestore.GetPhoneNumberVerificationState
import com.example.pizzeriaapp.domain.usecases.firestore.SendNotification
import com.example.pizzeriaapp.domain.usecases.firestore.UpdateFcmToken
import com.example.pizzeriaapp.domain.usecases.firestore.UpdatePhoneNumber
import com.example.pizzeriaapp.domain.usecases.firestore.UpdatePhoneNumberVerificationState
import com.example.pizzeriaapp.domain.usecases.firestore.UpdateStatus
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalDataStore(
        @ApplicationContext context: Context
    ) : LocalDataStoreRepository = LocalDataStoreImplementation(context)

    @Provides
    @Singleton
    fun provideFcmApi() : BackendApi = Retrofit.Builder()
        .baseUrl("http://10.0.2.2:8080/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
        .create()

    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth
    ) : AuthRepository = AuthRepositoryImplementation(firebaseAuth)

    @Provides
    @Singleton
    fun provideFirebaseAuth () : FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideFirestore () : FirebaseFirestore = FirebaseFirestore.getInstance()

    @Provides
    @Singleton
    fun provideMessaging () : FirebaseMessaging = FirebaseMessaging.getInstance()

    @Provides
    @Singleton
    fun provideFirestoreRepository(
        firestore: FirebaseFirestore,
        messaging: FirebaseMessaging,
        api: BackendApi
    ) : FirestoreRepository = FirestoreRepositoryImplementation(firestore,messaging, api)

    @Provides
    @Singleton
    fun provideFirebaseUseCases (
        authRepository: AuthRepository
    ) : FirebaseUseCases = FirebaseUseCases (
        register = Register(authRepository),
        login = Login(authRepository),
        isLoggedIn = IsLoggedIn(authRepository),
        logOut = LogOut(authRepository),
        getUsersUid = GetUsersUid(authRepository),
        sendVerificationCode = SendVerificationCode(authRepository),
        verifyCode = VerifyCode(authRepository)
    )

    @Provides
    @Singleton
    fun provideCoreStateUseCases (
        localDataStoreRepository: LocalDataStoreRepository
    ) : CoreStateUseCases = CoreStateUseCases(
        setUsername = SetUsername(localDataStoreRepository),
        getUsername = GetUsername(localDataStoreRepository),
        setEmail = SetEmail(localDataStoreRepository),
        getEmail = GetEmail(localDataStoreRepository),
        setUserId = SetUserId(localDataStoreRepository),
        getUserId = GetUserId(localDataStoreRepository),
        setName = SetName(localDataStoreRepository),
        getName = GetName(localDataStoreRepository),
        setAdress = SetAdress(localDataStoreRepository),
        getAdress = GetAdress(localDataStoreRepository)
    )

    @Provides
    @Singleton
    fun provideFirestoreUseCases (
        firestoreRepository: FirestoreRepository
    ) : FirestoreUseCases = FirestoreUseCases(
        createOrder = CreateOrder(firestoreRepository),
        createListener = CreateListener(firestoreRepository),
        updateStatus = UpdateStatus(firestoreRepository),
        deleteOrder = DeleteOrder(firestoreRepository),
        createUser = CreateUser(firestoreRepository),
        updateFcmToken = UpdateFcmToken(firestoreRepository),
        getFcmToken = GetFcmToken(firestoreRepository),
        getInitialMessagingFcmToken = GetInitialMessagingFcmToken(firestoreRepository),
        sendNotification = SendNotification(firestoreRepository),
        getPhoneNumberVerificationState = GetPhoneNumberVerificationState(firestoreRepository),
        updatePhoneNumberVerificationState = UpdatePhoneNumberVerificationState(firestoreRepository),
        getPhoneNumber = GetPhoneNumber(firestoreRepository),
        updatePhoneNumber = UpdatePhoneNumber(firestoreRepository)
    )
}