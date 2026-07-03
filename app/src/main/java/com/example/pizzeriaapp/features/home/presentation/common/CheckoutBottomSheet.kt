package com.example.pizzeriaapp.features.home.presentation.common

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.features.authentication.presentation.common.CustomTextField
import com.example.pizzeriaapp.features.common.CustomButton
import com.example.pizzeriaapp.features.home.domain.HomeScreenState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CheckOutBottomSheet(
    homeState: HomeScreenState,
    onDismissRequest: () -> Unit,
    onOrderNameChanged: (String) -> Unit,
    onOrderPhoneNumberChanged: (String) -> Unit,
    onOrderAdressChanged: (String) -> Unit,
    onOrderClicked: () -> Unit
) {
    var showSmsDialog by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val isKeyboardOpen = WindowInsets.isImeVisible
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        containerColor = MaterialTheme.colorScheme.surface,
        sheetState = bottomSheetState,
        contentWindowInsets = { WindowInsets.ime },
        properties = ModalBottomSheetProperties(shouldDismissOnBackPress = false)
    ) {
        BackHandler(enabled = true) {
            if (isKeyboardOpen) {
                focusManager.clearFocus()
            } else if (showSmsDialog) {
                showSmsDialog = false
            } else {
                onDismissRequest()
            }
        }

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
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(16.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.6f)
                ) {
                    CustomTextField(
                        modifier = Modifier.weight(0.33f),
                        text = homeState.orderState.name,
                        enablePlaceholder = true,
                        placeholder = "Имя",
                        onValueChange = { onOrderNameChanged(it) },
                        innerPadding = PaddingValues(horizontal = 14.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    CustomTextField(
                        modifier = Modifier.weight(0.33f),
                        text = homeState.orderState.phoneNumber,
                        enablePlaceholder = true,
                        placeholder = "Номер телефона *",
                        onValueChange = { onOrderPhoneNumberChanged(it) },
                        innerPadding = PaddingValues(horizontal = 14.dp)
                    )
                    Text(
                        text = "* подтверждение только в первый раз",
                        fontSize = MaterialTheme.typography.bodySmall.fontSize,
                        color = Color.LightGray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    CustomTextField(
                        modifier = Modifier.weight(0.33f),
                        text = homeState.orderState.adress,
                        enablePlaceholder = true,
                        placeholder = "Адресс",
                        onValueChange = { onOrderAdressChanged(it) },
                        innerPadding = PaddingValues(horizontal = 14.dp)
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
                        color = MaterialTheme.colorScheme.onBackground,
                        fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.3f,
                        fontWeight = FontWeight.W500
                    )
                    Text(
                        text = "${homeState.finalPrice} MDL",
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = MaterialTheme.typography.titleMedium.fontSize * 1.3f,
                        fontWeight = FontWeight.W500
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                CustomButton(
                    text = "Заказать",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = onOrderClicked
                )
            }
        }
    }
}



