package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme

@Composable
fun DishDetailsOverlay(
    itemOfFood: ItemOfFood,
    onDismiss: () -> Unit,
    onClick: () -> Unit
) {
    val visibleState = remember {
        MutableTransitionState(false)
    }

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
            .background(Color.Black.copy(alpha = 0.6f))
            .pointerInput(Unit) {
                detectTapGestures(onTap = { closeOverlay() })
            },
        contentAlignment = Alignment.Center,
    ) {
        AnimatedVisibility(
            visibleState = visibleState,
            enter = scaleIn(animationSpec = tween(250)),
            exit = scaleOut(animationSpec = tween(150)),
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .fillMaxHeight(0.5f)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(20.dp)
                    .animateEnterExit(
                        enter = scaleIn(
                            initialScale = 0.8f,
                            animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                        ),
                        exit = scaleOut(targetScale = 0.8f, animationSpec = tween(200))
                    )
                    .pointerInput(Unit) {
                        detectTapGestures()
                    }
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.35f)
                            .clip(MaterialTheme.shapes.extraLarge),
                        model = itemOfFood.imageRes,
                        contentDescription = null,
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Text(
                        text = itemOfFood.name,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.W600,
                        fontSize = MaterialTheme.typography.headlineSmall.fontSize
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "${itemOfFood.price} MDL",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.W500,
                        fontSize = MaterialTheme.typography.titleLarge.fontSize
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Описание:",
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.W500,
                                fontSize = MaterialTheme.typography.titleMedium.fontSize
                            )
                            Text(
                                text = itemOfFood.description,
                                color = Color.Black.copy(alpha = 0.4f),
                                fontSize = MaterialTheme.typography.labelMedium.fontSize,
                                lineHeight = 18.sp
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(26.dp))
                    CustomButton(
                        text = "Добавить в корзину",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = MaterialTheme.shapes.extraLarge,
                        onClick = {
                            onClick()
                            closeOverlay()
                        }
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun DishPreview() {
    PizzeriaAppTheme {

    }
}