package com.example.pizzeriaapp.features.home.presentation.screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.common.CustomScaffold
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.presentation.common.BottomActionButton
import com.example.pizzeriaapp.features.home.presentation.common.DishDetailsOverlay
import com.example.pizzeriaapp.features.home.presentation.common.FoodCard
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getMenu
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    event: (HomeScreenEvents) -> Unit,
    cartDishes: List<ItemOfFood> = emptyList(),
    toastFlow: Flow<String>,
    infoFlow: Flow<Boolean>,
    finalPrice: Int,
    orderState: OrderState,
    isPhoneNumberVerified: Boolean,
    smsCode: String
) {

     var currentDish by remember {
         mutableStateOf<ItemOfFood?>(null)
     }

     val menu = getMenu()

     val context = LocalContext.current
     LaunchedEffect(Unit) {
         toastFlow.collect {
             Toast.makeText(
                 context,
                 it,
                 Toast.LENGTH_SHORT
             ).show()
         }
     }

     Box(
         modifier = Modifier.fillMaxSize()
     ) {
         CustomScaffold(logOut = {
             event(HomeScreenEvents.OnLogOutClicked)
             Log.d("LogOUt", "here")
         }) {
            repeat(menu.size) { index ->
                FoodCard(
                    itemOfFood = menu[index],
                    onClick = { currentDish = it }
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
         }

         BottomActionButton(
             itemsOfFood = cartDishes,
             onAddClick = { event(HomeScreenEvents.OnCartAddClicked(it)) },
             onRemoveClick = { event(HomeScreenEvents.OnCartRemoveClicked(it)) },
             finalPrice = finalPrice,
             event = event,
             orderState = orderState,
             isPhoneNumberVerified = isPhoneNumberVerified,
             smsCode = smsCode,
             toastFlow = toastFlow,
             infoFlow = infoFlow
         )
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