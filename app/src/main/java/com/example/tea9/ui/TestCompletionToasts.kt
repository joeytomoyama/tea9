package com.example.tea9.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import com.example.tea9.Tea9ViewModel
import com.example.tea9.practice.TestCompletion
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Official Material 3 snackbar host, inline: no popup window or focus changes. */
@Composable
internal fun TestCompletionToasts(model: Tea9ViewModel, modifier: Modifier = Modifier) {
    val host = remember { SnackbarHostState() }
    val accessibility = LocalAccessibilityManager.current
    val completion = model.completionToast
    LaunchedEffect(completion?.result?.token) {
        completion ?: return@LaunchedEffect
        // Snackbar's own queue, lifecycle and animation; an explicit accessible timeout
        // lets the message last six seconds without blocking or waiting on user input.
        host.currentSnackbarData?.dismiss()
        launch {
            host.showSnackbar(CompletionVisuals(completion))
        }
        val timeout = accessibility?.calculateRecommendedTimeoutMillis(6_000,
            containsIcons = false, containsText = true, containsControls = true) ?: 6_000
        delay(timeout)
        val visible = host.currentSnackbarData
        if ((visible?.visuals as? CompletionVisuals)?.completion?.result?.token == completion.result.token) visible.dismiss()
        model.consumeCompletionToast(completion.result.token)
    }
    SnackbarHost(hostState = host, modifier = modifier.padding(horizontal = 20.dp)) { data ->
        val item = (data.visuals as CompletionVisuals).completion
        Snackbar(modifier = Modifier.fillMaxWidth().testTag("testCompletionToast")
            .semantics { liveRegion = LiveRegionMode.Polite }
            .clickable(onClickLabel = "View test results") {
                data.dismiss()
                model.consumeCompletionToast(item.result.token)
                model.showResult(item.result)
            },
            shape = RoundedCornerShape(12.dp),
            containerColor = MaterialTheme.colorScheme.inverseSurface,
            contentColor = MaterialTheme.colorScheme.inverseOnSurface,
        ) {
            Column {
                Text(item.message, style = MaterialTheme.typography.bodyMedium)
                Text("View results", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

private class CompletionVisuals(val completion: TestCompletion) : androidx.compose.material3.SnackbarVisuals {
    override val message = completion.message
    override val actionLabel: String? = null
    override val withDismissAction = false
    override val duration = SnackbarDuration.Indefinite
}
