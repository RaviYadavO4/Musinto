// File: MainNavigationComponents.kt
package com.dev.musinto.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.model.Song
import com.dev.musinto.ui.theme.*

enum class BottomNavTab(
    val label: String,
    val filledIcon: ImageVector,
    val outlinedIcon: ImageVector
) {
    HOME("Home", MusintoIcons.HomeFilled, MusintoIcons.HomeOutlined),
    PODCAST("Podcast", MusintoIcons.PodcastFilled, MusintoIcons.PodcastOutlined),
    SEARCH("Search", MusintoIcons.SearchFilled, MusintoIcons.SearchOutlined),
    LIBRARY("Library", MusintoIcons.LibraryFilled, MusintoIcons.LibraryOutlined),
    PROFILE("Profile", MusintoIcons.ProfileFilled, MusintoIcons.ProfileOutlined)
}

@Composable
fun FloatingMiniPlayer(
    song: Song,
    isPlaying: Boolean,
    progress: Float = 0.45f,
    darkTheme: Boolean = isSystemInDarkTheme(),
    onPlayPauseClick: () -> Unit,
    onLikeClick: () -> Unit,
    onPlayerClick: () -> Unit
) {
    val cardColor = if (darkTheme) Color(0xFF262626) else Color(0xFFF3F3F3)
    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = cardColor,
        shadowElevation = 6.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onPlayerClick() }
    ) {
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                SampleAlbumCover(
                    index = song.coverIndex,
                    cornerRadius = 10.dp,
                    modifier = Modifier.size(44.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = song.title,
                        color = primaryText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = song.artist,
                        color = LightTextSecondary,
                        fontSize = 12.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(onClick = onLikeClick) {
                    Icon(
                        imageVector = if (song.isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Like",
                        tint = if (song.isLiked) MusintoPink else LightTextSecondary
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(MusintoPink)
                        .clickable { onPlayPauseClick() }
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play/Pause",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                color = MusintoPink,
                trackColor = Color.Transparent,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.5.dp)
            )
        }
    }
}

@Composable
fun MusintoBottomBar(
    selectedTab: BottomNavTab,
    darkTheme: Boolean = isSystemInDarkTheme(),
    onTabSelected: (BottomNavTab) -> Unit
) {
    val barBg = if (darkTheme) Color(0xFF1A1A1A) else Color.White

    NavigationBar(
        containerColor = barBg,
        tonalElevation = 8.dp
    ) {
        BottomNavTab.entries.forEach { tab ->
            val isSelected = selectedTab == tab
            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelected(tab) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) tab.filledIcon else tab.outlinedIcon,
                        contentDescription = tab.label
                    )
                },
                label = {
                    Text(
                        text = tab.label,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MusintoPink,
                    selectedTextColor = MusintoPink,
                    indicatorColor = MusintoPink.copy(alpha = 0.14f),
                    unselectedIconColor = LightTextSecondary,
                    unselectedTextColor = LightTextSecondary
                )
            )
        }
    }
}
