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
import androidx.compose.ui.unit.dp

@Composable
fun ControlPanel(
    isTracking: Boolean,
    isLoading: Boolean,
    trackImmediately: Boolean,
    onStartTracking: () -> Unit,
    onStopTracking: () -> Unit,
    onStop: () -> Unit,
    onAdjustAz: (Int) -> Unit,
    onAdjustAlt: (Int) -> Unit,
    onSyncPolaris: () -> Unit,
    onTrackImmediatelyChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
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
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Text("Start Tracking")
                }
                Button(
                    onClick = onStopTracking,
                    enabled = !isLoading && isTracking,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF9800)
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
                        containerColor = Color(0xFF757575)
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
                        containerColor = Color(0xFF757575)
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
                    containerColor = Color(0xFF2196F3)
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
                    containerColor = Color(0xFFF44336)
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
