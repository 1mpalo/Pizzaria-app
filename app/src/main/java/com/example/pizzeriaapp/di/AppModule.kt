package com.example.pizzeriaapp.di

import android.content.Context
import com.example.pizzeriaapp.data.repository.AuthRepositoryImplementation
import com.example.pizzeriaapp.data.repository.LocalDataStoreImplementation
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.corestate.GetUsername
import com.example.pizzeriaapp.domain.usecases.corestate.SetUsername
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.IsLoggedIn
import com.example.pizzeriaapp.domain.usecases.firebase.LogOut
import com.example.pizzeriaapp.domain.usecases.firebase.Login
import com.example.pizzeriaapp.domain.usecases.firebase.Register
import com.google.firebase.auth.FirebaseAuth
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
    fun provideFirebaseUseCases (
        authRepository: AuthRepository
    ) : FirebaseUseCases = FirebaseUseCases (
        register = Register(authRepository),
        login = Login(authRepository),
        isLoggedIn = IsLoggedIn(authRepository),
        logOut = LogOut(authRepository)
    )

    @Provides
    @Singleton
    fun provideCoreStateUseCases (
        localDataStoreRepository: LocalDataStoreRepository
    ) : CoreStateUseCases = CoreStateUseCases(
        setUsername = SetUsername(localDataStoreRepository),
        getUsername = GetUsername(localDataStoreRepository)
    )
}