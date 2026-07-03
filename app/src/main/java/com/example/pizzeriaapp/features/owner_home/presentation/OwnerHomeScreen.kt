package com.example.pizzeriaapp.features.owner_home.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.pizzeriaapp.features.navigation.Screen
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
    effectFlow: Flow<UiEffect>,
    onNavigateTo: (Screen) -> Unit
) {

    var currentOrderId by remember {
        mutableStateOf<String?>(null)
    }

    val context = LocalContext.current
    LaunchedEffect(Unit) {
        effectFlow.collect { effect ->
            when (effect) {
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
        modifier = Modifier
            .fillMaxSize()
    ) {

        CustomScaffold(logOut = { event(OwnerHomeScreenEvents.OnLogOutClicked) }) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                items(
                    items = orders,
                    key = { it.orderId }
                ) { order ->
                    OrderCard(
                        orderState = order,
                        onClick = { currentOrderId = order.orderId }
                    )
                }
            }
        }
    }

    val activeOrder = orders.find { it.orderId == currentOrderId }

    activeOrder?.let {
        OrderDetailsOverlay(
            onAcceptOrderClicked = { currentOrder ->
                event(OwnerHomeScreenEvents.OnAcceptOrderClicked(currentOrder))
            },
            onDeclineOrderClicked = { currentOrder ->
                event(OwnerHomeScreenEvents.OnDeclineOrderClicked(currentOrder))
            },
            onFinishOrderClicked = { currentOrder ->
                event(OwnerHomeScreenEvents.OnFinishOrderClicked(currentOrder))
            },
            state = it,
            onDismiss = { currentOrderId = null }
        )
    }
}


@Composable
@Preview
private fun OwnerHomeScreenPreview() {
    PizzeriaAppTheme {
        //OwnerHomeScreen()
    }
}