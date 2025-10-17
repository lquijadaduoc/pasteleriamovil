package com.example.panaderia.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Usando fuentes del sistema que se asemejan a Lato (sans-serif moderna)
val LatoFamily = FontFamily.SansSerif

// Usando fuentes del sistema que se asemejan a Pacifico (cursiva)
val PacificoFamily = FontFamily.Cursive

// Typography personalizada
val PanaderiaTypography = Typography(
    // Títulos principales con Pacifico
    displayLarge = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        color = MarronOscuro
    ),
    displayMedium = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 45.sp,
        lineHeight = 52.sp,
        color = MarronOscuro
    ),
    displaySmall = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp,
        lineHeight = 44.sp,
        color = MarronOscuro
    ),
    // Encabezados con Pacifico
    headlineLarge = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        color = MarronOscuro
    ),
    headlineMedium = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp,
        lineHeight = 36.sp,
        color = MarronOscuro
    ),
    headlineSmall = TextStyle(
        fontFamily = PacificoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 24.sp,
        lineHeight = 32.sp,
        color = MarronOscuro
    ),
    // Títulos con Lato Bold
    titleLarge = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        color = MarronOscuro
    ),
    titleMedium = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = MarronOscuro
    ),
    titleSmall = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = MarronOscuro
    ),
    // Texto del cuerpo con Lato
    bodyLarge = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = MarronOscuro
    ),
    bodyMedium = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = MarronOscuro
    ),
    bodySmall = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = GrisClaro
    ),
    // Labels con Lato
    labelLarge = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = MarronOscuro
    ),
    labelMedium = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = MarronOscuro
    ),
    labelSmall = TextStyle(
        fontFamily = LatoFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        color = MarronOscuro
    )
)
