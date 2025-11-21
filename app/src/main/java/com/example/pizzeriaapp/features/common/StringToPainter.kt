package com.example.pizzeriaapp.features.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.example.pizzeriaapp.R

@Composable
fun String.asPainter(): Painter {
    val context = LocalContext.current

    val drawableId = context.resources.getIdentifier(
        this,     // имя файла без расширения
        "drawable",
        context.packageName
    )

    return painterResource(
        id = if (drawableId != 0) drawableId else R.drawable.ic_launcher_foreground
    )
}
