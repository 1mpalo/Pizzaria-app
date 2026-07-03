package com.example.pizzeriaapp.features.authentication.presentation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.example.pizzeriaapp.features.authentication.presentation.common.shimmerEffect
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.features.ui.theme.gradientColors

@Composable
fun WelcomingScreen(
    onNavigateToLogin:() -> Unit,
    onNavigateToRegistration:() -> Unit
) {

    val gradient = gradientColors

    Box(
        modifier = Modifier
            .fillMaxSize()
            .shimmerEffect(gradient),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .fillMaxHeight(0.3f),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(20.dp),
            shape = MaterialTheme.shapes.extraLarge
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    color = MaterialTheme.colorScheme.onBackground,
                    text = "Добро пожаловать в FURNELLA",
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    lineHeight = 1.2.em
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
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
                    CustomButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.45f),
                        text = "Войти",
                        shape = MaterialTheme.shapes.large,
                        onClick = { onNavigateToLogin() }
                    )
                    Spacer(modifier = Modifier.weight(0.05f))
                    OutlinedButton(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.45f),
                        shape = MaterialTheme.shapes.large,
                        onClick = { onNavigateToRegistration() }
                    ) {
                        Box(modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center) {
                            Text(
                                text = "Зарегистрироваться",
                                color = MaterialTheme.colorScheme.onBackground,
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

    }
}