package com.dev.musinto.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Album
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SampleAlbumCover(
    index: Int,
    title: String = "",
    cornerRadius: Dp = 16.dp,
    modifier: Modifier = Modifier
) {
    val gradients = listOf(
        listOf(Color(0xFFFF2E63), Color(0xFF590D22)),
        listOf(Color(0xFF3A0CA3), Color(0xFFF72585)),
        listOf(Color(0xFFFF7B00), Color(0xFFD00000)),
        listOf(Color(0xFF0077B6), Color(0xFF03045E))
    )
    val selectedGradient = gradients[index % gradients.size]

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(cornerRadius))
            .background(Brush.linearGradient(selectedGradient))
    ) {
        Icon(
            imageVector = Icons.Rounded.Album,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.18f),
            modifier = Modifier
                .fillMaxSize(0.75f)
                .align(Alignment.Center)
        )
        if (title.isNotEmpty()) {
            Text(
                text = title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                maxLines = 1,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
            )
        }
    }
}
