package com.example.pizzeriaapp

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.corestate.CoreStateUseCases
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.util.Constants.OWNER_EMAIL
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

@HiltViewModel
class MainViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases
) : ViewModel() {

    var startDestination by mutableStateOf<Screen?>(null)
        private set

    var isLoading by mutableStateOf<Boolean>(true)
        private set

    init {
        coreStateUseCases.getEmail()
            .onStart{
                isLoading = true
            }
            .onEach() { email ->
                if(firebaseUseCases.isLoggedIn()) {
                    if (email == OWNER_EMAIL) {
                        startDestination = Screen.OwnerHomeScreen
                        isLoading = false
                    } else {
                        startDestination = Screen.HomeScreen
                        isLoading = false
                    }
                } else {
                    startDestination = Screen.WelcomingScreen
                    isLoading = false
                    Log.d("StartDest", "$startDestination")
                }

            }.launchIn(viewModelScope)
    }

}