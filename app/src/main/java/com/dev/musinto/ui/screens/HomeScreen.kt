// File: HomeScreen.kt (Part 1 of 2)
package com.dev.musinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.model.SampleMusicData
import com.dev.musinto.model.Song
import com.dev.musinto.ui.components.AiMixIcon
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.components.SampleAlbumCover
import com.dev.musinto.ui.theme.*

@Composable
fun HomeScreen(
    userName: String = "Arto",
    darkTheme: Boolean = isSystemInDarkTheme(),
    onSongClick: (Song) -> Unit,
    onAiMixClick: () -> Unit,
    onNotificationClick: () -> Unit = {}
) {
    var selectedMood by remember { mutableStateOf("All") }
    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 44.dp, bottom = 100.dp)
        ) {
            // 1. Top Greeting Header
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Good Evening 👋",
                            color = LightTextSecondary,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "Hi, $userName",
                            color = primaryText,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Surface(
                        onClick = onAiMixClick,
                        shape = RoundedCornerShape(50),
                        color = cardBg,
                        modifier = Modifier.height(40.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        ) {
                            AiMixIcon(size = 18.dp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "AI Mix",
                                color = primaryText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(cardBg)
                            .clickable { onNotificationClick() }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "Notifications",
                            tint = primaryText,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // 2. Mood Filter Chips
            item {
                Spacer(modifier = Modifier.height(20.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(SampleMusicData.moodCategories) { mood ->
                        val isSelected = selectedMood == mood
                        Surface(
                            onClick = { selectedMood = mood },
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) MusintoPink else cardBg
                        ) {
                            Text(
                                text = mood,
                                color = if (isSelected) Color.White else primaryText,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp)
                            )
                        }
                    }
                }
            }

            // 3. AI Mix Hero Banner Card
            item {
                Spacer(modifier = Modifier.height(22.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(MusintoPink, Color(0xFF7209B7))
                            )
                        )
                        .clickable { onAiMixClick() }
                        .padding(20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AiMixIcon(size = 18.dp, tint = Color.White)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "MUSINTO AI",
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Generate Your\nPersonal AI Playlist",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                lineHeight = 25.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White
                            ) {
                                Text(
                                    text = "Try AI Mix  →",
                                    color = MusintoPink,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                                )
                            }
                        }

                        SampleAlbumCover(
                            index = 1,
                            cornerRadius = 16.dp,
                            modifier = Modifier.size(92.dp)
                        )
                    }
                }
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: HomeScreen.kt (Part 2 of 2)

            // 4. Trending Now Section
            item {
                Spacer(modifier = Modifier.height(26.dp))
                SectionHeader(title = "Trending Now", primaryText = primaryText)
                Spacer(modifier = Modifier.height(14.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(SampleMusicData.trendingSongs) { song ->
                        TrendingSongCard(
                            song = song,
                            primaryText = primaryText,
                            onClick = { onSongClick(song) }
                        )
                    }
                }
            }

            // 5. Popular Artists Section
            item {
                Spacer(modifier = Modifier.height(26.dp))
                SectionHeader(title = "Popular Artists", primaryText = primaryText)
                Spacer(modifier = Modifier.height(14.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(SampleMusicData.topArtists) { (artistName, coverIdx) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.width(82.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, MusintoPink.copy(alpha = 0.6f), CircleShape)
                            ) {
                                SampleAlbumCover(
                                    index = coverIdx,
                                    cornerRadius = 50.dp,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = artistName,
                                color = primaryText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // 6. Recently Played List
            item {
                Spacer(modifier = Modifier.height(26.dp))
                SectionHeader(title = "Recently Played", primaryText = primaryText)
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

@Composable
private fun SectionHeader(
    title: String,
    primaryText: Color,
    onSeeAllClick: () -> Unit = {}
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = title,
            color = primaryText,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = "See All",
            color = MusintoPink,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable { onSeeAllClick() }
        )
    }
}

@Composable
private fun TrendingSongCard(
    song: Song,
    primaryText: Color,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(142.dp)
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.size(142.dp)) {
            SampleAlbumCover(
                index = song.coverIndex,
                cornerRadius = 18.dp,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(10.dp)
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(MusintoPink)
                    .align(Alignment.BottomEnd)
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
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
}

@Composable
fun SongListRow(
    song: Song,
    primaryText: Color,
    onClick: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 8.dp)
    ) {
        SampleAlbumCover(
            index = song.coverIndex,
            cornerRadius = 12.dp,
            modifier = Modifier.size(52.dp)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = song.title,
                color = primaryText,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${song.artist} • ${song.duration}",
                color = LightTextSecondary,
                fontSize = 12.sp,
                maxLines = 1
            )
        }
        IconButton(onClick = { }) {
            Icon(
                imageVector = Icons.Rounded.MoreVert,
                contentDescription = "Options",
                tint = LightTextSecondary
            )
        }
    }
}
