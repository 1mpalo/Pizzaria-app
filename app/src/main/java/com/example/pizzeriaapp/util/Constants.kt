package com.example.pizzeriaapp.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.core.graphics.toColor
import com.example.pizzeriaapp.R

object Constants {
    @Composable
    fun getGradientColors() : List<Color> {
        val color1 = colorResource(R.color.firstGradientColor)
        val color2 = colorResource(R.color.secondGradientColor)
        val color3 = colorResource(R.color.thirdGradientColor)
        return listOf(color1,color2,color3)
    }

    const val DATA_STORE = "data-store"

    //Core State
    const val USERNAME = "username"
}