/*
 * SPDX-FileCopyrightText: The Android Open Source Project
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package org.lineageos.updater.updates

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.getValue
import androidx.compose.animation.core.animateFloat
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.android.settingslib.spa.debug.UiModePreviews
import com.android.settingslib.spa.framework.theme.SettingsSpace
import com.android.settingslib.spa.framework.theme.SettingsTheme

private val IconSize = 96.dp

@Composable
fun UpdateZeroStatePreference(
    modifier: Modifier = Modifier,
    text: String = "",
    description: String = "",
) {
    val colorScheme = MaterialTheme.colorScheme

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // bitDroid: a turning Bloom cookie with a check in the middle, instead of a plain badge
        val tr = androidx.compose.animation.core.rememberInfiniteTransition(label = "bloom")
        val spin by tr.animateFloat(
            0f, 360f,
            androidx.compose.animation.core.infiniteRepeatable(
                androidx.compose.animation.core.tween(16000, easing = androidx.compose.animation.core.LinearEasing)),
            label = "spin",
        )
        androidx.compose.foundation.layout.Box(
            Modifier.size(IconSize + 28.dp),
            contentAlignment = Alignment.Center,
        ) {
            androidx.compose.foundation.Canvas(Modifier.matchParentSize()) {
                fun cookie(r: Float, lobes: Int, depth: Float, turn: Float) =
                    androidx.compose.ui.graphics.Path().apply {
                        val steps = lobes * 20
                        for (k in 0..steps) {
                            val t = k.toFloat() / steps * 2f * Math.PI.toFloat()
                            val rr = r * (1f + depth * kotlin.math.cos(lobes * t)) / (1f + depth)
                            val x = center.x + rr * kotlin.math.cos(t + turn)
                            val y = center.y + rr * kotlin.math.sin(t + turn)
                            if (k == 0) moveTo(x, y) else lineTo(x, y)
                        }
                        close()
                    }
                val rad = Math.toRadians(spin.toDouble()).toFloat()
                drawPath(cookie(size.minDimension / 2f, 12, 0.08f, rad), colorScheme.primaryContainer)
                drawPath(cookie(size.minDimension / 3f, 8, 0.1f, -rad * 1.4f), colorScheme.primary)
            }
            Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                modifier = Modifier.size(IconSize / 2),
                tint = colorScheme.onPrimary,
            )
        }
        Column(
            modifier = Modifier.padding(
                start = SettingsSpace.medium5,
                top = SettingsSpace.small4,
                end = SettingsSpace.medium5,
                bottom = SettingsSpace.small1,
            ),
            verticalArrangement = Arrangement.spacedBy(SettingsSpace.extraSmall2),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (text.isNotEmpty()) {
                Text(
                    text = text,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.titleMediumEmphasized,
                )
            }
            if (description.isNotEmpty()) {
                Text(
                    text = description,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}

@UiModePreviews
@Composable
private fun UpdateZeroStatePreferencePreview() {
    SettingsTheme {
        UpdateZeroStatePreference(
            text = "No updates available",
            description = "New builds for this device will appear here when available.",
        )
    }
}
