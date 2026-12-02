// File: MusintoAudioPlayer.kt
package com.dev.musinto.player

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.dev.musinto.model.Song
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class AudioControllerState(
    val exoPlayer: ExoPlayer,
    val progress: Float,
    val currentTimeText: String,
    val totalDurationText: String
) {
    fun seekToFraction(fraction: Float) {
        val duration = exoPlayer.duration
        if (duration > 0) {
            exoPlayer.seekTo((duration * fraction).toLong())
        }
    }
}

@Composable
fun rememberMusintoAudioController(
    currentSong: Song,
    isPlaying: Boolean,
    onSongEnded: () -> Unit
): AudioControllerState {
    val context = LocalContext.current

    val exoPlayer = remember {
        ExoPlayer.Builder(context)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
                    .setUsage(C.USAGE_MEDIA)
                    .build(),
                true
            )
            .build().apply {
                volume = 1.0f
            }
    }

    var progress by remember { mutableFloatStateOf(0f) }
    var currentTimeText by remember { mutableStateOf("00:00") }
    var totalDurationText by remember { mutableStateOf("00:45") }

    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_ENDED) {
                    onSongEnded()
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose {
            exoPlayer.removeListener(listener)
            exoPlayer.release()
        }
    }

    // Generate & Load track on background thread
    LaunchedEffect(currentSong.id) {
        progress = 0f
        currentTimeText = "00:00"
        val trackUri = withContext(Dispatchers.IO) {
            OfflineAudioGenerator.getOrCreateTrackUri(context, currentSong.id)
        }
        exoPlayer.stop()
        exoPlayer.clearMediaItems()
        exoPlayer.setMediaItem(MediaItem.fromUri(trackUri))
        exoPlayer.prepare()
        exoPlayer.playWhenReady = isPlaying
    }

    // Sync Play / Pause
    LaunchedEffect(isPlaying) {
        exoPlayer.playWhenReady = isPlaying
        if (isPlaying) {
            if (exoPlayer.playbackState == Player.STATE_IDLE) {
                exoPlayer.prepare()
            }
            exoPlayer.play()
        } else {
            exoPlayer.pause()
        }
    }

    // Live Seekbar Progress Update
    LaunchedEffect(exoPlayer) {
        while (true) {
            val duration = exoPlayer.duration
            val position = exoPlayer.currentPosition.coerceAtLeast(0L)
            if (duration > 0L) {
                progress = (position.toFloat() / duration.toFloat()).coerceIn(0f, 1f)
                currentTimeText = formatMillis(position)
                totalDurationText = formatMillis(duration)
            }
            delay(250)
        }
    }

    return AudioControllerState(
        exoPlayer = exoPlayer,
        progress = progress,
        currentTimeText = currentTimeText,
        totalDurationText = totalDurationText
    )
}

private fun formatMillis(millis: Long): String {
    val totalSeconds = millis / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}
