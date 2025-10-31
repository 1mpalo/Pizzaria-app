package com.example.pizzeriaapp.features.authentication.presentation.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.authentication.presentation.AuthState
import com.example.pizzeriaapp.features.authentication.presentation.RegistrationScreenEvents
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.authentication.presentation.common.shimmerEffect
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getGradientColors
import kotlinx.coroutines.flow.Flow

@Composable
fun RegistrationScreen(
    state: AuthState,
    event: (RegistrationScreenEvents) -> Unit,
    toastFlow: Flow<String>
) {

    val gradient = getGradientColors()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        toastFlow.collect { message ->
            Toast.makeText(
                context,
                message,
                Toast.LENGTH_SHORT
            ).show()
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
            colors = CardDefaults.cardColors(containerColor = colorResource(R.color.white))
        ) {
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Регистрация",
                    color = colorResource(R.color.mainTextColor),
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                CustomTextField(
                    text = state.username,
                    height = 40.dp,
                    placeholder = "Имя",
                    enablePlaceholder = true,
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnUsernameChange(it)) }
                )
                Spacer(modifier = Modifier.height(10.dp))
                CustomTextField(
                    text = state.email,
                    height = 40.dp,
                    placeholder = "Email",
                    enablePlaceholder = true,
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnEmailChange(it)) }
                )
                Spacer(modifier = Modifier.height(10.dp))
                CustomTextField(
                    text = state.password,
                    height = 40.dp,
                    placeholder = "Пароль",
                    enablePlaceholder = true,
                    singleLine = true,
                    onValueChange = { event(RegistrationScreenEvents.OnPasswordChange(it)) }
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(45.dp),
                    shape = MaterialTheme.shapes.large,
                    colors = ButtonColors(
                        containerColor = colorResource(R.color.mainTextColor),
                        contentColor = colorResource(R.color.mainTextColor),
                        disabledContentColor = colorResource(R.color.mainTextColor),
                        disabledContainerColor = colorResource(R.color.mainTextColor)
                    ),
                    onClick = { event(RegistrationScreenEvents.OnRegistrationButtonClicked) }
                ) {
                    Box(modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center) {
                        Text(
                            text = "Зарегестрироваться",
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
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