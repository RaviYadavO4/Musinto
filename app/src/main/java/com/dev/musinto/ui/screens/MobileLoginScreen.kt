// File: MobileLoginScreen.kt
package com.dev.musinto.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.theme.*

@Composable
fun MobileLoginScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onBack: () -> Unit,
    onSendOtp: (String) -> Unit
) {
    var phone by remember { mutableStateOf("") }
    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard
    val mainButtonBg = if (darkTheme) DarkButtonPrimary else LightButtonPrimary

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = primaryText)
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = primaryText)) { append("Enter Your\n") }
                    withStyle(SpanStyle(color = MusintoPink)) { append("Mobile ") }
                    withStyle(SpanStyle(color = primaryText)) { append("Number") }
                },
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 40.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "We will send you a 4-digit verification code",
                color = LightTextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = cardBg,
                    modifier = Modifier.height(56.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    ) {
                        Text("+91", color = primaryText, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }

                OutlinedTextField(
                    value = phone,
                    onValueChange = { if (it.length <= 10) phone = it },
                    placeholder = { Text("98765 43210", color = LightTextSecondary) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = cardBg,
                        focusedContainerColor = cardBg,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = MusintoPink,
                        focusedTextColor = primaryText,
                        unfocusedTextColor = primaryText
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = { onSendOtp(phone) },
                colors = ButtonDefaults.buttonColors(containerColor = mainButtonBg),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text("Send OTP  →", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
