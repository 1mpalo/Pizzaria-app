package com.example.pizzeriaapp.features.authentication.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.RegistrationScreenEvents
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.authentication.presentation.common.shimmerEffect
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.common.UiEffect
import com.example.pizzeriaapp.features.navigation.Screen
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getGradientColors
import kotlinx.coroutines.flow.Flow

@Composable
fun RegistrationScreen(
    state: AuthState,
    event: (RegistrationScreenEvents) -> Unit,
    effectFlow: Flow<UiEffect>,
    onNavigateTo: (Screen) -> Unit
) {

    val gradient = getGradientColors()
    val context = LocalContext.current

    LaunchedEffect(effectFlow) {
        effectFlow.collect { effect ->
            when(effect){
                is UiEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }
                is UiEffect.NavigateTo -> {
                    onNavigateTo(effect.screen)
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .shimmerEffect(gradient),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Регистрация",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                CustomTextField(
                    text = state.username,
                    modifier = Modifier.height(40.dp),
                    placeholder = "Имя",
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnUsernameChange(it)) }
                )

                Spacer(modifier = Modifier.height(10.dp))

                CustomTextField(
                    text = state.email,
                    modifier = Modifier.height(40.dp),
                    placeholder = "Email",
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnEmailChange(it)) }
                )

                Spacer(modifier = Modifier.height(10.dp))

                CustomTextField(
                    text = state.password,
                    modifier = Modifier.height(40.dp),
                    placeholder = "Пароль",
                    passwordField = true,
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnPasswordChange(it)) }
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (state.isLoading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(32.dp)
                    )
                } else {
                    CustomButton(
                        text = "Зарегистрироваться",
                        modifier = Modifier.fillMaxWidth().height(45.dp),
                        shape = MaterialTheme.shapes.large,
                        onClick = { event(RegistrationScreenEvents.OnRegistrationButtonClicked) }
                    )
                }
            }
        }
    }
}

@Composable
@Preview
fun RegistrationScreenPreview() {
    PizzeriaAppTheme {
        //RegistrationScreen()
    }
}