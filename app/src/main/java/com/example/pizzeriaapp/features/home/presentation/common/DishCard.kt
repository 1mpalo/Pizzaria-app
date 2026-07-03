package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.home.domain.ItemOfFood
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme

@Composable
fun FoodCard(
    itemOfFood: ItemOfFood,
    onClick: (ItemOfFood) -> Unit
) {
    Card(
        onClick = { onClick(itemOfFood) },
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .height(110.dp),
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                modifier = Modifier
                    .fillMaxHeight(0.8f)
                    .fillMaxWidth(0.4f)
                    .clip(MaterialTheme.shapes.extraLarge),
                model = itemOfFood.imageRes,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.ic_launcher_foreground)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = itemOfFood.name,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.W500,
                    fontSize = 20.sp,
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "${itemOfFood.price} MDL",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.W400,
                    fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                    textAlign = TextAlign.Center
                )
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