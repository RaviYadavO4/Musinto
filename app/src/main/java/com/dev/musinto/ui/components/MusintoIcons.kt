// File: MusintoIcons.kt
package com.dev.musinto.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.dev.musinto.ui.theme.MusintoPink

object MusintoIcons {
    val HomeFilled: ImageVector = Icons.Rounded.Home
    val HomeOutlined: ImageVector = Icons.Outlined.Home

    val PodcastFilled: ImageVector = Icons.Rounded.Podcasts
    val PodcastOutlined: ImageVector = Icons.Outlined.Podcasts

    val SearchFilled: ImageVector = Icons.Rounded.Search
    val SearchOutlined: ImageVector = Icons.Outlined.Search

    val LibraryFilled: ImageVector = Icons.Rounded.LibraryMusic
    val LibraryOutlined: ImageVector = Icons.Outlined.LibraryMusic

    val ProfileFilled: ImageVector = Icons.Rounded.Person
    val ProfileOutlined: ImageVector = Icons.Outlined.PersonOutline
}

@Composable
fun AiMixIcon(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    tint: Color? = null
) {
    val brush = if (tint != null) {
        Brush.linearGradient(listOf(tint, tint))
    } else {
        Brush.linearGradient(listOf(MusintoPink, Color(0xFFFF758C)))
    }

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        val mainStar = Path().apply {
            moveTo(w * 0.45f, h * 0.08f)
            quadraticTo(w * 0.45f, h * 0.45f, w * 0.82f, h * 0.45f)
            quadraticTo(w * 0.45f, h * 0.45f, w * 0.45f, h * 0.82f)
            quadraticTo(w * 0.45f, h * 0.45f, w * 0.08f, h * 0.45f)
            quadraticTo(w * 0.45f, h * 0.45f, w * 0.45f, h * 0.08f)
            close()
        }
        drawPath(path = mainStar, brush = brush)

        val smallStar = Path().apply {
            moveTo(w * 0.80f, h * 0.10f)
            quadraticTo(w * 0.80f, h * 0.24f, w * 0.94f, h * 0.24f)
            quadraticTo(w * 0.80f, h * 0.24f, w * 0.80f, h * 0.38f)
            quadraticTo(w * 0.80f, h * 0.24f, w * 0.66f, h * 0.24f)
            quadraticTo(w * 0.80f, h * 0.24f, w * 0.80f, h * 0.10f)
            close()
        }
        drawPath(path = smallStar, brush = brush)
    }
}
