// File: OtpVerificationScreen.kt
package com.dev.musinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.theme.*

@Composable
fun OtpVerificationScreen(
    phoneNumber: String = "+91 98765 43210",
    darkTheme: Boolean = isSystemInDarkTheme(),
    onBack: () -> Unit,
    onVerifySuccess: () -> Unit
) {
    var otpValue by remember { mutableStateOf("") }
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
                    withStyle(SpanStyle(color = primaryText)) { append("Verify ") }
                    withStyle(SpanStyle(color = MusintoPink)) { append("OTP") }
                },
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Enter the 4-digit code sent to $phoneNumber",
                color = LightTextSecondary,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(36.dp))

            BasicTextField(
                value = otpValue,
                onValueChange = { if (it.length <= 4) otpValue = it },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                decorationBox = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        repeat(4) { index ->
                            val char = otpValue.getOrNull(index)?.toString() ?: ""
                            val isFocused = otpValue.length == index
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(64.dp)
                                    .background(cardBg, RoundedCornerShape(16.dp))
                                    .border(
                                        width = if (isFocused) 2.dp else 1.dp,
                                        color = if (isFocused) MusintoPink else Color.Transparent,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            ) {
                                Text(
                                    text = char,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = primaryText,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("Didn't receive code? ", color = LightTextSecondary, fontSize = 13.sp)
                Text(
                    text = "Resend",
                    color = MusintoPink,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.clickable { }
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onVerifySuccess,
                colors = ButtonDefaults.buttonColors(containerColor = mainButtonBg),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text("Verify & Continue", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
