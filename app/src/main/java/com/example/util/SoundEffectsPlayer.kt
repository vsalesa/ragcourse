package com.example.util

import android.media.AudioManager
import android.media.ToneGenerator

enum class UiSoundType {
    CLICK,
    SUCCESS,
    ERROR,
    TOGGLE,
}

class SoundEffectsPlayer {
    private val toneGenerator: ToneGenerator? = runCatching {
        ToneGenerator(AudioManager.STREAM_SYSTEM, 42)
    }.getOrNull()

    fun play(type: UiSoundType, enabled: Boolean) {
        if (!enabled) return
        val gen = toneGenerator ?: return
        runCatching {
            when (type) {
                UiSoundType.CLICK -> gen.startTone(ToneGenerator.TONE_PROP_BEEP, 35)
                UiSoundType.TOGGLE -> gen.startTone(ToneGenerator.TONE_PROP_ACK, 55)
                UiSoundType.SUCCESS -> gen.startTone(ToneGenerator.TONE_PROP_BEEP2, 110)
                UiSoundType.ERROR -> gen.startTone(ToneGenerator.TONE_PROP_NACK, 120)
            }
        }
    }

    fun release() {
        runCatching { toneGenerator?.release() }
    }
}
