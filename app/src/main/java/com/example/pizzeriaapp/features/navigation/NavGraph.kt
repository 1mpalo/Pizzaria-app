package com.example.pizzeriaapp.features.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.home.presentation.screens.HomeScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.LoginScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.RegistrationScreen
import com.example.pizzeriaapp.features.authentication.presentation.screens.WelcomingScreen
import com.example.pizzeriaapp.features.authentication.presentation.viewmodels.LoginScreenViewModel
import com.example.pizzeriaapp.features.authentication.presentation.viewmodels.RegistrationScreenViewModel
import com.example.pizzeriaapp.features.authentication.presentation.viewmodels.WelcomingScreenViewModel
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.presentation.viewmodels.HomeScreenViewModel
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.common.OrderCard
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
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
                val viewModel: WelcomingScreenViewModel = hiltViewModel()
                WelcomingScreen(
                    event = { viewModel.onEvent(events = it,backStack) }
                )
            }

            entry<Screen.RegistrationScreen> {
                val viewModel: RegistrationScreenViewModel = hiltViewModel()
                val state by viewModel.authState.collectAsState()
                val toastFlow = viewModel.toastFlow
                RegistrationScreen(
                    state = state,
                    event = { viewModel.onEvent(event = it,backStack) },
                    toastFlow = toastFlow
                )
            }

            entry<Screen.LoginScreen> {
                val viewModel: LoginScreenViewModel = hiltViewModel()
                val state by viewModel.state.collectAsState()
                val toastFloat = viewModel.toastFlow
                LoginScreen(
                    state = state,
                    event = { viewModel.onEvent(event = it, backStack) },
                    toastFlow = toastFloat
                )
            }

            entry<Screen.HomeScreen> {
                val viewModel: HomeScreenViewModel = hiltViewModel()
                val cartDishes = viewModel.cartDishes
                val finalPrice = viewModel.finalPrice
                val toastFlow = viewModel.toastFlow
                val orderState by viewModel.orderState.collectAsState()
                val smsCode by viewModel.smsCode.collectAsState()
                val isPhoneNumberVerified by viewModel.isPhoneNumberVerified.collectAsState()
                val infoFlow = viewModel.infoFlow
                HomeScreen(
                    event = { viewModel.onEvent(event = it, backStack) },
                    cartDishes = cartDishes,
                    finalPrice = finalPrice.intValue,
                    toastFlow = toastFlow,
                    orderState = orderState,
                    smsCode = smsCode,
                    isPhoneNumberVerified = isPhoneNumberVerified,
                    infoFlow = infoFlow
                )
            }

            entry<Screen.OwnerHomeScreen> {
                val viewModel: OwnerHomeScreenViewModel = hiltViewModel()
                val orders = viewModel.orders
                val toastFlow = viewModel.toastFlow
                OwnerHomeScreen(
                    event = { viewModel.onEvent(events = it, backStack) },
                    orders = orders,
                    toastFlow = toastFlow
                )
            }
        }
    )
}