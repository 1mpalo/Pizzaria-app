package com.example.pizzeriaapp.di

import android.content.Context
import com.example.pizzeriaapp.data.repository.AuthRepositoryImplementation
import com.example.pizzeriaapp.data.repository.FirestoreRepositoryImplementation
import com.example.pizzeriaapp.data.repository.LocalDataStoreImplementation
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.example.pizzeriaapp.domain.repository.FirestoreRepository
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.corestate.GetEmail
import com.example.pizzeriaapp.domain.usecases.corestate.GetUserId
import com.example.pizzeriaapp.domain.usecases.corestate.GetUsername
import com.example.pizzeriaapp.domain.usecases.corestate.SetEmail
import com.example.pizzeriaapp.domain.usecases.corestate.SetUserId
import com.example.pizzeriaapp.domain.usecases.corestate.SetUsername
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.GetUsersUid
import com.example.pizzeriaapp.domain.usecases.firebase.IsLoggedIn
import com.example.pizzeriaapp.domain.usecases.firebase.LogOut
import com.example.pizzeriaapp.domain.usecases.firebase.Login
import com.example.pizzeriaapp.domain.usecases.firebase.Register
import com.example.pizzeriaapp.domain.usecases.firestore.CreateListener
import com.example.pizzeriaapp.domain.usecases.firestore.CreateOrder
import com.example.pizzeriaapp.domain.usecases.firestore.CreateUser
import com.example.pizzeriaapp.domain.usecases.firestore.DeleteOrder
import com.example.pizzeriaapp.domain.usecases.firestore.FirestoreUseCases
import com.example.pizzeriaapp.domain.usecases.firestore.UpdateFcmToken
import com.example.pizzeriaapp.domain.usecases.firestore.UpdateStatus
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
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
    fun provideFirestoreRepository(
        firestore: FirebaseFirestore
    ) : FirestoreRepository = FirestoreRepositoryImplementation(firestore)

    @Provides
    @Singleton
    fun provideFirebaseUseCases (
        authRepository: AuthRepository
    ) : FirebaseUseCases = FirebaseUseCases (
        register = Register(authRepository),
        login = Login(authRepository),
        isLoggedIn = IsLoggedIn(authRepository),
        logOut = LogOut(authRepository),
        getUsersUid = GetUsersUid(authRepository)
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
        getUserId = GetUserId(localDataStoreRepository)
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
        updateFcmToken = UpdateFcmToken(firestoreRepository)
    )
}