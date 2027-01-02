package com.ryzen.tvremote.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import com.ryzen.tvremote.protocol.RemoteKey

private val KeyHeight = 60.dp

@Composable
fun ControlDeck(
    isMuted: Boolean,
    volumeLevel: Int,
    volumeMax: Int,
    enabled: Boolean,
    onKey: (RemoteKey) -> Unit,
    onKeyboardClick: () -> Unit,
    onVoiceClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scheme = MaterialTheme.colorScheme

    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                NavKey(
                    icon = Icons.AutoMirrored.Rounded.ArrowBack,
                    label = "Back",
                    enabled = enabled,
                    modifier = Modifier.weight(1f)
                ) {
                    onKey(RemoteKey.BACK)
                }

                NavKey(
                    icon = Icons.Rounded.Home,
                    label = "Home",
                    enabled = enabled,
                    modifier = Modifier.weight(1f)
                ) {
                    onKey(RemoteKey.HOME)
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                NavKey(
                    icon = Icons.Rounded.Menu,
                    label = "Menu",
                    enabled = enabled,
                    modifier = Modifier.weight(1f)
                ) {
                    onKey(RemoteKey.MENU)
                }

                IconSurface(
                    icon = Icons.Rounded.Mic,
                    description = "Voice typing",
                    onClick = onVoiceClick,
                    size = KeyHeight,
                    iconSize = 27.dp,
                    color = scheme.primary,
                    contentColor = scheme.onPrimary,
                    enabled = enabled,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconSurface(
                icon = Icons.Rounded.Add,
                description = "Volume up",
                onClick = { onKey(RemoteKey.VOLUME_UP) },
                size = 52.dp,
                iconSize = 25.dp,
                enabled = enabled
            )

            IconSurface(
                icon = if (isMuted) {
                    Icons.AutoMirrored.Rounded.VolumeOff
                } else {
                    Icons.Rounded.VolumeUp
                },
                description = if (isMuted) "Unmute" else "Mute",
                onClick = { onKey(RemoteKey.VOLUME_MUTE) },
                size = 52.dp,
                iconSize = 24.dp,
                color = if (isMuted) scheme.errorContainer else scheme.surfaceContainerHigh,
                contentColor = if (isMuted) scheme.onErrorContainer else scheme.onSurface,
                enabled = enabled
            )

            IconSurface(
                icon = Icons.Rounded.Remove,
                description = "Volume down",
                onClick = { onKey(RemoteKey.VOLUME_DOWN) },
                size = 52.dp,
                iconSize = 25.dp,
                enabled = enabled
            )
        }
    }
}

@Composable
private fun NavKey(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    enabled: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    PressSurface(
        onClick = onClick,
        modifier = modifier.height(KeyHeight),
        enabled = enabled,
        description = label
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            androidx.compose.material3.Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1
            )
        }
    }
}
