package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.common.asPainter
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.EXPAND_SCALE_TIME
import com.example.pizzeriaapp.util.Constants.SCALE_BUTTON_TIME
import kotlinx.coroutines.delay

@Composable
fun DishDetailsOverlay (
    itemOfFood: ItemOfFood,
    onDismiss: () -> Unit,
    onClick: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    var isButtonClicked by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(EXPAND_SCALE_TIME)
    )

    LaunchedEffect(Unit) {
        visible = true
    }

    LaunchedEffect(visible) {
        if(!visible) {
            delay(EXPAND_SCALE_TIME.toLong())
            onDismiss()
        }
    }

    LaunchedEffect(isButtonClicked) {
        if(isButtonClicked) {
            delay(SCALE_BUTTON_TIME.toLong())
            onClick()
            isButtonClicked = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f * scale))
            .pointerInput(Unit) {
                detectTapGestures(onTap = {
                    visible = false
                })
            },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.8f * scale)
                .fillMaxHeight(0.48f * scale)
                .clip(MaterialTheme.shapes.extraLarge)
                .background(Color.White)
                .padding(20.dp*scale)
                .pointerInput(Unit) {}
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    modifier = Modifier
                        .fillMaxWidth(scale)
                        .fillMaxHeight(0.35f * scale)
                        .clip(MaterialTheme.shapes.extraLarge),
                    painter = itemOfFood.painter.asPainter(),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(18.dp*scale))
                Text(
                    text = itemOfFood.name,
                    color = colorResource(R.color.mainTextColor),
                    fontWeight = FontWeight.W600,
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize * scale
                )
                Spacer(modifier = Modifier.height(12.dp * scale))
                Text(
                    text = "${itemOfFood.price} MDL",
                    color = colorResource(R.color.priceColor),
                    fontWeight = FontWeight.W500,
                    fontSize = MaterialTheme.typography.titleLarge.fontSize * scale
                )
                Spacer(modifier = Modifier.height(20.dp * scale))
                Box(
                    modifier = Modifier.fillMaxWidth(scale),
                    contentAlignment = Alignment.TopStart
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(scale)
                    ){
                        Text(
                            text = "Описание:",
                            color = colorResource(R.color.mainTextColor),
                            fontWeight = FontWeight.W500,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize * scale
                        )
                        Text(
                            text = itemOfFood.description,
                            color = Color.Black.copy(alpha = 0.4f),
                            fontSize = MaterialTheme.typography.labelMedium.fontSize * scale,
                            lineHeight = 18.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(26.dp * scale))
                CustomButton(
                    text = "Добавить в корзину",
                    height = 55.dp * scale,
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = { onClick() }
                )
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