// File: OnboardingScreen.kt
package com.dev.musinto.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.R
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.theme.*

@Composable
fun OnboardingScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onGetStartedClick: () -> Unit
) {
    val primaryTextColor = if (darkTheme) DarkTextPrimary else LightTextPrimary

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 64.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text(
                    text = "Dive",
                    fontSize = 42.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = primaryTextColor,
                    lineHeight = 46.sp
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = MusintoPink)) { append("Deep ") }
                        withStyle(SpanStyle(color = primaryTextColor)) { append("into") }
                    },
                    fontSize = 42.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 46.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "MUSIC",
                        fontSize = 42.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = primaryTextColor
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(
                        onClick = onGetStartedClick,
                        colors = ButtonDefaults.buttonColors(containerColor = MusintoPink),
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 28.dp, vertical = 12.dp)
                    ) {
                        Text(text = "→", fontSize = 20.sp, color = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Image(
                painter = painterResource(id = R.drawable.img_onboarding_girl),
                contentDescription = "Girl with Headphones",
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
