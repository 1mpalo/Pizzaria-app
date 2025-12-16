package com.example.pizzeriaapp.features.owner_home.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.common.OrderCard
import com.example.pizzeriaapp.features.owner_home.common.OrderDetailsOverlay
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import kotlinx.coroutines.flow.Flow

@Composable
fun OwnerHomeScreen(
    event: (OwnerHomeScreenEvents) -> Unit,
    orders: List<OrderState>,
    toastFlow: Flow<String>
) {

    var currentOrder by remember {
        mutableStateOf<OrderState?>(null)
    }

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
        modifier = Modifier
            .fillMaxSize()
    ){
        CustomScaffold(logOut = { event(OwnerHomeScreenEvents.OnLogOutClicked) }) {
            Column {
                repeat(orders.size) { index ->
                    OrderCard(
                        isOrderAccepted = orders[index].status,
                        orderState = orders[index],
                        onClick = { currentOrder = it }
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }

        currentOrder?.let {
            OrderDetailsOverlay(
                event = event,
                state = it,
                onDismiss = {currentOrder = null}
            )
        }
    }
}

@Composable
@Preview
private fun OwnerHomeScreenPreview() {
    PizzeriaAppTheme {
        //OwnerHomeScreen()
    }
}