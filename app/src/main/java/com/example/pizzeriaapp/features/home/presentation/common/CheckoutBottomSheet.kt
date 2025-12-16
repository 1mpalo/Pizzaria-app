package com.example.pizzeriaapp.features.home.presentation.common

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.HomeScreenEvents
import com.example.pizzeriaapp.features.home.domain.OrderState
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CheckOutBottomSheet(
    onDismissRequest: () -> Unit,
    event: (HomeScreenEvents) -> Unit,
    state: OrderState,
    finalPrice: Int,
    isPhoneNumberVerified: Boolean,
    smsCode: String,
    infoFlow: Flow<Boolean>
) {
    var showSmsDialog by remember { mutableStateOf(false) }

    val infoMessage by infoFlow.collectAsState(initial = false)

    LaunchedEffect(Unit) {
        if (isPhoneNumberVerified) showSmsDialog = false
    }

    LaunchedEffect(infoMessage) {
        if (!isPhoneNumberVerified && infoMessage) {
            showSmsDialog = true
        }
    }

    val context = LocalContext.current
    val activity = context as Activity

    val focusManager = LocalFocusManager.current

    val isKeyboardOpen = WindowInsets.isImeVisible

    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    ModalBottomSheet(
        onDismissRequest = {
            onDismissRequest()
        },
        containerColor = Color.White,
        sheetState = bottomSheetState,
        contentWindowInsets = { WindowInsets.ime },
        properties = ModalBottomSheetProperties(
            shouldDismissOnBackPress = false
        )
    ) {
        BackHandler(enabled = true) {
            if (isKeyboardOpen) {
                focusManager.clearFocus()
            } else {
                onDismissRequest()
            }
        }

        if (showSmsDialog) {
            PhoneVerificationOverlay(
                smsCode = smsCode,
                onClick = {
                    event(
                        HomeScreenEvents.OnConfirmSmsCodeClicked(
                            state.phoneNumber,
                            smsCode
                        )
                    )
                },
                event = event
            )
        } else {
            Box(
                modifier = Modifier
                    .height(400.dp)
                    .fillMaxWidth()
                    .imePadding(),
                contentAlignment = Alignment.Center,

                ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Заказ",
                        fontWeight = FontWeight.W500,
                        fontSize = MaterialTheme.typography.displaySmall.fontSize,
                        color = colorResource(R.color.mainTextColor)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.6f)
                    ) {
                        CustomTextField(
                            modifier = Modifier.weight(0.33f),
                            text = state.name,
                            enablePlaceholder = true,
                            placeholder = "Имя",
                            onValueChange = { event(HomeScreenEvents.OnOrderNameChanged(it)) },
                            innerPadding = 14.dp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        CustomTextField(
                            modifier = Modifier.weight(0.33f),
                            text = state.phoneNumber,
                            enablePlaceholder = true,
                            placeholder = "Номер телефона *",
                            onValueChange = {
                                event(
                                    HomeScreenEvents.OnOrderPhoneNumberChanged(
                                        it
                                    )
                                )
                            },
                            innerPadding = 14.dp
                        )
                        Text(
                            text = "* подтверждение только в первый раз",
                            fontSize = MaterialTheme.typography.bodySmall.fontSize,
                            color = Color.LightGray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        CustomTextField(
                            modifier = Modifier.weight(0.33f),
                            text = state.adress,
                            enablePlaceholder = true,
                            placeholder = "Адресс",
                            onValueChange = { event(HomeScreenEvents.OnOrderAdressChanged(it)) },
                            innerPadding = 14.dp
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Итоговая цена: ",
                            color = colorResource(R.color.mainTextColor),
                            fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.3f,
                            fontWeight = FontWeight.W500
                        )
                        Text(
                            text = "$finalPrice MDL",
                            color = colorResource(R.color.priceColor),
                            fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.3f,
                            fontWeight = FontWeight.W500
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    CustomButton(
                        text = "Заказать",
                        height = 60.dp,
                        shape = MaterialTheme.shapes.extraLarge,
                        onClick = {
                            event(
                                HomeScreenEvents.OnOrderClicked(
                                    order = OrderState(
                                        name = state.name,
                                        adress = state.adress,
                                        phoneNumber = state.phoneNumber
                                    ),
                                    activity = activity
                                )
                            )
                        }
                    )
                }
            }
        }

    }

}



