package com.example.pizzeriaapp.features.authentication.presentation

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontVariation.width
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants
import com.example.pizzeriaapp.util.Constants.getGradientColors

@Composable
fun WelcomingScreen() {

    val gradient = getGradientColors()

    Box(modifier = Modifier
        .fillMaxSize()
        .shimmerEffect(gradient),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .fillMaxHeight(0.3f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(20.dp),
            shape = MaterialTheme.shapes.extraLarge
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    color = colorResource(R.color.mainTextColor),
                    text = "Добро пожаловать в FURNELLA",
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    lineHeight = 1.2.em
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    color = Color.Gray,
                    text = "Пожалуйста войдите в свой аккаунт или создайте новый",
                    fontSize = MaterialTheme.typography.labelSmall.fontSize,
                    fontWeight = FontWeight.W500,
                    textAlign = TextAlign.Center,
                    lineHeight = 1.2.em
                )
                Spacer(modifier = Modifier.height(20.dp))
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.4f),
                        shape = MaterialTheme.shapes.large,
                        colors = ButtonColors(
                            containerColor = colorResource(R.color.mainTextColor),
                            contentColor = colorResource(R.color.mainTextColor),
                            disabledContentColor = colorResource(R.color.mainTextColor),
                            disabledContainerColor = colorResource(R.color.mainTextColor)
                        ),
                        onClick = {}
                    ) {
                        Box(modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center) {
                            Text(
                                text = "Войти",
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    Spacer(modifier = Modifier.weight(0.05f))
                    OutlinedButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.4f),
                        shape = MaterialTheme.shapes.large,
                        onClick = {}
                    ) {
                        Box(modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center) {
                            Text(
                                text = "Зарегестрироваться",
                                color = colorResource(R.color.mainTextColor),
                                textAlign = TextAlign.Center,
                                fontWeight = FontWeight.W600
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
@Preview
private fun WelcomingScreenPreview(){
    PizzeriaAppTheme {
        WelcomingScreen()
    }
}