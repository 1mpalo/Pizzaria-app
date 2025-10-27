package com.example.pizzeriaapp.di

import android.content.Context
import com.example.pizzeriaapp.data.repository.AuthRepositoryImplementation
import com.example.pizzeriaapp.data.repository.LocalDataStoreImplementation
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideLocalDataStore(
        context: Context
    ) : LocalDataStoreRepository = LocalDataStoreImplementation(context)

    @Provides
    @Singleton
    fun provideAuthRepository(
        firebaseAuth: FirebaseAuth
    ) : AuthRepository = AuthRepositoryImplementation(firebaseAuth)

    @Provides
    @Singleton
    fun provideFirebaseAuth () : FirebaseAuth = FirebaseAuth.getInstance()
}