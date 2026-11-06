package com.example.tea9

import android.media.AudioAttributes
import android.media.AudioManager
import android.os.Build
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.core.app.ActivityScenario
import com.example.tea9.ui.recallAudioAttributes
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RecallAudioTest {
    @Test fun rewardAudioAndVolumeButtonsUseMediaStream() {
        val attributes = recallAudioAttributes()
        assertEquals(AudioAttributes.USAGE_MEDIA, attributes.usage)
        if (Build.VERSION.SDK_INT >= 26) {
            assertEquals(AudioManager.STREAM_MUSIC, attributes.volumeControlStream)
        }
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            scenario.onActivity { activity ->
                assertEquals(AudioManager.STREAM_MUSIC, activity.volumeControlStream)
            }
        }
    }
}
