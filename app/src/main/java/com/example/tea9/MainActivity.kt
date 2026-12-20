package com.example.tea9

import android.media.AudioManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.BackHandler
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.runtime.*
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tea9.ui.Tea9App
import com.example.tea9.ui.theme.Tea9Theme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        volumeControlStream = AudioManager.STREAM_MUSIC
        enableEdgeToEdge()
        setContent { Tea9Theme { PracticeScreen() } }
    }
}

/** Kept as an entry point for the IME and UI instrumentation checks. */
@Composable
fun PracticeScreen(model: Tea9ViewModel = viewModel()) {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    DisposableEffect(lifecycle, model) {
        model.setPracticeForeground(lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED))
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> model.setPracticeForeground(true)
                Lifecycle.Event.ON_STOP -> model.setPracticeForeground(false)
                else -> Unit
            }
        }
        lifecycle.addObserver(observer)
        onDispose {
            lifecycle.removeObserver(observer)
            model.setPracticeForeground(false)
        }
    }
    LaunchedEffect(model.route, model.session != null) {
        while (model.route == "practice") {
            model.tick()
            delay(100)
        }
    }
    BackHandler(enabled = model.route != "stories") {
        when {
            model.route == "result" -> model.dismissResult()
            model.route == "practice" && model.session?.lookupIndex != null -> model.dismissLookup()
            else -> model.back()
        }
    }
    Tea9App(model)
}
