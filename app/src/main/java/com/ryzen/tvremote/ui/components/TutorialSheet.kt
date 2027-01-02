
package com.ryzen.tvremote.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Gamepad
import androidx.compose.material.icons.rounded.Keyboard
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TutorialSheet(onDismiss: () -> Unit) {
    val scheme = MaterialTheme.colorScheme

    RemoteSheet(
        title = "Quick tour",
        subtitle = "Three things worth knowing.",
        onDismiss = onDismiss
    ) {
        Group {
            GroupRow(
                0, 3,
                title = "Navigate with the D-pad",
                subtitle = "Use the directional buttons to move around your TV. Press OK to select. Hold an arrow to keep moving.",
                icon = Icons.Rounded.Gamepad,
                iconBackground = scheme.primaryContainer,
                iconTint = scheme.onPrimaryContainer
            )
            GroupRow(
                1, 3,
                title = "Jump straight to an app",
                subtitle = "Tap a shortcut to open it on the TV. Press and hold one to edit, move or remove it.",
                icon = Icons.Rounded.Apps,
                iconBackground = scheme.primaryContainer,
                iconTint = scheme.onPrimaryContainer
            )
            GroupRow(
                2, 3,
                title = "Type with your phone",
                subtitle = "The keyboard button sends searches and passwords to the TV as you type.",
                icon = Icons.Rounded.Keyboard,
                iconBackground = scheme.tertiaryContainer,
                iconTint = scheme.onTertiaryContainer
            )
        }

        Spacer(Modifier.height(20.dp))
        ExpressiveButton("Got it", onDismiss, modifier = Modifier.fillMaxWidth())
    }
}
