package com.example.pizzeriaapp.features.authentication.presentation

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.getGradientColors


@Composable
fun LoginScreen() {

    val gradient = getGradientColors()
    var text: String = ""

    Box(
        modifier = Modifier
            .fillMaxSize()
            .shimmerEffect(gradient),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(20.dp),
            colors = CardDefaults.cardColors(containerColor = colorResource(R.color.white))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    color = colorResource(R.color.mainTextColor),
                    text = "Вход в систему",
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .height(36.dp)
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .border(
                            width = 0.6.dp,
                            color = Color.Gray,
                            shape = MaterialTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = text,
                        onValueChange = { },
                        textStyle = LocalTextStyle.current.copy(
                            color = if (text.isNotEmpty())
                                colorResource(R.color.mainTextColor)
                            else
                                Color.Black.copy(alpha = 0.4f),
                            fontSize = MaterialTheme.typography.titleSmall.fontSize,
                        ),
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (text.isEmpty()) {
                                    Text(
                                        text = "Email",
                                        color = Color.Black.copy(alpha = 0.4f),
                                        fontSize = MaterialTheme.typography.titleSmall.fontSize
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .height(36.dp)
                        .fillMaxWidth()
                        .clip(MaterialTheme.shapes.medium)
                        .border(
                            width = 0.6.dp,
                            color = Color.Gray,
                            shape = MaterialTheme.shapes.medium
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    BasicTextField(
                        value = text,
                        onValueChange = {},
                        textStyle = LocalTextStyle.current.copy(
                            color = if(text.isNotEmpty())
                                colorResource(R.color.mainTextColor)
                            else
                                Color.Black.copy(alpha = 0.4f),
                            fontSize = MaterialTheme.typography.titleSmall.fontSize
                        ),
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                if (text.isEmpty()) {
                                    Text(
                                        text = "Пароль",
                                        color = Color.Black.copy(alpha = 0.4f),
                                        fontSize = MaterialTheme.typography.titleSmall.fontSize
                                    )
                                }
                                innerTextField()
                            }

                        }
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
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
            }
        }
    }
}

@Composable
@Preview
fun LoginScreenPreview() {
    PizzeriaAppTheme {
        LoginScreen()
    }
}