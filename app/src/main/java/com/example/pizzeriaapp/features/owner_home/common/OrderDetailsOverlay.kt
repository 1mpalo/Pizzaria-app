package com.example.pizzeriaapp.features.owner_home.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.features.ui.theme.ApprovalGreen

@Composable
fun OrderDetailsOverlay(
    onAcceptOrderClicked: (OrderState) -> Unit,
    onDeclineOrderClicked: (OrderState) -> Unit,
    onFinishOrderClicked: (OrderState) -> Unit,
    state: OrderState,
    onDismiss: () -> Unit
) {
    var showDialog by remember { mutableStateOf(DialogStatus.NONE) }
    val visibleState = remember { MutableTransitionState(false) }
    val scroll = rememberScrollState()

    LaunchedEffect(Unit) {
        visibleState.targetState = true
    }

    LaunchedEffect(visibleState.isIdle, visibleState.currentState) {
        if (visibleState.isIdle && !visibleState.currentState) {
            onDismiss()
        }
    }

    val closeOverlay = {
        visibleState.targetState = false
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(0.6f))
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    closeOverlay()
                })
            },
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visibleState = visibleState,
            enter = scaleIn(animationSpec = tween(250)),
            exit = scaleOut(animationSpec = tween(150))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.88f)
                    .fillMaxHeight(0.55f)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surface)
                    .pointerInput(Unit) {
                        detectTapGestures(onTap = {})
                    }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Заказ",
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = MaterialTheme.typography.displaySmall.fontSize,
                        fontWeight = FontWeight.W500
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f, fill = false)
                            .padding(16.dp)
                            .verticalScroll(scroll),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        TextInfoRow(label = "Имя", value = state.name)
                        TextInfoRow(label = "Номер", value = state.phoneNumber)
                        TextInfoRow(label = "Адрес", value = state.adress)

                        Text(
                            text = "Блюда:",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = MaterialTheme.typography.titleLarge.fontSize,
                            fontWeight = FontWeight(450)
                        )

                        state.dishes.forEachIndexed { index, dish ->
                            Text(
                                text = "${index + 1}) ${dish.name} - ${dish.quantity} шт.",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = MaterialTheme.typography.titleLarge.fontSize * 0.8,
                                fontWeight = FontWeight(450)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Сумма: ${state.price} MDL",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = MaterialTheme.typography.titleLarge.fontSize,
                            fontWeight = FontWeight(450)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (state.status == OrderStatus.PENDING) {
                            CustomButton(
                                modifier = Modifier.weight(1f).height(50.dp),
                                text = "Отклонить",
                                shape = MaterialTheme.shapes.extraLarge,
                                contentColor = MaterialTheme.colorScheme.error,
                                containerColor = MaterialTheme.colorScheme.error,
                                onClick = { showDialog = DialogStatus.REJECT }
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            CustomButton(
                                modifier = Modifier.weight(1f).height(50.dp),
                                text = "Принять",
                                shape = MaterialTheme.shapes.extraLarge,
                                contentColor = ApprovalGreen,
                                containerColor = ApprovalGreen,
                                onClick = { showDialog = DialogStatus.ACCEPT }
                            )
                        } else {
                            CustomButton(
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                                text = "Доставлено",
                                shape = MaterialTheme.shapes.extraLarge,
                                onClick = { showDialog = DialogStatus.DELIVERED }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showDialog != DialogStatus.NONE) {
        val dialogText = when (showDialog) {
            DialogStatus.ACCEPT -> "принять заказ"
            DialogStatus.REJECT -> "отклонить заказ"
            DialogStatus.DELIVERED -> "подтвердить доставку заказа"
            else -> ""
        }

        CustomAlertDialog(
            onDismissRequest = { showDialog = DialogStatus.NONE },
            onConfirmClicked = {
                when (showDialog) {
                    DialogStatus.ACCEPT -> onAcceptOrderClicked(state)
                    DialogStatus.REJECT -> onDeclineOrderClicked(state)
                    DialogStatus.DELIVERED -> onFinishOrderClicked(state)
                    else -> {}
                }
                showDialog = DialogStatus.NONE
                closeOverlay()
            },
            onDismissClicked = { showDialog = DialogStatus.NONE },
            text = dialogText
        )
    }
}

enum class DialogStatus {
    NONE,
    ACCEPT,
    REJECT,
    DELIVERED
}

@Composable
fun TextInfoRow(label: String, value: String) {
    Text(
        text = "$label: $value",
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = MaterialTheme.typography.titleLarge.fontSize,
        fontWeight = FontWeight(450)
    )
}