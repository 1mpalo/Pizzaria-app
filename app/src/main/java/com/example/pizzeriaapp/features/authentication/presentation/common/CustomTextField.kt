package com.example.pizzeriaapp.features.authentication.presentation.common

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    text: String,
    onValueChange: (String) -> Unit,
    shape: CornerBasedShape = MaterialTheme.shapes.medium,
    innerPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
    placeholder: String,
    enablePlaceholder: Boolean = true,
    fontSize: TextUnit = MaterialTheme.typography.titleSmall.fontSize,
    singleLine: Boolean = false,
    passwordField: Boolean = false
) {

    var isPasswordVisible by remember { mutableStateOf(false) }

    BasicTextField(
        value = text,
        onValueChange = { onValueChange(it) },
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(
                width = 0.6.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = shape
            ),
        textStyle = LocalTextStyle.current.copy(
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = fontSize
        ),
        singleLine = singleLine,
        visualTransformation = if(passwordField && !isPasswordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .padding(innerPadding),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (text.isEmpty() && enablePlaceholder) {
                        Text(
                            text = placeholder,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                            fontSize = fontSize
                        )
                    }
                    innerTextField()
                }
                if (passwordField) {
                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = { isPasswordVisible = !isPasswordVisible },
                        modifier = Modifier.size(24.dp),
                    ) {
                        Icon(
                            imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                            contentDescription = ""
                        )
                    }
                }
            }
        }
    )

}