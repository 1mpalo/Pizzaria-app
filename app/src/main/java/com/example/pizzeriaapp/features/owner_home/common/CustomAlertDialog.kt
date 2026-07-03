package com.example.pizzeriaapp.features.owner_home.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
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
            Text(
                text = "Вы уверены, что хотите $text?",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = MaterialTheme.typography.titleLarge.fontSize,
                fontWeight = FontWeight.W500,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        },
        confirmButton = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CustomButton(
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp),
                    text = "Нет",
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = onDismissClicked
                )
                CustomButton(
                    modifier = Modifier
                        .weight(1f)
                        .height(45.dp),
                    text = "Да",
                    shape = MaterialTheme.shapes.extraLarge,
                    onClick = onConfirmClicked
                )
            }
        },
        dismissButton = {},
        containerColor = MaterialTheme.colorScheme.surface
    )
}