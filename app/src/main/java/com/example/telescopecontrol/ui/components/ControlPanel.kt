package com.example.telescopecontrol.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.telescopecontrol.ui.theme.TelescopeControlTheme

@Composable
fun ControlPanel(
    isTracking: Boolean,
    isLoading: Boolean,
    trackImmediately: Boolean,
    nightVisionEnabled: Boolean,
    onStartTracking: () -> Unit,
    onStopTracking: () -> Unit,
    onStop: () -> Unit,
    onAdjustAz: (Int) -> Unit,
    onAdjustAlt: (Int) -> Unit,
    onSyncPolaris: () -> Unit,
    onTrackImmediatelyChanged: (Boolean) -> Unit,
    onNightVisionChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    // Night vision colors for buttons that use explicit colors
    val startTrackingColor = if (nightVisionEnabled) Color(0xFF4D0000) else Color(0xFF4CAF50)
    val stopTrackingColor = if (nightVisionEnabled) Color(0xFF660000) else Color(0xFFFF9800)
    val stopButtonColor = if (nightVisionEnabled) Color(0xFF330000) else Color(0xFF757575)
    val syncPolarisColor = if (nightVisionEnabled) Color(0xFF4D0000) else Color(0xFF2196F3)
    val emergencyStopColor = if (nightVisionEnabled) Color(0xFF8B0000) else Color(0xFFF44336)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Controls",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Tracking Controls
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartTracking,
                    enabled = !isLoading && !isTracking,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = startTrackingColor
                    )
                ) {
                    Text("Start Tracking")
                }
                Button(
                    onClick = onStopTracking,
                    enabled = !isLoading && isTracking,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = stopTrackingColor
                    )
                ) {
                    Text("Stop Tracking")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Track Immediately Checkbox
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = trackImmediately,
                    onCheckedChange = onTrackImmediatelyChanged,
                    enabled = !isLoading
                )
                Text(
                    text = "Track immediately after acquisition",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Night Vision Checkbox
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = nightVisionEnabled,
                    onCheckedChange = onNightVisionChanged
                )
                Text(
                    text = "Night vision mode",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Manual Adjustments Section
            Text(
                text = "Manual Adjustments",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Azimuth Adjustment (CCW / Stop / CW)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AZ",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(32.dp)
                )
                OutlinedButton(
                    onClick = { onAdjustAz(-1) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("CCW")
                }
                Button(
                    onClick = { onAdjustAz(0) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = stopButtonColor
                    )
                ) {
                    Text("Stop")
                }
                OutlinedButton(
                    onClick = { onAdjustAz(1) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("CW")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Altitude Adjustment (Down / Stop / Up)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ALT",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(32.dp)
                )
                OutlinedButton(
                    onClick = { onAdjustAlt(-1) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Down")
                }
                Button(
                    onClick = { onAdjustAlt(0) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = stopButtonColor
                    )
                ) {
                    Text("Stop")
                }
                OutlinedButton(
                    onClick = { onAdjustAlt(1) },
                    enabled = !isLoading,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Up")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Sync to Polaris
            Button(
                onClick = onSyncPolaris,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = syncPolarisColor
                )
            ) {
                Text(
                    text = "Sync to Polaris",
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Emergency Stop
            Button(
                onClick = onStop,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = emergencyStopColor
                )
            ) {
                Text(
                    text = "EMERGENCY STOP",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Control Panel - Normal")
@Composable
private fun ControlPanelPreview() {
    TelescopeControlTheme(darkTheme = true) {
        ControlPanel(
            isTracking = false,
            isLoading = false,
            trackImmediately = true,
            nightVisionEnabled = false,
            onStartTracking = {},
            onStopTracking = {},
            onStop = {},
            onAdjustAz = {},
            onAdjustAlt = {},
            onSyncPolaris = {},
            onTrackImmediatelyChanged = {},
            onNightVisionChanged = {}
        )
    }
}

@Preview(showBackground = true, name = "Control Panel - Tracking")
@Composable
private fun ControlPanelTrackingPreview() {
    TelescopeControlTheme(darkTheme = true) {
        ControlPanel(
            isTracking = true,
            isLoading = false,
            trackImmediately = false,
            nightVisionEnabled = false,
            onStartTracking = {},
            onStopTracking = {},
            onStop = {},
            onAdjustAz = {},
            onAdjustAlt = {},
            onSyncPolaris = {},
            onTrackImmediatelyChanged = {},
            onNightVisionChanged = {}
        )
    }
}

@Preview(showBackground = true, name = "Control Panel - Night Vision")
@Composable
private fun ControlPanelNightVisionPreview() {
    TelescopeControlTheme(darkTheme = true, nightVisionEnabled = true) {
        ControlPanel(
            isTracking = false,
            isLoading = false,
            trackImmediately = true,
            nightVisionEnabled = true,
            onStartTracking = {},
            onStopTracking = {},
            onStop = {},
            onAdjustAz = {},
            onAdjustAlt = {},
            onSyncPolaris = {},
            onTrackImmediatelyChanged = {},
            onNightVisionChanged = {}
        )
    }
}
