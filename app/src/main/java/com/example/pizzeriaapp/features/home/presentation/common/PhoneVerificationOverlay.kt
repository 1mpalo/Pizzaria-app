package com.example.pizzeriaapp.features.home.presentation.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme

@Composable
fun PhoneVerificationOverlay(
    smsCode: String,
    onClick: () -> Unit,
    onSmsCodeChange: (smsCode: String) -> Unit
) {
    val visibleState = remember {
        MutableTransitionState(false)
    }

    LaunchedEffect(Unit) {
        visibleState.targetState = true
    }

    AnimatedVisibility(
        visibleState = visibleState,
        enter = scaleIn(animationSpec = tween(250)),
        exit = scaleOut(animationSpec = tween(150)),
    ){
        Box(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .fillMaxHeight(0.48f)
                .clip(MaterialTheme.shapes.extraLarge)
                .background(MaterialTheme.colorScheme.surface)
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Введите код из СМС",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = MaterialTheme.typography.titleLarge.fontSize,
                    fontWeight = FontWeight.W400
                )
                Spacer(modifier = Modifier.height(15.dp))
                CustomTextField(
                    text = smsCode,
                    modifier = Modifier.height(40.dp),
                    onValueChange = { onSmsCodeChange(it) },
                    enablePlaceholder = false,
                    placeholder = ""
                )
                Spacer(modifier = Modifier.height(15.dp))
                CustomButton(
                    text = "Подтвердить",
                    modifier = Modifier
                        .height(50.dp)
                        .width(180.dp),
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = onClick
                )
            }
        }
    }
}


@Composable
@Preview
fun PhoneVerificationPreview() {
    PizzeriaAppTheme() {

         { }
    }
}