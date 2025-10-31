package com.example.pizzeriaapp.features.authentication.presentation.viewmodels

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.example.pizzeriaapp.features.authentication.presentation.WelcomingScreenEvents
import com.example.pizzeriaapp.features.navigation.Screen
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class WelcomingScreenViewModel @Inject constructor() : ViewModel() {

    fun onEvent(events: WelcomingScreenEvents, backStack: SnapshotStateList<Screen>) {
        when(events) {
            WelcomingScreenEvents.OnLoginClicked -> {
                backStack.add(Screen.LoginScreen)
            }

            WelcomingScreenEvents.OnRegisterClicked -> {
                backStack.add(Screen.RegistrationScreen)
            }
        }
    }

}