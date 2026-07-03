package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.domain.HomeScreenState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood

@Composable
fun CartOverlay(
    homeState: HomeScreenState,
    onAddClicked: (ItemOfFood) -> Unit,
    onRemoveClicked: (ItemOfFood) -> Unit,
    onDismiss: () -> Unit,
    onContinueClick: () -> Unit,
) {

    val visibleState = remember { MutableTransitionState(false) }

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
                detectTapGestures(onTap = { closeOverlay() })
            },
        contentAlignment = Alignment.Center
    ) {
        AnimatedVisibility(
            visibleState = visibleState,
            enter = scaleIn(animationSpec = tween(250)),
            exit = scaleOut(animationSpec = tween(150)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.88f)
                    .fillMaxHeight(0.7f)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surface)
                    .pointerInput(Unit) { detectTapGestures(onTap = {}) }
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Корзина",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = MaterialTheme.typography.displaySmall.fontSize,
                            fontWeight = FontWeight.W500
                        )

                        Spacer(modifier = Modifier.height(24.dp))
                    }

                    items(
                        items = homeState.cartDishes,
                        key = { it.name }
                    ) { dish ->
                        CartDishCard(
                            onAddClick = { onAddClicked(dish) },
                            onRemoveClick = { onRemoveClicked(dish) },
                            itemOfFood = dish
                        )
                    }


                    item {
                        Spacer(modifier = Modifier.height(50.dp))

                        DashedDivider()

                        Spacer(modifier = Modifier.height(26.dp))

                        Row(
                            modifier = Modifier
                                .fillMaxWidth(0.8f),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Итоговая цена:",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontSize = MaterialTheme.typography.displaySmall.fontSize * 0.7f,
                                fontWeight = FontWeight.W500
                            )
                            Text(
                                text = "${homeState.finalPrice} MDL",
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = MaterialTheme.typography.displaySmall.fontSize * 0.65f,
                                fontWeight = FontWeight.W500
                            )
                        }

                        Spacer(modifier = Modifier.height(26.dp))

                        CustomButton(
                            modifier = Modifier
                                .fillMaxWidth(0.8f)
                                .height(55.dp),
                            text = "Оформить заказ",
                            shape = MaterialTheme.shapes.extraLarge,
                            fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                            onClick = {
                                onContinueClick()
                            }
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }
    }
}


@Composable
fun DashedDivider(
    modifier: Modifier = Modifier,
    color: Color = Color.Black.copy(alpha = 0.7f),
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .padding(horizontal = 24.dp)
    ) {
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = size.height,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(30f, 30f), 0f)
        )
    }
}
