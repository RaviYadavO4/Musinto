// File: MusicModels.kt
package com.dev.musinto.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val duration: String,
    val coverIndex: Int,
    val isLiked: Boolean = false,
    val audioUrl: String = "https://wikimedia.org"
)

object SampleMusicData {
    val trendingSongs = listOf(
        Song(
            id = "1",
            title = "Moonlight Sonata",
            artist = "Beethoven Symphony",
            duration = "03:15",
            coverIndex = 0,
            isLiked = true,
            audioUrl = "https://wikimedia.org"
        ),
        Song(
            id = "2",
            title = "Fur Elise (Piano)",
            artist = "Classical Masters",
            duration = "02:55",
            coverIndex = 1,
            isLiked = false,
            audioUrl = "https://wikimedia.org"
        ),
        Song(
            id = "3",
            title = "Spring Vivaldi",
            artist = "Orchestra Ensemble",
            duration = "03:30",
            coverIndex = 2,
            isLiked = true,
            audioUrl = "https://wikimedia.org"
        ),
        Song(
            id = "4",
            title = "Nocturne in E-Flat",
            artist = "Frederic Chopin",
            duration = "04:10",
            coverIndex = 3,
            isLiked = false,
            audioUrl = "https://wikimedia.org"
        ),
        Song(
            id = "5",
            title = "Symphony No. 5",
            artist = "Vienna Philharmonic",
            duration = "02:45",
            coverIndex = 0,
            isLiked = true,
            audioUrl = "https://wikimedia.org"
        )
    )

    val topArtists = listOf(
        "Beethoven" to 0,
        "Arijit Singh" to 1,
        "Vivaldi" to 2,
        "Chopin" to 3
    )

    val moodCategories = listOf("All", "Romantic", "Chill", "Party", "Workout", "Lo-Fi")
}
