package com.ryzen.tvremote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ryzen.tvremote.apps.AppPresets
import com.ryzen.tvremote.apps.AppShortcut

@Composable
fun AppTileIcon(
    name: String,
    color: Color,
    modifier: Modifier = Modifier,
    size: androidx.compose.ui.unit.Dp = 60.dp,
    presetId: String? = null
) {
    val scheme = MaterialTheme.colorScheme
    IconSurface(
        icon = when (presetId) {
            "youtube" -> androidx.compose.material.icons.Icons.Rounded.SmartDisplay
            "primevideo" -> androidx.compose.material.icons.Icons.Rounded.PlayCircle
            else -> androidx.compose.material.icons.Icons.Rounded.Apps
        },
        description = name,
        onClick = {},
        size = size,
        color = color.copy(alpha = 0.12f),
        contentColor = color,
        modifier = modifier
    )
}

@Composable
fun AppStrip(
    shortcuts: List<AppShortcut>,
    onLaunch: (AppShortcut) -> Unit,

    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val scheme = MaterialTheme.colorScheme

    val fixedApps = remember {
        AppPresets.all
            .filter { it.id == "youtube" || it.id == "primevideo" }
            .map { it.toShortcut() }
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(
                    listOf(scheme.surfaceContainerLow, scheme.surfaceContainer)
                ),
                RoundedCornerShape(22.dp)
            )
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        fixedApps.forEach { app ->
            val appColor = Color(app.colorArgb)

            IconSurface(
                icon = when (app.presetId) {
                    "youtube" -> androidx.compose.material.icons.Icons.Rounded.SmartDisplay
                    else -> androidx.compose.material.icons.Icons.Rounded.PlayCircle
                },
                description = "Open ${app.name}",
                onClick = { onLaunch(app) },
                size = 54.dp,
                color = appColor.copy(alpha = 0.12f),
                contentColor = appColor,
                enabled = enabled
            )
        }
    }
}
