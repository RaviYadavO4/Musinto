// File: PodcastScreen.kt (Part 1 of 2)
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
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.BookmarkBorder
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
import com.dev.musinto.model.Song
import com.dev.musinto.ui.components.MusintoBackground
import com.dev.musinto.ui.components.SampleAlbumCover
import com.dev.musinto.ui.theme.*

data class PodcastEpisode(
    val id: String,
    val title: String,
    val showName: String,
    val duration: String,
    val date: String,
    val coverIndex: Int
)

object SamplePodcastData {
    val categories = listOf("All", "Tech & AI", "Comedy", "True Crime", "Business", "Motivation")

    val topShows = listOf(
        Triple("The Ranveer Show", "BeerBiceps", 0),
        Triple("Tech Talks Daily", "Neil Hughes", 1),
        Triple("Finshots Daily", "Finshots", 2),
        Triple("Desi Crime Podcast", "Aryaan & Aishwarya", 3)
    )

    val latestEpisodes = listOf(
        PodcastEpisode("p1", "Future of AI in India", "The Ranveer Show", "48 min", "Today", 0),
        PodcastEpisode("p2", "Building Habits That Stick", "Motivation Daily", "26 min", "Yesterday", 1),
        PodcastEpisode("p3", "Startup Funding Explained", "Finshots Daily", "15 min", "2 days ago", 2),
        PodcastEpisode("p4", "Midnight Mystery Case #42", "Desi Crime Podcast", "54 min", "4 days ago", 3)
    )
}

@Composable
fun PodcastScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onPlayEpisode: (Song) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("All") }
    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 44.dp, bottom = 100.dp)
        ) {
            // 1. Header
            item {
                Text(
                    text = "Podcasts",
                    color = primaryText,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 2. Category Filter Chips
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(SamplePodcastData.categories) { cat ->
                        val isSelected = selectedCategory == cat
                        Surface(
                            onClick = { selectedCategory = cat },
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) MusintoPink else cardBg
                        ) {
                            Text(
                                text = cat,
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

            // 3. Featured Podcast Banner
            item {
                FeaturedPodcastCard(
                    onPlayClick = {
                        onPlayEpisode(
                            Song(
                                "p_feat",
                                "The Future of Music & AI",
                                "Musinto Originals",
                                "42:10",
                                1,
                                true,
                                audioUrl = ""
                            )
                        )
                    }
                )
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: PodcastScreen.kt (Part 2 of 2)

            // 4. Top Shows Horizontal Row
            item {
                Spacer(modifier = Modifier.height(26.dp))
                Text(
                    text = "Top Shows",
                    color = primaryText,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(14.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(SamplePodcastData.topShows) { (showTitle, host, coverIdx) ->
                        Column(modifier = Modifier.width(136.dp)) {
                            SampleAlbumCover(
                                index = coverIdx,
                                cornerRadius = 18.dp,
                                modifier = Modifier.size(136.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = showTitle,
                                color = primaryText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = host,
                                color = LightTextSecondary,
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // 5. Latest Episodes Section
            item {
                Spacer(modifier = Modifier.height(26.dp))
                Text(
                    text = "Latest Episodes",
                    color = primaryText,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            items(SamplePodcastData.latestEpisodes) { episode ->
                PodcastEpisodeRow(
                    episode = episode,
                    primaryText = primaryText,
                    cardBg = cardBg,
                    onPlayClick = {
                        onPlayEpisode(
                            Song(
                                id = episode.id,
                                title = episode.title,
                                artist = episode.showName,
                                duration = episode.duration,
                                coverIndex = episode.coverIndex,
                                true,
                                audioUrl = ""
                            )
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun FeaturedPodcastCard(onPlayClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF3A0CA3), MusintoPink)
                )
            )
            .clickable { onPlayClick() }
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "FEATURED EPISODE",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "The Future of Music & AI",
                    color = Color.White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.ExtraBold,
                    lineHeight = 24.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Musinto Originals • 42 min",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = MusintoPink,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Listen Now",
                            color = MusintoPink,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            SampleAlbumCover(
                index = 1,
                cornerRadius = 16.dp,
                modifier = Modifier.size(90.dp)
            )
        }
    }
}

@Composable
private fun PodcastEpisodeRow(
    episode: PodcastEpisode,
    primaryText: Color,
    cardBg: Color,
    onPlayClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = cardBg,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
            .clickable { onPlayClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            SampleAlbumCover(
                index = episode.coverIndex,
                cornerRadius = 12.dp,
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = episode.title,
                    color = primaryText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = episode.showName,
                    color = MusintoPink,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${episode.date} • ${episode.duration}",
                    color = LightTextSecondary,
                    fontSize = 11.sp
                )
            }

            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Outlined.BookmarkBorder,
                    contentDescription = "Save Episode",
                    tint = LightTextSecondary
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MusintoPink)
                    .clickable { onPlayClick() }
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
