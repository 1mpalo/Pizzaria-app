package com.example.pizzeriaapp.features.owner_home.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.owner_home.OwnerHomeScreenEvents
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.util.Constants.EXPAND_SCALE_TIME
import kotlinx.coroutines.delay

@Composable
fun OrderDetailsOverlay(
    event: (OwnerHomeScreenEvents) -> Unit,
    state: OrderState,
    onDismiss: () -> Unit
) {
    var showDialog by remember {
        mutableStateOf(DialogStatus.NONE)
    }

    val scroll = rememberScrollState()
    var toExpand by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (toExpand) 1f else 0f,
        animationSpec = tween(EXPAND_SCALE_TIME)
    )

    LaunchedEffect(Unit) {
        toExpand = true
    }

    LaunchedEffect(toExpand) {
        if (!toExpand) {
            delay(EXPAND_SCALE_TIME.toLong())
            onDismiss()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(0.6f * scale))
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    toExpand = false
                })
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.88f * scale)
                .fillMaxHeight(0.55f * scale)
                .clip(MaterialTheme.shapes.extraLarge)
                .background(colorResource(R.color.white))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Заказ",
                    color = colorResource(R.color.mainTextColor),
                    fontSize = MaterialTheme.typography.displaySmall.fontSize * scale,
                    fontWeight = FontWeight.W500
                )
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Имя: ${state.name}",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.titleLarge.fontSize * scale,
                        fontWeight = FontWeight(450)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Номер: ${state.phoneNumber}",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.titleLarge.fontSize * scale,
                        fontWeight = FontWeight(450)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Адресс: ${state.adress}",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.titleLarge.fontSize * scale,
                        fontWeight = FontWeight(450)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Позиции:",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.titleLarge.fontSize * scale,
                        fontWeight = FontWeight(450)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Column (
                        modifier = Modifier
                            .heightIn(0.dp, 80.dp)
                            .verticalScroll(scroll)
                    ){
                        repeat(state.dishes.size) { dish ->
                            Text(
                                text = "${dish+1}) ${state.dishes[dish].name} ${state.dishes[dish].quantity}x",
                                color = colorResource(R.color.mainTextColor),
                                fontSize = MaterialTheme.typography.titleLarge.fontSize * scale * 0.8,
                                fontWeight = FontWeight(450)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Сумма: ${state.price} MDL",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.titleLarge.fontSize * scale,
                        fontWeight = FontWeight(450)
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ){
                            if(state.status == OrderStatus.PENDING) {
                                CustomButton(
                                    modifier = Modifier.weight(0.4f),
                                    text = "Отклонить",
                                    height = 55.dp,
                                    shape = MaterialTheme.shapes.extraLarge,
                                    color = colorResource(R.color.decliningRed),
                                    onClick = {
                                        showDialog = DialogStatus.REJECT
                                    }
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                CustomButton(
                                    modifier = Modifier.weight(0.4f),
                                    text = "Принять",
                                    height = 55.dp,
                                    shape = MaterialTheme.shapes.extraLarge,
                                    color = colorResource(R.color.approvalGreen),
                                    onClick = {
                                        showDialog = DialogStatus.ACCEPT
                                    }
                                )
                            } else {
                                CustomButton(
                                    modifier = Modifier.weight(0.4f),
                                    text = "Доставлено",
                                    height = 55.dp,
                                    shape = MaterialTheme.shapes.extraLarge,
                                    onClick = {
                                        showDialog = DialogStatus.DELIVERED
                                    }
                                )
                            }

                            if(showDialog != DialogStatus.NONE){
                                when(showDialog){
                                    DialogStatus.NONE -> TODO()
                                    DialogStatus.ACCEPT -> {
                                        CustomAlertDialog(
                                            onDismissRequest = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            onConfirmClicked = {
                                                event(OwnerHomeScreenEvents.OnAcceptOrderClicked(state))
                                                showDialog = DialogStatus.NONE
                                                toExpand = false
                                            },
                                            onDismissClicked = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            text = "принять заказ"
                                        )

                                    }
                                    DialogStatus.REJECT -> {
                                        CustomAlertDialog(
                                            onDismissRequest = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            onConfirmClicked = {
                                                event(OwnerHomeScreenEvents.OnDeclineOrderClicked(state))
                                                showDialog = DialogStatus.NONE
                                                toExpand = false
                                            },
                                            onDismissClicked = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            text = "отклонить заказ"
                                        )
                                    }
                                    DialogStatus.DELIVERED -> {
                                        CustomAlertDialog(
                                            onDismissRequest = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            onConfirmClicked = {
                                                event(
                                                    OwnerHomeScreenEvents.OnFinishOrderClicked(
                                                        state
                                                    )
                                                )
                                                showDialog = DialogStatus.NONE
                                                toExpand = false
                                            },
                                            onDismissClicked = {
                                                showDialog = DialogStatus.NONE
                                            },
                                            text = "подтвердить доставку заказа"
                                        )
                                    }

                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

enum class DialogStatus {
    NONE,
    ACCEPT,
    REJECT,
    DELIVERED
}