package com.example.pizzeriaapp.features.home.presentation.common

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.common.asPainter

@Composable
fun CartDishCard(
    onAddClick: () -> Unit,
    onRemoveClick: () -> Unit,
    itemOfFood: ItemOfFood,
    scale: Float
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.8f * scale)
            .height(260.dp * scale),
        elevation = CardDefaults.cardElevation(20.dp),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(scale)
                .padding(12.dp * scale),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                modifier = Modifier
                    .clip(MaterialTheme.shapes.extraLarge)
                    .fillMaxWidth(0.9f * scale)
                    .fillMaxHeight(0.5f * scale),
                painter = itemOfFood.painter.asPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp * scale))

            Column(
                modifier = Modifier
                    .fillMaxWidth(0.85f * scale)
                    .fillMaxHeight(scale),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = itemOfFood.name,
                    color = colorResource(R.color.mainTextColor),
                    fontWeight = FontWeight(450),
                    fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.2 * scale
                )
                Spacer(modifier = Modifier.height(6.dp * scale))
                Text(
                    text = "${itemOfFood.price * itemOfFood.quantity} MDL",
                    color = colorResource(R.color.priceColor),
                    fontWeight = FontWeight.W400,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.1 * scale
                )
                Spacer(modifier = Modifier.height(14.dp * scale))
                Box(
                    modifier = Modifier
                        .fillMaxSize(scale),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxHeight(scale)
                            .fillMaxWidth(0.85f * scale)
                            .border(
                                width = 0.7.dp,
                                color = Color.Black,
                                shape = MaterialTheme.shapes.large
                            )
                            .padding(horizontal = 4.dp * scale),
                        horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                onRemoveClick()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Remove,
                                contentDescription = null
                            )
                        }
                        Text(
                            text = "${itemOfFood.quantity}",
                            color = colorResource(R.color.mainTextColor),
                            fontWeight = FontWeight.W400,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.1 * scale
                        )
                        IconButton(
                            onClick = {
                                onAddClick()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Add,
                                contentDescription = null
                            )
                        }
                    }
                }
            }

        }
    }
}