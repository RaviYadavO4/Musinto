// File: LibraryScreen.kt (Part 1 of 2)
package com.dev.musinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.model.SampleMusicData
import com.dev.musinto.model.Song
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.components.SampleAlbumCover
import com.dev.musinto.ui.theme.*

data class UserPlaylist(
    val title: String,
    val songCount: Int,
    val coverIndex: Int
)

@Composable
fun LibraryScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onSongClick: (Song) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Playlists") }
    val filters = listOf("Playlists", "Liked Songs", "Downloads", "Artists")

    val playlists = remember {
        listOf(
            UserPlaylist("Late Night Drive", 24, 0),
            UserPlaylist("Bollywood Unplugged", 42, 1),
            UserPlaylist("Gym Beast Mode", 18, 2),
            UserPlaylist("Focus & Coding Lo-Fi", 35, 3)
        )
    }

    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 44.dp, bottom = 100.dp)
        ) {
            // 1. Header with Add Playlist Button
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Text(
                        text = "Your Library",
                        color = primaryText,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MusintoPink)
                            .clickable { }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Create Playlist",
                            tint = Color.White
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 2. Filter Pills
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filters) { filter ->
                        val isSelected = selectedFilter == filter
                        Surface(
                            onClick = { selectedFilter = filter },
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) MusintoPink else cardBg
                        ) {
                            Text(
                                text = filter,
                                color = if (isSelected) Color.White else primaryText,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(22.dp))
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: LibraryScreen.kt (Part 2 of 2)

            // 3. Liked Songs Highlight Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(MusintoPink, Color(0xFFFF758C))
                            )
                        )
                        .clickable { selectedFilter = "Liked Songs" }
                        .padding(18.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(alpha = 0.22f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Liked Songs",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = "128 Saved Tracks",
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 12.sp
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.PlayCircleFilled,
                            contentDescription = "Play All",
                            tint = Color.White,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // 4. Playlists OR Liked Songs List
            if (selectedFilter == "Playlists") {
                item {
                    Text(
                        text = "Your Playlists",
                        color = primaryText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                items(playlists) { playlist ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSongClick(SampleMusicData.trendingSongs.first()) }
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    ) {
                        SampleAlbumCover(
                            index = playlist.coverIndex,
                            cornerRadius = 14.dp,
                            modifier = Modifier.size(58.dp)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = playlist.title,
                                color = primaryText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "Playlist • ${playlist.songCount} songs",
                                color = LightTextSecondary,
                                fontSize = 12.sp
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = null,
                            tint = LightTextSecondary
                        )
                    }
                }
            } else {
                item {
                    Text(
                        text = selectedFilter,
                        color = primaryText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

                items(SampleMusicData.trendingSongs) { song ->
                    SongListRow(
                        song = song,
                        primaryText = primaryText,
                        onClick = { onSongClick(song) }
                    )
                }
            }
        }
    }
}
