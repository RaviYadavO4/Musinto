// File: LanguageSelectionScreen.kt (Part 1 of 2)
package com.dev.musinto.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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

data class LanguageOption(
    val name: String,
    val nativeLabel: String,
    @DrawableRes val artistImageRes: Int,
    val gradientColors: List<Color>
)

@Composable
fun LanguageSelectionScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onFinishSetup: (List<String>) -> Unit
) {
    val languages = remember {
        listOf(
            LanguageOption("Hindi", "हिन्दी", R.drawable.img_lang_hindi, listOf(Color(0xFFFF2E63), Color(0xFF800F2F))),
            LanguageOption("English", "English", R.drawable.img_lang_english, listOf(Color(0xFF3A0CA3), Color(0xFF7209B7))),
            LanguageOption("Gujarati", "ગુજરાતી", R.drawable.img_lang_gujarati, listOf(Color(0xFFFF7B00), Color(0xFFB5179E))),
            LanguageOption("Punjabi", "ਪੰਜਾਬੀ", R.drawable.img_lang_punjabi, listOf(Color(0xFFD00000), Color(0xFF370617))),
            LanguageOption("Marathi", "मराठी", R.drawable.img_lang_marathi, listOf(Color(0xFF0077B6), Color(0xFF023E8A))),
            LanguageOption("Tamil", "தமிழ்", R.drawable.img_lang_tamil, listOf(Color(0xFF2B9348), Color(0xFF004B23)))
        )
    }
    var selectedLanguages by remember { mutableStateOf(setOf("Hindi", "English")) }

    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val mainButtonBg = if (darkTheme) DarkButtonPrimary else LightButtonPrimary

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 48.dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = primaryText)) { append("Choose Your\n") }
                    withStyle(SpanStyle(color = MusintoPink)) { append("Music ") }
                    withStyle(SpanStyle(color = primaryText)) { append("Language") }
                },
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 38.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Select 1 or more languages to personalize your feed",
                color = LightTextSecondary,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(languages) { lang ->
                    val isSelected = selectedLanguages.contains(lang.name)
                    LanguageArtistCard(
                        lang = lang,
                        isSelected = isSelected,
                        onClick = {
                            selectedLanguages = if (isSelected) {
                                selectedLanguages - lang.name
                            } else {
                                selectedLanguages + lang.name
                            }
                        }
                    )
                }
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: LanguageSelectionScreen.kt (Part 2 of 2)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { onFinishSetup(selectedLanguages.toList()) },
                colors = ButtonDefaults.buttonColors(containerColor = mainButtonBg),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(
                    text = "Start Listening  🎵",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun LanguageArtistCard(
    lang: LanguageOption,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(124.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(lang.gradientColors))
            .border(
                width = if (isSelected) 3.dp else 0.dp,
                color = if (isSelected) Color.White else Color.Transparent,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable { onClick() }
    ) {
        // Right side Singer PNG Cutout
        Image(
            painter = painterResource(id = lang.artistImageRes),
            contentDescription = lang.name,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxHeight(0.92f)
                .width(96.dp)
                .align(Alignment.BottomEnd)
        )

        // Left side Language Native + English Label
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(14.dp)
        ) {
            Text(
                text = lang.nativeLabel,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = lang.name,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        // Top-Left Selection Checkmark
        if (isSelected) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Selected",
                tint = Color.White,
                modifier = Modifier
                    .padding(12.dp)
                    .size(22.dp)
                    .align(Alignment.TopStart)
            )
        }
    }
}
