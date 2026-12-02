// File: LoginEmailScreen.kt
package com.dev.musinto.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.R
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.theme.*

@Composable
fun LoginEmailScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onLoginSuccess: () -> Unit,
    onSwitchToMobile: () -> Unit,
    onCreateAccount: () -> Unit
) {
    var email by remember { mutableStateOf("designer.arto@gmail.com") }
    var password by remember { mutableStateOf("") }

    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard
    val mainButtonBg = if (darkTheme) DarkButtonPrimary else LightButtonPrimary

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 48.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Over",
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold,
                color = primaryText
            )
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = MusintoPink)) { append("3M+ ") }
                    withStyle(SpanStyle(color = primaryText)) { append("Songs") }
                },
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "& Podcasts",
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = primaryText
            )

            Spacer(modifier = Modifier.height(36.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                leadingIcon = { Icon(Icons.Outlined.Email, contentDescription = null, tint = MusintoPink) },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = cardBg,
                    focusedContainerColor = cardBg,
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = MusintoPink,
                    focusedTextColor = primaryText,
                    unfocusedTextColor = primaryText
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Enter Your Password", color = LightTextSecondary) },
                leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null, tint = LightTextSecondary) },
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = cardBg,
                    focusedContainerColor = cardBg,
                    unfocusedBorderColor = Color.Transparent,
                    focusedBorderColor = MusintoPink,
                    focusedTextColor = primaryText,
                    unfocusedTextColor = primaryText
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Forgot Password",
                color = MusintoPink,
                fontSize = 13.sp,
                modifier = Modifier.clickable { }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onLoginSuccess,
                colors = ButtonDefaults.buttonColors(containerColor = mainButtonBg),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text("Get Started  →", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedButton(
                onClick = onSwitchToMobile,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, LightTextSecondary.copy(alpha = 0.3f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text("📱  Continue With Mobile", color = primaryText, fontSize = 15.sp)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Or continue with",
                color = LightTextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SocialButton(
                    iconRes = R.drawable.ic_google,
                    label = "Google",
                    darkTheme = darkTheme,
                    tintAppleInDark = false,
                    modifier = Modifier.weight(1f)
                )
                SocialButton(
                    iconRes = R.drawable.ic_apple,
                    label = "Apple",
                    darkTheme = darkTheme,
                    tintAppleInDark = true,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Don't Have an Account? ", color = LightTextSecondary, fontSize = 13.sp)
                Text(
                    text = "Create One",
                    color = MusintoPink,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    modifier = Modifier.clickable { onCreateAccount() }
                )
            }
        }
    }
}

@Composable
private fun SocialButton(
    iconRes: Int,
    label: String,
    darkTheme: Boolean,
    tintAppleInDark: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (darkTheme) DarkCard else LightCard
    val textColor = if (darkTheme) DarkTextPrimary else LightTextPrimary

    Surface(
        onClick = { },
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        modifier = modifier.height(50.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                colorFilter = if (tintAppleInDark && darkTheme) ColorFilter.tint(Color.White) else null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = label, color = textColor, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        }
    }
}
