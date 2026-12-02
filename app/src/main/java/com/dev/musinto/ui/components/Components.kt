package com.dev.musinto.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.dev.musinto.ui.theme.DarkBg
import com.dev.musinto.ui.theme.LightBg
import com.dev.musinto.ui.theme.MusintoPink

@Composable
fun MusintoBackground(
    darkTheme: Boolean = isSystemInDarkTheme(),
    showTopGlow: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val bgColor = if (darkTheme) DarkBg else LightBg
    val glowColor = if (darkTheme) MusintoPink.copy(alpha = 0.22f) else Color(0xFFFFD6E0)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        if (showTopGlow) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.35f)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(glowColor, Color.Transparent)
                        )
                    )
            )
        }
        content()
    }
}
