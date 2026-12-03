package org.company.app.presentation.ui.components.common

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

/**
 * User accounts are served by the platform's own backend (registration/login endpoints), which is
 * not connected yet. Rather than a dead button, say so plainly.
 */
@Composable
fun SignInNotice(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Outlined.AccountCircle, contentDescription = null) },
        title = { Text("Accounts aren't available yet") },
        text = {
            Text(
                "Sign-in, channels, subscriptions and comments need this platform's backend, " +
                    "which hasn't been connected yet. You can still browse once videos are published."
            )
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Got it") } },
    )
}
