package com.example.pizzeriaapp.features.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.pizzeriaapp.features.home.presentation.screens.HomeScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.LoginScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.RegistrationScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.WelcomingScreen
import com.example.pizzeriaapp.features.authentication.presentation.viewmodels.LoginScreenViewModel
import com.example.pizzeriaapp.features.authentication.presentation.viewmodels.RegistrationScreenViewModel
import com.example.pizzeriaapp.features.home.presentation.viewmodels.HomeScreenViewModel
import com.example.pizzeriaapp.features.owner_home.presentation.OwnerHomeScreen
import com.example.pizzeriaapp.features.owner_home.viewmodels.OwnerHomeScreenViewModel

@Composable
fun NavGraph(startDestination: Screen) {

    val backStack = remember {
        mutableStateListOf<Screen>(startDestination)
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Screen.WelcomingScreen> {
                WelcomingScreen(
                    onNavigateToLogin = { backStack.add(Screen.LoginScreen) },
                    onNavigateToRegistration = { backStack.add(Screen.RegistrationScreen) }
                )
            }

            entry<Screen.RegistrationScreen> {
                val viewModel: RegistrationScreenViewModel = hiltViewModel()
                val state by viewModel.authState.collectAsStateWithLifecycle()
                val effectFlow = viewModel.effectFlow
                RegistrationScreen(
                    state = state,
                    event = { viewModel.onEvent(event = it) },
                    effectFlow = effectFlow,
                    onNavigateTo = { screen ->
                        backStack.clear()
                        backStack.add(screen)
                    }
                )
            }

            entry<Screen.LoginScreen> {
                val viewModel: LoginScreenViewModel = hiltViewModel()
                val state by viewModel.state.collectAsStateWithLifecycle()
                val effectFlow = viewModel.effectFlow
                LoginScreen(
                    state = state,
                    event = { viewModel.onEvent(event = it) },
                    effectFlow = effectFlow,
                    onNavigateTo = { screen ->
                        backStack.clear()
                        backStack.add(screen)
                    }
                )
            }

            entry<Screen.HomeScreen> {
                val viewModel: HomeScreenViewModel = hiltViewModel()
                val homeState by viewModel.homeState.collectAsStateWithLifecycle()
                val effectFlow = viewModel.effectFlow
                HomeScreen(
                    event = { viewModel.onEvent(event = it) },
                    effectFlow = effectFlow,
                    onNavigateTo = { screen ->
                        backStack.clear()
                        backStack.add(screen)
                    },
                    homeState = homeState
                )
            }

            entry<Screen.OwnerHomeScreen> {
                val viewModel: OwnerHomeScreenViewModel = hiltViewModel()
                val orders by viewModel.orders.collectAsStateWithLifecycle()
                val effectFlow = viewModel.effectFlow
                OwnerHomeScreen(
                    event = { viewModel.onEvent(events = it) },
                    orders = orders,
                    effectFlow = effectFlow,
                    onNavigateTo = { screen ->
                        backStack.clear()
                        backStack.add(screen)
                    }
                )
            }
        }
    )
}