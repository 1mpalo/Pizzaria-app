package com.example.pizzeriaapp.features.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 1. Настраиваем Светлую тему (основная для пиццерии)
private val LightColorScheme = lightColorScheme(
    primary = PriceColor,               // Акцентный цвет (кнопки, выделения)
    onPrimary = White,                  // Текст на акцентных кнопках
    background = MainBackgroundColor,   // Тот самый уютный песочный фон приложения
    onBackground = MainTextColor,       // Фирменный темный текст для читаемости
    surface = White,                    // Фон карточек, диалогов
    onSurface = MainTextColor,          // Текст внутри карточек
    outline = FirstGradientColor,       // Цвет для бордеров и разделителей
    error = DecliningRed,               // Ошибки
    onError = White
)

// 2. Настраиваем Темную тему
// (Если темной темы пока нет, сделаем её инверсией, чтобы глаза не вытекли)
private val DarkColorScheme = darkColorScheme(
    primary = PriceColor,
    onPrimary = White,
    background = MainBackgroundColor,         // В темноте фон становится черничным
    onBackground = MainTextColor, // А текст — песочным
    surface = White,        // Чуть более светлый черничный для карточек
    onSurface = MainTextColor,
    outline = FirstGradientColor,
    error = DecliningRed,
    onError = White
)

@Composable
fun PizzeriaAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}