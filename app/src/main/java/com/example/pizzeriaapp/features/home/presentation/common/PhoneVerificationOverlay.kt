package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme
import com.example.pizzeriaapp.util.Constants.EXPAND_SCALE_TIME
import kotlinx.coroutines.delay

@Composable
fun PhoneVerificationOverlay(
    smsCode: String,
    onClick: (code: String) -> Unit,
    event: (HomeScreenEvents) -> Unit,
) {

    var visible by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(EXPAND_SCALE_TIME)
    )

    LaunchedEffect(Unit) {
        visible = true
    }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White.copy(alpha = 1 * scale))
            .pointerInput(Unit) {
                detectTapGestures(onTap = {

                })
            }
            .padding(top = 100.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f * scale)
                .fillMaxHeight(0.48f * scale)
                .clip(MaterialTheme.shapes.extraLarge)
                .background(colorResource(R.color.white))
                .padding(20.dp * scale),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Введите код из СМС",
                    color = colorResource(R.color.mainTextColor),
                    fontSize = MaterialTheme.typography.titleLarge.fontSize,
                    fontWeight = FontWeight.W400
                )
                Spacer(modifier = Modifier.height(15.dp))
                CustomTextField(
                    text = smsCode,
                    height = 40.dp,
                    onValueChange = { event(HomeScreenEvents.OnSmsCodeChanged(it)) },
                    enablePlaceholder = false,
                    placeholder = ""
                )
                Spacer(modifier = Modifier.height(15.dp))
                CustomButton(
                    text = "Подтвердить",
                    width = 180.dp,
                    height = 50.dp,
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = {
                        onClick(smsCode)
                    }
                )
            }
        }
    }
}

@Composable
@Preview
fun PhoneVerificationPreview() {
    PizzeriaAppTheme() {

    }
}