package com.example.pizzeriaapp.features.owner_home.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.features.common.CustomButton

@Composable
fun CustomAlertDialog(
    onDismissRequest: () -> Unit,
    onConfirmClicked: () -> Unit,
    onDismissClicked: () -> Unit,
    text: String
) {
    AlertDialog(
        onDismissRequest = {
            onDismissRequest()
        },
        title = {
            Box (
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Вы уверены, что хотите $text?",
                    color = colorResource(R.color.mainTextColor),
                    fontSize = MaterialTheme.typography.titleLarge.fontSize,
                    fontWeight = FontWeight.W500
                )
            }
        },
        confirmButton = {
            CustomButton(
                width = 131.dp,
                text = "Да",
                height = 45.dp,
                shape = MaterialTheme.shapes.extraLarge,
                onClick = { onConfirmClicked() }
            )
        },
        dismissButton = {
            CustomButton(
                width = 131.dp,
                text = "Нет",
                height = 45.dp,
                shape = MaterialTheme.shapes.extraLarge,
                onClick = { onDismissClicked() }
            )
        },
        containerColor = Color.White
    )
}