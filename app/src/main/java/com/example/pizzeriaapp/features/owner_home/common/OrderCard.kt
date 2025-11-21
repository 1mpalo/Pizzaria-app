package com.example.pizzeriaapp.features.owner_home.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AlarmOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.owner_home.domain.OrderState
import com.example.pizzeriaapp.features.owner_home.domain.OrderStatus
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.EXPAND_SCALE_TIME
import kotlinx.coroutines.delay

@Composable
fun OrderCard(
    isOrderAccepted: OrderStatus,
    orderState: OrderState,
    onClick: (OrderState) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(140.dp)
            .clickable {
                onClick(orderState)
            },
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        )
    ) {
        Row(
           modifier = Modifier
               .fillMaxSize()
               .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.6f),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Имя: ${orderState.name}",
                    color = colorResource(R.color.mainTextColor),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    fontWeight = FontWeight.W400
                )
                Text(
                    text = "Номер: ${orderState.phoneNumber}",
                    color = colorResource(R.color.mainTextColor),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    fontWeight = FontWeight.W400
                )
                Text(
                    text = "Адресс: ${orderState.adress}",
                    color = colorResource(R.color.mainTextColor),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    fontWeight = FontWeight.W400
                )
                Text(
                    text = "Сумма: ${orderState.price} MDL",
                    color = colorResource(R.color.mainTextColor),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    fontWeight = FontWeight.W400
                )
            }
            Spacer(modifier = Modifier.width(30.dp))
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                if (isOrderAccepted == OrderStatus.ACCEPTED) {
                    Icon(
                        modifier = Modifier.size(75.dp),
                        imageVector = Icons.Default.AlarmOn,
                        contentDescription = null,
                        tint = colorResource(R.color.approvalGreen)
                    )
                } else {
                    Icon(
                        modifier = Modifier.size(75.dp),
                        imageVector = Icons.Default.Schedule,
                        contentDescription = null,
                        tint = Color.LightGray
                    )
                }
            }
        }
    }

}

@Composable
@Preview
private fun OwnerHomeScreenPreview1() {
    PizzeriaAppTheme {
        //OrderCard()
    }
}