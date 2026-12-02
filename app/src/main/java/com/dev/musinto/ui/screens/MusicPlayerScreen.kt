// File: MusicPlayerScreen.kt (Updated Part 1 of 2)
package com.dev.musinto.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dev.musinto.model.SampleMusicData
import com.dev.musinto.model.Song
import com.dev.musinto.ui.components.*
import com.dev.musinto.ui.theme.*

@Composable
fun MusicPlayerScreen(
    song: Song,
    isPlaying: Boolean,
    progress: Float,
    currentTimeText: String,
    totalDurationText: String,
    darkTheme: Boolean = isSystemInDarkTheme(),
    onBackClick: () -> Unit,
    onPlayPauseToggle: () -> Unit,
    onSeek: (Float) -> Unit,
    onNextClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onLikeToggle: () -> Unit,
    onSelectSongFromQueue: (Song) -> Unit = {}
) {
    var showLyrics by remember { mutableStateOf(false) }
    var isShuffleOn by remember { mutableStateOf(false) }
    var isRepeatOn by remember { mutableStateOf(false) }

    var showQueueSheet by remember { mutableStateOf(false) }
    var showTimerSheet by remember { mutableStateOf(false) }
    var sleepTimerMinutes by remember { mutableStateOf<Int?>(null) }

    val primaryText = if (darkTheme) DarkTextPrimary else LightTextPrimary
    val cardBg = if (darkTheme) DarkCard else LightCard

    val sampleLyrics = remember {
        listOf(
            "Mujhko itna bataye koi",
            "Kaise tujhse dil na lagaye koi",
            "Rabba ne tujhko banane mein",
            "Kar di hain husn ki khaali tijoriyan",
            "Kajal ki siyahi se likhi",
            "Hain tune jaane kitno ki love storiyan",
            "Kesariya tera ishq hai piya",
            "Rang jaaun jo main haath lagaaun"
        )
    }

    MusintoBackground(darkTheme = darkTheme, showTopGlow = true) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 36.dp)
        ) {
            // 1. Top Header Bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowDown,
                        contentDescription = "Minimize",
                        tint = primaryText,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(shape = RoundedCornerShape(50), color = cardBg) {
                        Row(modifier = Modifier.padding(4.dp)) {
                            TabPill(
                                text = "Song",
                                isSelected = !showLyrics,
                                primaryText = primaryText,
                                onClick = { showLyrics = false }
                            )
                            TabPill(
                                text = "Lyrics",
                                isSelected = showLyrics,
                                primaryText = primaryText,
                                onClick = { showLyrics = true }
                            )
                        }
                    }
                }

                IconButton(onClick = { showTimerSheet = true }) {
                    Icon(
                        imageVector = Icons.Outlined.Bedtime,
                        contentDescription = "Sleep Timer",
                        tint = if (sleepTimerMinutes != null) MusintoPink else primaryText
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // 2. Center Area: Rotating Vinyl OR Synced Lyrics
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (!showLyrics) {
                    VinylRecordView(isPlaying = isPlaying, size = 270.dp) {
                        SampleAlbumCover(
                            index = song.coverIndex,
                            cornerRadius = 100.dp,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                } else {
                    LazyColumn(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(vertical = 16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(sampleLyrics) { index, line ->
                            val isActiveLine = index == 3
                            Text(
                                text = line,
                                color = if (isActiveLine) MusintoPink else primaryText.copy(alpha = 0.45f),
                                fontSize = if (isActiveLine) 20.sp else 16.sp,
                                fontWeight = if (isActiveLine) FontWeight.ExtraBold else FontWeight.Medium,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

// --- PART 2 YAHAN SE ADD HOGA ---
// File: MusicPlayerScreen.kt (Updated Part 2 of 2)

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Song Title, Artist & Action Icons
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = song.title,
                        color = primaryText,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = song.artist,
                        color = LightTextSecondary,
                        fontSize = 15.sp
                    )
                }

                IconButton(onClick = { }) {
                    Icon(
                        imageVector = Icons.Outlined.FileDownload,
                        contentDescription = "Download",
                        tint = primaryText
                    )
                }

                IconButton(onClick = onLikeToggle) {
                    Icon(
                        imageVector = if (song.isLiked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (song.isLiked) MusintoPink else primaryText,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Sleek Seekbar & Timestamps
            @OptIn(ExperimentalMaterial3Api::class)
            Column(modifier = Modifier.fillMaxWidth()) {
                Slider(
                    value = progress,
                    onValueChange = { onSeek(it) },
                    thumb = {
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .background(MusintoPink)
                        )
                    },
                    track = { sliderState ->
                        SliderDefaults.Track(
                            sliderState = sliderState,
                            modifier = Modifier.height(4.dp),
                            colors = SliderDefaults.colors(
                                activeTrackColor = MusintoPink,
                                inactiveTrackColor = LightTextSecondary.copy(alpha = 0.25f)
                            ),
                            thumbTrackGapSize = 0.dp,
                            drawStopIndicator = null
                        )
                    }
                )
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = currentTimeText, color = LightTextSecondary, fontSize = 12.sp)
                    Text(text = totalDurationText, color = LightTextSecondary, fontSize = 12.sp)
                }
            }


            Spacer(modifier = Modifier.height(18.dp))

            // 5. Playback Controls Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { isShuffleOn = !isShuffleOn }) {
                    Icon(
                        imageVector = Icons.Rounded.Shuffle,
                        contentDescription = "Shuffle",
                        tint = if (isShuffleOn) MusintoPink else LightTextSecondary
                    )
                }

                IconButton(onClick = onPreviousClick, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.SkipPrevious,
                        contentDescription = "Previous",
                        tint = primaryText,
                        modifier = Modifier.size(34.dp)
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(MusintoPink)
                        .clickable { onPlayPauseToggle() }
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Play/Pause",
                        tint = Color.White,
                        modifier = Modifier.size(36.dp)
                    )
                }

                IconButton(onClick = onNextClick, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.SkipNext,
                        contentDescription = "Next",
                        tint = primaryText,
                        modifier = Modifier.size(34.dp)
                    )
                }

                IconButton(onClick = { isRepeatOn = !isRepeatOn }) {
                    Icon(
                        imageVector = Icons.Rounded.Repeat,
                        contentDescription = "Repeat",
                        tint = if (isRepeatOn) MusintoPink else LightTextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 6. Bottom Utility Bar
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { showLyrics = !showLyrics }) {
                    Icon(
                        imageVector = Icons.Outlined.Lyrics,
                        contentDescription = "Lyrics",
                        tint = if (showLyrics) MusintoPink else LightTextSecondary
                    )
                }
                IconButton(onClick = { showTimerSheet = true }) {
                    Icon(
                        imageVector = Icons.Outlined.Bedtime,
                        contentDescription = "Timer",
                        tint = if (sleepTimerMinutes != null) MusintoPink else LightTextSecondary
                    )
                }
                IconButton(onClick = { showQueueSheet = true }) {
                    Icon(
                        imageVector = Icons.Outlined.QueueMusic,
                        contentDescription = "Queue",
                        tint = if (showQueueSheet) MusintoPink else LightTextSecondary
                    )
                }
            }
        }

        // Up Next Queue Modal Sheet
        if (showQueueSheet) {
            QueueBottomSheet(
                queue = SampleMusicData.trendingSongs,
                currentSong = song,
                darkTheme = darkTheme,
                onDismiss = { showQueueSheet = false },
                onSelectSong = { selectedSong ->
                    onSelectSongFromQueue(selectedSong)
                }
            )
        }

        // Sleep Timer Modal Sheet
        if (showTimerSheet) {
            SleepTimerSheet(
                selectedMinutes = sleepTimerMinutes,
                darkTheme = darkTheme,
                onSelectMinutes = { sleepTimerMinutes = it },
                onDismiss = { showTimerSheet = false }
            )
        }
    }
}

@Composable
private fun TabPill(
    text: String,
    isSelected: Boolean,
    primaryText: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (isSelected) MusintoPink else Color.Transparent
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else primaryText,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        )
    }
}
