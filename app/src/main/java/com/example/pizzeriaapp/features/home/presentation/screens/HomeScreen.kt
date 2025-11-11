package com.example.pizzeriaapp.features.home.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.home.presentation.common.BottomActionButton
import com.example.pizzeriaapp.features.home.presentation.common.DishDetailsOverlay
import com.example.pizzeriaapp.features.home.presentation.common.FoodCard
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getMenu
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    event: (HomeScreenEvents) -> Unit,
    cartDishes: List<ItemOfFood> = emptyList(),
    toastFlow: Flow<String>,
    finalPrice: Int,
    orderState: OrderState
) {

     val scrollState = rememberScrollState()
     val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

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
         Scaffold(
             modifier = Modifier
                 .fillMaxSize()
                 .nestedScroll(scrollBehavior.nestedScrollConnection),
             topBar = {
                 TopAppBar(
                     title = {
                         Row(
                             modifier = Modifier.fillMaxWidth(),
                             verticalAlignment = Alignment.CenterVertically,
                             horizontalArrangement = Arrangement.Center
                         ) {
                             Image(
                                 modifier = Modifier
                                     .clip(MaterialTheme.shapes.large)
                                     .height(50.dp),
                                 painter = painterResource(R.drawable.ic_pizza_slice),
                                 contentDescription = null
                             )
                             Spacer(modifier = Modifier.width(6.dp))
                             Text(
                                 text = "Меню FURNELLA",
                                 color = colorResource(R.color.mainTextColor),
                                 fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                                 fontWeight = FontWeight.W600
                             )
                         }
                     },
                     navigationIcon = {
                         IconButton(onClick = {/*TODO*/ }) {
                             Icon(
                                 imageVector = Icons.Default.Menu,
                                 contentDescription = null,
                                 modifier = Modifier.size(28.dp)
                             )
                         }
                     },
                     actions = {
                         IconButton(onClick = {/*TODO*/ }) {
                             Icon(
                                 imageVector = Icons.Default.AccountCircle,
                                 contentDescription = null,
                                 modifier = Modifier.size(28.dp)
                             )
                         }
                     },
                     colors = TopAppBarColors(
                         containerColor = colorResource(R.color.white),
                         scrolledContainerColor = colorResource(R.color.white),
                         navigationIconContentColor = colorResource(R.color.black),
                         titleContentColor = colorResource(R.color.white),
                         actionIconContentColor = colorResource(R.color.black)
                     ),
                     scrollBehavior = scrollBehavior
                 )
             }
         ) { innerPadding ->
             Box(
                 modifier = Modifier
                     .fillMaxSize()
                     .background(colorResource(R.color.white))
             ) {
                 Column(
                     modifier = Modifier
                         .fillMaxSize()
                         .verticalScroll(scrollState),
                     horizontalAlignment = Alignment.CenterHorizontally
                 ) {
                     Spacer(modifier = Modifier.height(innerPadding.calculateTopPadding()))
                     Spacer(modifier = Modifier.height(20.dp))
                     repeat(menu.size) { index ->
                         FoodCard(
                             itemOfFood = menu[index],
                             onClick = { currentDish = it }
                         )
                         Spacer(modifier = Modifier.height(20.dp))
                     }
                 }
             }
         }

         BottomActionButton(
             itemsOfFood = cartDishes,
             onAddClick = { event(HomeScreenEvents.OnCartAddClicked(it)) },
             onRemoveClick = { event(HomeScreenEvents.OnCartRemoveClicked(it)) },
             finalPrice = finalPrice,
             event = event,
             orderState = orderState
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