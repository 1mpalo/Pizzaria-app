package com.example.pizzeriaapp.features.home.presentation.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.common.CustomScaffold
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.HomeScreenState
import com.example.pizzeriaapp.features.home.domain.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.presentation.common.BottomActionButton
import com.example.pizzeriaapp.features.home.presentation.common.CartOverlay
import com.example.pizzeriaapp.features.home.presentation.common.CheckOutBottomSheet
import com.example.pizzeriaapp.features.home.presentation.common.DishDetailsOverlay
import com.example.pizzeriaapp.features.home.presentation.common.FoodCard
import com.example.pizzeriaapp.features.home.presentation.common.PhoneVerificationOverlay
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getMenu
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    homeState: HomeScreenState,
    event: (HomeScreenEvents) -> Unit,
    effectFlow: Flow<UiEffect>,
    onNavigateTo: (Screen) -> Unit
) {

     var currentDish by remember { mutableStateOf<ItemOfFood?>(null) }
     val menu = remember { getMenu() }
     val context = LocalContext.current

     LaunchedEffect(effectFlow) {
         effectFlow.collect { effect ->
            when(effect){
                is UiEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }
                is UiEffect.NavigateTo -> {
                    onNavigateTo(effect.screen)
                }
            }
        }
    }

     Box(
         modifier = Modifier.fillMaxSize()
     ) {
         CustomScaffold(logOut = { event(HomeScreenEvents.OnLogOutClicked) }) {

             LazyColumn(
                 modifier = Modifier.fillMaxSize(),
                 horizontalAlignment = Alignment.CenterHorizontally,
                 contentPadding = PaddingValues(top = 16.dp),
                 verticalArrangement = Arrangement.spacedBy(20.dp)
             ) {
                 items(
                     items = menu,
                     key = { it.name }
                 ) { dish ->
                     FoodCard(
                         itemOfFood = dish,
                         onClick = { currentDish = it }
                     )
                 }
             }
         }

         BottomActionButton(
             modifier = Modifier
                 .align(Alignment.BottomEnd)
                 .padding(30.dp),
             onClick = {
                 event(HomeScreenEvents.OnFloatingActionButtonClicked)
             }
         )

         if(homeState.isCartOverlayVisible) {
             CartOverlay(
                 homeState = homeState,
                 onDismiss = { event(HomeScreenEvents.OnDismissCartOverlay) },
                 onContinueClick = { event(HomeScreenEvents.OnContinueOrderClicked) },
                 onAddClicked = { event(HomeScreenEvents.OnCartAddClicked(it)) },
                 onRemoveClicked = { event(HomeScreenEvents.OnCartRemoveClicked(it)) }
             )
         }

         if(homeState.isCheckOutBottomSheetVisible){
             CheckOutBottomSheet(
                 homeState = homeState,
                 onDismissRequest = { event(HomeScreenEvents.OnDismissCheckOutBottomSheet) },
                 onOrderClicked = { event(HomeScreenEvents.OnOrderClicked) },
                 onOrderNameChanged = { event(HomeScreenEvents.OnOrderNameChanged(it)) },
                 onOrderAdressChanged = { event(HomeScreenEvents.OnOrderAdressChanged(it)) },
                 onOrderPhoneNumberChanged = { event(HomeScreenEvents.OnOrderPhoneNumberChanged(it)) }
             )
         }

         if(homeState.isSmsFieldVisible) {
             PhoneVerificationOverlay(
                 smsCode = homeState.smsCode,
                 onClick = { event(HomeScreenEvents.OnConfirmSmsCodeClicked) },
                 onSmsCodeChange = { event(HomeScreenEvents.OnSmsCodeChanged(it)) }
             )
         }

         currentDish?.let { dish ->
             DishDetailsOverlay(
                 itemOfFood = dish,
                 onDismiss = { currentDish = null },
                 onClick = { event(HomeScreenEvents.OnAddToCartClicked(dish)) }
             )
         }
     }
}

@Composable
@Preview
private fun HomeScreenPreview() {
    PizzeriaAppTheme {

    }
}