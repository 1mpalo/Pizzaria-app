package com.example.pizzeriaapp.features.home.presentation.common

import android.widget.Toast
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.OrderState
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.EXPAND_SCALE_TIME
import com.example.pizzeriaapp.util.Constants.SCALE_BUTTON_TIME
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomActionButton(
    itemsOfFood: List<ItemOfFood>,
    onAddClick: (ItemOfFood) -> Unit,
    onRemoveClick: (ItemOfFood) -> Unit,
    event: (HomeScreenEvents) -> Unit,
    orderState: OrderState,
    finalPrice: Int,
    isPhoneNumberVerified: Boolean,
    smsCode: String,
    toastFlow: Flow<String>,
    infoFlow: Flow<Boolean>
) {

    var expanded by remember { mutableStateOf(false) }
    var toExpand by remember { mutableStateOf(false) }
    var isButtonClicked by remember { mutableStateOf(false) }
    var isBottomSheetVisible by remember { mutableStateOf(false) }

    val scroll = rememberScrollState()

    var emptyList by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if(toExpand) 1f else 0f,
        animationSpec = tween(EXPAND_SCALE_TIME)
    )

    val scaleButton by animateFloatAsState(
        targetValue = if(isButtonClicked) 0.9f else 1f,
        animationSpec = tween(SCALE_BUTTON_TIME)
    )

    LaunchedEffect(toExpand) {
        if(toExpand) {
            expanded = true
            delay(EXPAND_SCALE_TIME.toLong())
        } else {
            delay(EXPAND_SCALE_TIME.toLong())
            expanded = false
        }
    }

    LaunchedEffect(isButtonClicked) {
        if(isButtonClicked) {
            delay(SCALE_BUTTON_TIME.toLong())
            isButtonClicked = false
            toExpand = true
        }
    }

    val context = LocalContext.current
    LaunchedEffect(emptyList) {
        if(emptyList) {
            Toast.makeText(
                context,
                "Корзина пуста",
                Toast.LENGTH_SHORT
            ).show()
            emptyList = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        Box (
            modifier = Modifier.size(80.dp),
            contentAlignment = Alignment.Center
        ) {
            FloatingActionButton(
                modifier = Modifier.fillMaxSize(scaleButton),
                onClick = {
                    if (!itemsOfFood.isEmpty()) {
                        isButtonClicked = true
                    } else {
                        emptyList = true
                    }
                },
                containerColor = colorResource(R.color.mainTextColor),
                shape = RoundedCornerShape(30.dp),
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 12.dp
                )
            ) {
                Icon(
                    modifier = Modifier.size(30.dp * scaleButton),
                    painter = painterResource(R.drawable.ic_shopping_cart),
                    tint = colorResource(R.color.white),
                    contentDescription = null
                )
            }
        }
    }

    //Cart
    if(expanded) {
        if(itemsOfFood.isEmpty()) toExpand = false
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
                    .fillMaxHeight(0.7f * scale)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(colorResource(R.color.white))
                    .verticalScroll(scroll)
            ) {
                Column (
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Корзина",
                        color = colorResource(R.color.mainTextColor),
                        fontSize = MaterialTheme.typography.displaySmall.fontSize * scale,
                        fontWeight = FontWeight.W500
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    repeat(itemsOfFood.size) { count ->
                        CartDishCard(
                            onAddClick = { onAddClick(itemsOfFood[count]) },
                            onRemoveClick = { onRemoveClick(itemsOfFood[count]) },
                            itemOfFood = itemsOfFood[count],
                            scale = scale
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                    }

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
                            color = colorResource(R.color.mainTextColor),
                            fontSize = MaterialTheme.typography.displaySmall.fontSize * 0.7f * scale ,
                            fontWeight = FontWeight.W500
                        )
                        Text(
                            text = "$finalPrice MDL",
                            color = colorResource(R.color.priceColor),
                            fontSize = MaterialTheme.typography.displaySmall.fontSize * 0.65f * scale ,
                            fontWeight = FontWeight.W500
                        )
                    }

                    Spacer(modifier = Modifier.height(26.dp))

                    CustomButton(
                        modifier = Modifier
                            .fillMaxWidth(0.8f * scale),
                        height = 55.dp,
                        text = "Оформить заказ",
                        shape = MaterialTheme.shapes.extraLarge,
                        fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                        onClick = {
                            isBottomSheetVisible = true
                        }
                    )
                }
            }

            if(isBottomSheetVisible) {
                CheckOutBottomSheet(
                    onDismissRequest = { isBottomSheetVisible = false },
                    finalPrice = finalPrice,
                    event = event,
                    state = orderState,
                    isPhoneNumberVerified = isPhoneNumberVerified,
                    smsCode = smsCode,
                    infoFlow = infoFlow
                )
            }
        }
    }
}

@Composable
fun DashedDivider(
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .height(1.dp),
    color: Color = Color.Black.copy(alpha = 0.7f),
) {
    Canvas(modifier = modifier.padding(horizontal = 24.dp)) {
        drawLine(
            color = color,
            start = Offset(0f, size.height / 2),
            end = Offset(size.width, size.height / 2),
            strokeWidth = size.height,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(30f, 30f), 0f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BottomActionButtonPreview() {
    PizzeriaAppTheme {

    }
}