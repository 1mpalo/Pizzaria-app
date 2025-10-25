package com.example.pizzeriaapp.di

import android.content.Context
import com.example.pizzeriaapp.data.repository.LocalDataStoreImplementation
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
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

}