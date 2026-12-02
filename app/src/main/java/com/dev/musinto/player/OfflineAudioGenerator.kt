// File: OfflineAudioGenerator.kt
package com.dev.musinto.player

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import kotlin.math.PI
import kotlin.math.sin

object OfflineAudioGenerator {

    fun getOrCreateTrackUri(context: Context, trackId: String): Uri {
        val file = File(context.cacheDir, "musinto_track_$trackId.wav")
        if (!file.exists()) {
            val baseFreq = when (trackId) {
                "1" -> 261.63 // C4 Major (Wake Up)
                "2" -> 293.66 // D4 Minor (Geisha)
                "3" -> 329.63 // E4 Ambient (Voyage)
                "4" -> 349.23 // F4 Lo-Fi (The Music In You)
                else -> 392.00 // G4 Synth (Beat)
            }
            writeMelodyWav(file, baseFreq, durationSeconds = 45)
        }
        return Uri.fromFile(file)
    }

    private fun writeMelodyWav(file: File, baseFreq: Double, durationSeconds: Int) {
        val sampleRate = 22050
        val numSamples = sampleRate * durationSeconds
        val dataSize = numSamples * 2
        val totalFileSize = 36 + dataSize

        // Musical chord progression ratios
        val notes = listOf(1.0, 1.25, 1.5, 1.25, 1.125, 1.5, 1.875, 1.5)

        FileOutputStream(file).use { out ->
            // Standard 44-byte WAV Header
            out.write("RIFF".toByteArray())
            out.write(intToLittleEndian(totalFileSize))
            out.write("WAVE".toByteArray())
            out.write("fmt ".toByteArray())
            out.write(intToLittleEndian(16))
            out.write(shortToLittleEndian(1)) // PCM
            out.write(shortToLittleEndian(1)) // Mono
            out.write(intToLittleEndian(sampleRate))
            out.write(intToLittleEndian(sampleRate * 2))
            out.write(shortToLittleEndian(2))
            out.write(shortToLittleEndian(16))
            out.write("data".toByteArray())
            out.write(intToLittleEndian(dataSize))

            val buffer = ByteArray(4096)
            var bufIdx = 0

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val noteIndex = ((t * 1.5).toInt()) % notes.size
                val freq = baseFreq * notes[noteIndex]

                // Soft harmonic synth + gentle beat envelope
                val beatEnv = 0.5 + 0.5 * sin(2.0 * PI * 1.5 * t)
                val wave = (0.6 * sin(2.0 * PI * freq * t) +
                        0.3 * sin(2.0 * PI * (freq * 0.5) * t)) * beatEnv

                val sample = (wave * 14000).toInt().coerceIn(-32767, 32767)
                buffer[bufIdx++] = (sample and 0xFF).toByte()
                buffer[bufIdx++] = ((sample shr 8) and 0xFF).toByte()

                if (bufIdx == buffer.size) {
                    out.write(buffer)
                    bufIdx = 0
                }
            }
            if (bufIdx > 0) out.write(buffer, 0, bufIdx)
        }
    }

    private fun intToLittleEndian(value: Int): ByteArray = byteArrayOf(
        (value and 0xFF).toByte(),
        ((value shr 8) and 0xFF).toByte(),
        ((value shr 16) and 0xFF).toByte(),
        ((value shr 24) and 0xFF).toByte()
    )

    private fun shortToLittleEndian(value: Int): ByteArray = byteArrayOf(
        (value and 0xFF).toByte(),
        ((value shr 8) and 0xFF).toByte()
    )
}
