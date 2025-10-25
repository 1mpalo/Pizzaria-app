package com.example.pizzeriaapp.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.preferencesDataStore
import com.example.pizzeriaapp.domain.repository.LocalDataStoreRepository
import com.example.pizzeriaapp.util.Constants.DATA_STORE
import kotlinx.coroutines.flow.Flow
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map

class LocalDataStoreImplementation(
    private val context: Context
) : LocalDataStoreRepository {

    override suspend fun setInt(key: String, value: Int) {
        val preferenceKey = intPreferencesKey(key)
        context.dataStore.edit {
            it[preferenceKey] = value
        }
    }

    override fun getInt(key: String): Flow<Int> {
        val preferenceKey = intPreferencesKey(key)
        return context.dataStore.data.map { preferences ->
            val value = preferences[preferenceKey] ?: 0
            value
        }
    }

    override suspend fun setDouble(key: String, value: Double) {
        val preferenceKey = doublePreferencesKey(key)
        context.dataStore.edit {
            it[preferenceKey] = value
        }
    }

    override fun getDouble(key: String): Flow<Double> {
        val preferenceKey = doublePreferencesKey(key)
        return context.dataStore.data.map { preferences ->
            val value = preferences[preferenceKey] ?: 0.toDouble()
            value
        }
    }

    override suspend fun setBoolean(key: String, value: Boolean) {
        val preferenceKey = booleanPreferencesKey(key)
        context.dataStore.edit {
            it[preferenceKey] = value
        }
    }

    override fun getBoolean(key: String): Flow<Boolean> {
        val preferenceKey = booleanPreferencesKey(key)
        return context.dataStore.data.map { preferences ->
            val value = preferences[preferenceKey] ?: false
            value
        }
    }

    override suspend fun setString(key: String, value: String) {
        val preferenceKey = stringPreferencesKey(key)
        context.dataStore.edit {
            it[preferenceKey] = value
        }
    }

    override fun getString(key: String): Flow<String> {
        val preferenceKey = stringPreferencesKey(key)
        return context.dataStore.data.map { preferences ->
            val value = preferences[preferenceKey] ?: ""
            value
        }
    }

}

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = DATA_STORE)