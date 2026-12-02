package com.dev.musinto.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.musinto.ui.theme.MusintoPink

@Composable
fun VinylRecordView(
    isPlaying: Boolean = true,
    size: Dp = 260.dp,
    albumCoverContent: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "vinyl_spin")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    val currentRotation = if (isPlaying) angle else 0f

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size)
            .rotate(currentRotation)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = this.size.minDimension / 2f
            drawCircle(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        Color(0xFF141414),
                        Color(0xFF2C2C2C),
                        Color(0xFF111111),
                        Color(0xFF333333),
                        Color(0xFF141414)
                    )
                ),
                radius = radius
            )
            for (i in 1..6) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.07f),
                    radius = radius * (0.48f + i * 0.08f),
                    style = Stroke(width = 1.dp.toPx())
                )
            }
        }

        Box(
            modifier = Modifier
                .size(size * 0.42f)
                .clip(CircleShape)
                .border(2.dp, MusintoPink, CircleShape)
        ) {
            albumCoverContent()
        }

        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(CircleShape)
                .background(Color(0xFF121212))
                .border(2.dp, Color.White.copy(alpha = 0.5f), CircleShape)
        )
    }
}
