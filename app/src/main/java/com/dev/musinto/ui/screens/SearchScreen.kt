// File: SearchScreen.kt (Part 1 of 2)
package com.dev.musinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TrendingUp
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
import com.dev.musinto.ui.theme.*

data class BrowseGenre(
    val title: String,
    val gradientColors: List<Color>
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    darkTheme: Boolean = isSystemInDarkTheme(),
    onSongClick: (Song) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard

    val trendingSearches = remember {
        listOf("Arijit Singh", "Kesariya", "Lo-Fi Beats", "AP Dhillon", "Workout Mix", "90s Bollywood")
    }

    val genres = remember {
        listOf(
            BrowseGenre("Bollywood", listOf(Color(0xFFFF2E63), Color(0xFF900C3F))),
            BrowseGenre("Pop Hits", listOf(Color(0xFF3A0CA3), Color(0xFF4361EE))),
            BrowseGenre("Hip-Hop", listOf(Color(0xFFFF7B00), Color(0xFFD00000))),
            BrowseGenre("Chill & Lo-Fi", listOf(Color(0xFF0077B6), Color(0xFF00B4D8))),
            BrowseGenre("Workout", listOf(Color(0xFF2B9348), Color(0xFF55A630))),
            BrowseGenre("Romantic", listOf(Color(0xFFB5179E), Color(0xFFF72585)))
        )
    }

    val filteredSongs = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList()
        else SampleMusicData.trendingSongs.filter {
            it.title.contains(searchQuery, ignoreCase = true) ||
                    it.artist.contains(searchQuery, ignoreCase = true)
        }
    }

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 44.dp, bottom = 100.dp)
        ) {
            // 1. Page Heading
            item {
                Text(
                    text = "Search",
                    color = primaryText,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // 2. Search Input Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            "Songs, artists, or podcasts...",
                            color = LightTextSecondary,
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        Icon(Icons.Rounded.Search, contentDescription = "Search", tint = MusintoPink)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear", tint = LightTextSecondary)
                            }
                        } else {
                            IconButton(onClick = { }) {
                                Icon(Icons.Outlined.Mic, contentDescription = "Voice Search", tint = primaryText)
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = cardBg,
                        focusedContainerColor = cardBg,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = MusintoPink,
                        focusedTextColor = primaryText,
                        unfocusedTextColor = primaryText
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                )
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: SearchScreen.kt (Part 2 of 2)

            // 3. Live Results OR Discovery Content
            if (searchQuery.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = "Top Results",
                        color = primaryText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (filteredSongs.isEmpty()) {
                    item {
                        Text(
                            text = "No matching tracks found for \"$searchQuery\"",
                            color = LightTextSecondary,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 24.dp)
                        )
                    }
                } else {
                    items(filteredSongs) { song ->
                        SongListRow(
                            song = song,
                            primaryText = primaryText,
                            onClick = { onSongClick(song) }
                        )
                    }
                }
            } else {
                // Trending Searches Chips
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Trending Searches",
                        color = primaryText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(horizontal = 20.dp)
                    ) {
                        trendingSearches.forEach { term ->
                            Surface(
                                onClick = { searchQuery = term },
                                shape = RoundedCornerShape(50),
                                color = cardBg
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.TrendingUp,
                                        contentDescription = null,
                                        tint = MusintoPink,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = term,
                                        color = primaryText,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }

                // Browse All Categories (2-Column Grid)
                item {
                    Spacer(modifier = Modifier.height(26.dp))
                    Text(
                        text = "Browse All",
                        color = primaryText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                }

                items(genres.chunked(2)) { rowItems ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 7.dp)
                    ) {
                        rowItems.forEach { genre ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(96.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(Brush.linearGradient(genre.gradientColors))
                                    .clickable { searchQuery = genre.title }
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = genre.title,
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.align(Alignment.TopStart)
                                )
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.2f))
                                        .align(Alignment.BottomEnd)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
