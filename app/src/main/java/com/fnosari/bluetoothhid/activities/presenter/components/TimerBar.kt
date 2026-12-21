package com.fnosari.bluetoothhid.activities.presenter.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.fnosari.bluetoothhid.R

/** Elapsed time with start/pause; reset only while paused, to avoid mistaps. */
@Composable
fun TimerBar(time: String, running: Boolean, onToggle: () -> Unit, onReset: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text(time, style = MaterialTheme.typography.displaySmall, modifier = Modifier.weight(1f))
        IconButton(onClick = onToggle) {
            Icon(
                if (running) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                contentDescription = stringResource(
                    if (running) R.string.presenter_timer_pause else R.string.presenter_timer_start
                )
            )
        }
        IconButton(onClick = onReset, enabled = !running) {
            Icon(Icons.Rounded.Refresh, contentDescription = stringResource(R.string.presenter_timer_reset))
        }
    }
}
