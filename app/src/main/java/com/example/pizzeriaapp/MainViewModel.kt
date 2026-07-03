package com.example.pizzeriaapp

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
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases,
    private val coreStateUseCases: CoreStateUseCases
) : ViewModel() {

    private val _startDestination = MutableStateFlow<Screen?>(null)
    val startDestination = _startDestination.asStateFlow()

    private val _isLoading = MutableStateFlow(true)
    val isLoading = _isLoading.asStateFlow()

    init {
        checkRouting()
    }

    private fun checkRouting() {
        viewModelScope.launch {
            _isLoading.value = true

            if(!firebaseUseCases.isLoggedIn()) {
                _startDestination.value = Screen.WelcomingScreen
                _isLoading.value = false
                return@launch
            }

            val email = coreStateUseCases.getEmail().firstOrNull()

            if(email == OWNER_EMAIL) {
                _startDestination.value = Screen.OwnerHomeScreen
            } else {
                _startDestination.value = Screen.HomeScreen
            }

            _isLoading.value = false
        }
    }

}