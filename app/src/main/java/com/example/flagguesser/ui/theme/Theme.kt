package com.example.flagguesser.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color


private val FlagGuesserColors = darkColorScheme(

    primary = Color(0xFF4F8062),

    onPrimary = Color(0xFFFFFFFF),

    secondary = Color(0xFFA8C6B3),

    background = Color(0xFF171A18),

    onBackground = Color(0xFFF0F0F0),

    surface = Color(0xFF242925),

    onSurface = Color(0xFFF0F0F0),

    surfaceVariant = Color(0xFF343C36),

    error = Color(0xFFE33F3F),

    onError = Color(0xFFFFFFFF)

)


@Composable
fun FlagGuesserTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(

        colorScheme = FlagGuesserColors,

        content = content

    )

}