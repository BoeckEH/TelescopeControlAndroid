package com.example.telescopecontrol.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.telescopecontrol.model.TelescopeStatus
import com.example.telescopecontrol.ui.theme.TelescopeControlTheme
import kotlin.math.abs

@Composable
fun StatusDisplay(
    status: TelescopeStatus,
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
            // Connection Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Telescope Status",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                ConnectionIndicator(isConnected = status.isConnected)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Position Display
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PositionCard(
                    label = "AZ",
                    value = status.azimuth,
                    error = status.azError
                )
                PositionCard(
                    label = "ALT",
                    value = status.altitude,
                    error = status.altError
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Target and Tracking Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Target",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Text(
                        text = status.currentTarget,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Moving",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            StatusIndicator(
                                isActive = status.isMoving,
                                activeText = "Yes",
                                inactiveText = "No",
                                activeColor = Color(0xFFFF9800)
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Tracking",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            StatusIndicator(
                                isActive = status.isTracking,
                                activeText = "Active",
                                inactiveText = "Off",
                                activeColor = Color(0xFF2196F3)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PositionCard(
    label: String,
    value: Double,
    error: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(140.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = String.format("%.4f", value),
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            ErrorDisplay(error = error)
        }
    }
}

@Composable
private fun ErrorDisplay(error: Double) {
    val errorColor = when {
        abs(error) < 0.01 -> Color(0xFF4CAF50) // Green
        abs(error) < 0.1 -> Color(0xFFFF9800)  // Orange
        else -> Color(0xFFF44336)              // Red
    }

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Err:",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            fontSize = 10.sp
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = String.format("%+.4f", error),
            style = MaterialTheme.typography.labelSmall,
            fontFamily = FontFamily.Monospace,
            color = errorColor,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun ConnectionIndicator(isConnected: Boolean) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(if (isConnected) Color(0xFF4CAF50) else Color(0xFFF44336))
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = if (isConnected) "Connected" else "Disconnected",
            style = MaterialTheme.typography.labelSmall,
            color = if (isConnected) Color(0xFF4CAF50) else Color(0xFFF44336)
        )
    }
}

@Composable
private fun StatusIndicator(
    isActive: Boolean,
    activeText: String,
    inactiveText: String,
    activeColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(if (isActive) activeColor else Color.Gray)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = if (isActive) activeText else inactiveText,
            style = MaterialTheme.typography.bodyMedium,
            color = if (isActive) activeColor else Color.Gray,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true, name = "Status Display - Connected")
@Composable
private fun StatusDisplayPreview() {
    TelescopeControlTheme(darkTheme = true) {
        StatusDisplay(
            status = TelescopeStatus(
                azimuth = 45.1234,
                altitude = 30.5678,
                targetAz = 45.0,
                targetAlt = 30.5,
                azError = 0.1234,
                altError = 0.0678,
                azRate = 0.0041,
                altRate = 0.0,
                isTracking = true,
                isMoving = false,
                currentTarget = "M31",
                isConnected = true
            )
        )
    }
}

@Preview(showBackground = true, name = "Status Display - Disconnected")
@Composable
private fun StatusDisplayDisconnectedPreview() {
    TelescopeControlTheme(darkTheme = true) {
        StatusDisplay(
            status = TelescopeStatus(
                azimuth = 0.0,
                altitude = 0.0,
                isConnected = false
            )
        )
    }
}

@Preview(showBackground = true, name = "Status Display - Night Vision")
@Composable
private fun StatusDisplayNightVisionPreview() {
    TelescopeControlTheme(darkTheme = true, nightVisionEnabled = true) {
        StatusDisplay(
            status = TelescopeStatus(
                azimuth = 123.4567,
                altitude = 45.6789,
                targetAz = 123.5,
                targetAlt = 45.7,
                azError = 0.0433,
                altError = -0.0211,
                isTracking = true,
                isMoving = true,
                currentTarget = "Jupiter",
                isConnected = true
            )
        )
    }
}
