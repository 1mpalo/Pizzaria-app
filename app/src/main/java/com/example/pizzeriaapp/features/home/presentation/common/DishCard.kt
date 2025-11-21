package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.common.asPainter
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme

@Composable
fun FoodCard(
    itemOfFood: ItemOfFood,
    onClick: (ItemOfFood) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(110.dp)
            .clickable { onClick(itemOfFood) },
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(R.color.white)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 8.dp)
                .background(colorResource(R.color.white)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                modifier = Modifier
                    .fillMaxHeight(0.8f)
                    .fillMaxWidth(0.4f)
                    .clip(MaterialTheme.shapes.extraLarge),
                painter = itemOfFood.painter.asPainter(),
                contentDescription = null,
                contentScale = ContentScale.Crop
            )
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.65f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = itemOfFood.name,
                        color = colorResource(R.color.mainTextColor),
                        fontWeight = FontWeight.W500,
                        fontSize = 20.sp,
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.65f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${itemOfFood.price} MDL",
                        color = colorResource(R.color.priceColor),
                        fontWeight = FontWeight.W400,
                        fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun FoodCardPreview() {
    PizzeriaAppTheme {

    }
}