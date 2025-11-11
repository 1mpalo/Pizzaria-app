package com.example.pizzeriaapp.features.authentication.presentation.common

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.R

@Composable
fun CustomTextField(
    modifier: Modifier = Modifier,
    text: String,
    height: Dp = 0.dp,
    shape: CornerBasedShape = MaterialTheme.shapes.medium,
    innerPadding: Dp = 8.dp,
    placeholder: String,
    enablePlaceholder: Boolean,
    fontSize: TextUnit = MaterialTheme.typography.titleSmall.fontSize,
    singleLine: Boolean = false,
    onValueChange: (String) -> Unit
) {
    Box(
        modifier = modifier
            .then(
                if (height != 0.dp) {
                    Modifier.height(height)
                } else {
                    Modifier
                }
            )
            .fillMaxWidth()
            .clip(shape = shape)
            .border(
                width = 0.6.dp,
                color = Color.Gray,
                shape = shape
            ),
        contentAlignment = Alignment.Center
    ) {
        BasicTextField(
            value = text,
            onValueChange = {onValueChange(it)},
            textStyle = LocalTextStyle.current.copy(
                color = if(text.isNotEmpty())
                    colorResource(R.color.mainTextColor)
                else
                    Color.Black.copy(alpha = 0.4f),
                fontSize = fontSize
            ),
            singleLine = singleLine,
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = innerPadding),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (text.isEmpty() && enablePlaceholder) {
                        Text(
                            text = placeholder,
                            color = Color.Black.copy(alpha = 0.4f),
                            fontSize = fontSize
                        )
                    }
                    innerTextField()
                }

            }
        )
    }
}