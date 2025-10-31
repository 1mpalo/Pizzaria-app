package com.example.pizzeriaapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.pizzeriaapp.features.ui.theme.PizzeriaAppTheme

@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(color = Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Hello world")
    }
}

@Composable
@Preview
private fun HomeScreenPreview() {
    PizzeriaAppTheme {
        HomeScreen()
    }
}