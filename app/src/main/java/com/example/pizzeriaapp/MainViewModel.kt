package com.example.pizzeriaapp

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.domain.usecases.firebase.FirebaseUseCases
import com.example.pizzeriaapp.features.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class MainViewModel @Inject constructor(
    private val firebaseUseCases: FirebaseUseCases
) : ViewModel() {

    val startDestination: Screen = if (firebaseUseCases.isLoggedIn()) {
        Screen.HomeScreen
    } else {
        Screen.WelcomingScreen
    }

}