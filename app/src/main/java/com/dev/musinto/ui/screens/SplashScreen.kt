package com.dev.musinto.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.R
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.theme.DarkTextPrimary
import com.dev.musinto.ui.theme.LightTextPrimary
import com.dev.musinto.ui.theme.LightTextSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onNavigateNext: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2000)
        onNavigateNext()
    }

    MusintoBackground(darkTheme = darkTheme, showTopGlow = false) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_musinto_logo),
                contentDescription = "Musinto Logo",
                modifier = Modifier.size(110.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Musinto",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = if (darkTheme) DarkTextPrimary else LightTextPrimary
            )
            Text(
                text = "Listen to your heart",
                fontSize = 14.sp,
                color = LightTextSecondary
            )
        }

        Text(
            text = "Made with ❤️ by UI/UX Designer",
            fontSize = 12.sp,
            color = LightTextSecondary,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        )
    }
}
