package com.example.pizzeriaapp.domain.repository

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow

interface LocalDataStoreRepository {

    suspend fun <T : Any> set(key: Preferences.Key<T>, value: T)
    fun <T : Any> get(key: Preferences.Key<T>, defaultValue: T): Flow<T>

}

@Suppress("UNCHECKED_CAST")
suspend inline fun <reified T : Any> LocalDataStoreRepository.setValue(key: String, value: T) {
    val preferenceKey = when (T::class) {
        String::class -> stringPreferencesKey(key)
        Int::class -> intPreferencesKey(key)
        Boolean::class -> booleanPreferencesKey(key)
        Double::class -> doublePreferencesKey(key)
        Float::class -> floatPreferencesKey(key)
        else -> throw IllegalArgumentException("Неподдерживаемый тип")
    } as Preferences.Key<T>

    set(preferenceKey, value)
}

@Suppress("UNCHECKED_CAST")
inline fun <reified T : Any> LocalDataStoreRepository.getValue(key: String, defaultValue: T): Flow<T> {
    val preferenceKey = when (T::class) {
        String::class -> stringPreferencesKey(key)
        Int::class -> intPreferencesKey(key)
        Boolean::class -> booleanPreferencesKey(key)
        Double::class -> doublePreferencesKey(key)
        Float::class -> floatPreferencesKey(key)
        else -> throw IllegalArgumentException("Неподдерживаемый тип")
    } as Preferences.Key<T>

    return get(preferenceKey, defaultValue)
}