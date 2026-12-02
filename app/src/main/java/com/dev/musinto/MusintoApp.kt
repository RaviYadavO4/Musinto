// File: MusintoApp.kt (Updated Part 1 of 2)
package com.dev.musinto

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.dev.musinto.model.SampleMusicData
import com.dev.musinto.model.Song
import com.dev.musinto.player.rememberMusintoAudioController
import com.dev.musinto.ui.components.BottomNavTab
import com.dev.musinto.ui.components.FloatingMiniPlayer
import com.dev.musinto.ui.components.MusintoBottomBar
import com.dev.musinto.ui.screens.*

enum class AppScreen {
    SPLASH,
    ONBOARDING,
    LOGIN_EMAIL,
    LOGIN_MOBILE,
    OTP_VERIFY,
    PROFILE_SETUP,
    LANGUAGE_SELECT,
    MAIN_APP
}

@Composable
fun MusintoApp(
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit
) {
    var currentScreen by remember { mutableStateOf(AppScreen.SPLASH) }
    var selectedTab by remember { mutableStateOf(BottomNavTab.HOME) }
    var phoneNumber by remember { mutableStateOf("+91 98765 43210") }

    var currentSong by remember { mutableStateOf(SampleMusicData.trendingSongs.first()) }
    var isPlaying by remember { mutableStateOf(false) }
    var isFullPlayerOpen by remember { mutableStateOf(false) }
    var isAiMixOpen by remember { mutableStateOf(false) }

    val playSong: (Song) -> Unit = { song ->
        currentSong = song
        isPlaying = true
    }

    val playNextTrack: () -> Unit = {
        val list = SampleMusicData.trendingSongs
        val nextIdx = (list.indexOfFirst { it.id == currentSong.id } + 1) % list.size
        currentSong = list[nextIdx]
        isPlaying = true
    }

    // Real ExoPlayer Controller Instance
    val audioController = rememberMusintoAudioController(
        currentSong = currentSong,
        isPlaying = isPlaying,
        onSongEnded = playNextTrack
    )

    when (currentScreen) {
        AppScreen.SPLASH -> SplashScreen(
            darkTheme = isDarkTheme,
            onNavigateNext = { currentScreen = AppScreen.ONBOARDING }
        )

        AppScreen.ONBOARDING -> OnboardingScreen(
            darkTheme = isDarkTheme,
            onGetStartedClick = { currentScreen = AppScreen.LOGIN_EMAIL }
        )

        AppScreen.LOGIN_EMAIL -> LoginEmailScreen(
            darkTheme = isDarkTheme,
            onLoginSuccess = { currentScreen = AppScreen.MAIN_APP },
            onSwitchToMobile = { currentScreen = AppScreen.LOGIN_MOBILE },
            onCreateAccount = { currentScreen = AppScreen.PROFILE_SETUP }
        )

        AppScreen.LOGIN_MOBILE -> MobileLoginScreen(
            darkTheme = isDarkTheme,
            onBack = { currentScreen = AppScreen.LOGIN_EMAIL },
            onSendOtp = { phone ->
                phoneNumber = "+91 $phone"
                currentScreen = AppScreen.OTP_VERIFY
            }
        )

        AppScreen.OTP_VERIFY -> OtpVerificationScreen(
            phoneNumber = phoneNumber,
            darkTheme = isDarkTheme,
            onBack = { currentScreen = AppScreen.LOGIN_MOBILE },
            onVerifySuccess = { currentScreen = AppScreen.PROFILE_SETUP }
        )

        AppScreen.PROFILE_SETUP -> ProfileSetupScreen(
            darkTheme = isDarkTheme,
            onContinue = { currentScreen = AppScreen.LANGUAGE_SELECT }
        )

        AppScreen.LANGUAGE_SELECT -> LanguageSelectionScreen(
            darkTheme = isDarkTheme,
            onFinishSetup = { currentScreen = AppScreen.MAIN_APP }
        )

// --- PART 2 YAHAN SE ADD HOGA ---
// File: MusintoApp.kt (Updated Part 2 of 2)

        AppScreen.MAIN_APP -> {
            if (isFullPlayerOpen) {
                MusicPlayerScreen(
                    song = currentSong,
                    isPlaying = isPlaying,
                    progress = audioController.progress,
                    currentTimeText = audioController.currentTimeText,
                    totalDurationText = audioController.totalDurationText,
                    darkTheme = isDarkTheme,
                    onBackClick = { isFullPlayerOpen = false },
                    onPlayPauseToggle = { isPlaying = !isPlaying },
                    onSeek = { fraction -> audioController.seekToFraction(fraction) },
                    onNextClick = playNextTrack,
                    onPreviousClick = {
                        val list = SampleMusicData.trendingSongs
                        val prevIdx = (list.indexOfFirst { it.id == currentSong.id } - 1 + list.size) % list.size
                        currentSong = list[prevIdx]
                        isPlaying = true
                    },
                    onLikeToggle = {
                        currentSong = currentSong.copy(isLiked = !currentSong.isLiked)
                    },
                    onSelectSongFromQueue = { playSong(it) }
                )
            } else if (isAiMixOpen) {
                AiMixScreen(
                    darkTheme = isDarkTheme,
                    onBackClick = { isAiMixOpen = false },
                    onSongClick = { song ->
                        playSong(song)
                        isAiMixOpen = false
                        isFullPlayerOpen = true
                    }
                )
            } else {
                Scaffold(
                    bottomBar = {
                        Column {
                            FloatingMiniPlayer(
                                song = currentSong,
                                isPlaying = isPlaying,
                                progress = audioController.progress,
                                darkTheme = isDarkTheme,
                                onPlayPauseClick = { isPlaying = !isPlaying },
                                onLikeClick = {
                                    currentSong = currentSong.copy(isLiked = !currentSong.isLiked)
                                },
                                onPlayerClick = { isFullPlayerOpen = true }
                            )
                            MusintoBottomBar(
                                selectedTab = selectedTab,
                                darkTheme = isDarkTheme,
                                onTabSelected = { selectedTab = it }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding())
                    ) {
                        when (selectedTab) {
                            BottomNavTab.HOME -> HomeScreen(
                                darkTheme = isDarkTheme,
                                onSongClick = { playSong(it) },
                                onAiMixClick = { isAiMixOpen = true }
                            )

                            BottomNavTab.PODCAST -> PodcastScreen(
                                darkTheme = isDarkTheme,
                                onPlayEpisode = { playSong(it) }
                            )

                            BottomNavTab.SEARCH -> SearchScreen(
                                darkTheme = isDarkTheme,
                                onSongClick = { playSong(it) }
                            )

                            BottomNavTab.LIBRARY -> LibraryScreen(
                                darkTheme = isDarkTheme,
                                onSongClick = { playSong(it) }
                            )

                            BottomNavTab.PROFILE -> ProfileScreen(
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = onToggleTheme,
                                onLanguageClick = { currentScreen = AppScreen.LANGUAGE_SELECT },
                                onLogoutClick = {
                                    isPlaying = false
                                    currentScreen = AppScreen.LOGIN_EMAIL
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
