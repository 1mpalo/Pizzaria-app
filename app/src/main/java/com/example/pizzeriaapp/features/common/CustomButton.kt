package com.example.pizzeriaapp.features.common

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pizzeriaapp.R
import com.example.pizzeriaapp.util.Constants.SCALE_BUTTON_TIME
import kotlinx.coroutines.delay

@Composable
fun CustomButton(
    modifier: Modifier = Modifier,
    text: String,
    width: Dp = 0.dp,
    height: Dp = 0.dp,
    fontSize: TextUnit = 14.sp,
    shape: CornerBasedShape,
    color: Color = colorResource(R.color.mainTextColor),
    onClick: () -> Unit
) {

    var isButtonClicked by remember { mutableStateOf(false) }

    val buttonSize by animateFloatAsState(
        targetValue = if(isButtonClicked) 0.94f else 1f,
        animationSpec = tween(SCALE_BUTTON_TIME)
    )

    LaunchedEffect(isButtonClicked) {
        if(isButtonClicked) {
            delay(SCALE_BUTTON_TIME.toLong())
            onClick()
            isButtonClicked = false
        }
    }
    Box(
        modifier = modifier
            .then(
                if(width != 0.dp) {
                    Modifier.width(width)
                } else {
                    Modifier.fillMaxWidth()
                }
            )
            .then (
                if (height != 0.dp){
                    Modifier.height(height)
                }else {
                    Modifier
                }

            ),
        contentAlignment = Alignment.Center
    ) {
        Button(
            modifier = Modifier.fillMaxSize(buttonSize),
            shape = shape,
            colors = ButtonColors(
                containerColor = color,
                contentColor = color,
                disabledContentColor = color,
                disabledContainerColor = color
            ),
            onClick = {
                isButtonClicked = true
            }
        ) {
            Box(
                modifier = Modifier.fillMaxSize(buttonSize),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    fontSize = (fontSize * buttonSize)
                )
            }
        }
    }
}