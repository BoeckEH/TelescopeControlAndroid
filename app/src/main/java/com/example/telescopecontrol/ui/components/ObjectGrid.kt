package com.example.telescopecontrol.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.telescopecontrol.model.ObjectCategory
import com.example.telescopecontrol.model.SkyObject
import com.example.telescopecontrol.model.skyObjects
import com.example.telescopecontrol.ui.theme.TelescopeControlTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ObjectGrid(
    currentTarget: String,
    isLoading: Boolean,
    onObjectSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf<ObjectCategory?>(null) }

    val filteredObjects = if (selectedCategory != null) {
        skyObjects.filter { it.category == selectedCategory }
    } else {
        skyObjects
    }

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
                text = "Sky Objects",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Category Filter
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryChip(
                    label = "All",
                    selected = selectedCategory == null,
                    onClick = { selectedCategory = null }
                )
                ObjectCategory.entries.forEach { category ->
                    CategoryChip(
                        label = category.name.replace("_", " "),
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Object Buttons
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filteredObjects.forEach { obj ->
                    ObjectButton(
                        skyObject = obj,
                        isSelected = currentTarget.equals(obj.name, ignoreCase = true),
                        isLoading = isLoading,
                        onClick = { onObjectSelected(obj.name) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, style = MaterialTheme.typography.labelSmall) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
private fun ObjectButton(
    skyObject: SkyObject,
    isSelected: Boolean,
    isLoading: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when (skyObject.category) {
        ObjectCategory.PLANET -> Color(0xFF2196F3)
        ObjectCategory.STAR -> Color(0xFFFFD54F)
        ObjectCategory.DEEP_SKY -> Color(0xFF9C27B0)
        ObjectCategory.SOLAR_SYSTEM -> Color(0xFFFF9800)
    }

    val contentColor = when (skyObject.category) {
        ObjectCategory.STAR -> Color.Black
        else -> Color.White
    }

    FilterChip(
        selected = isSelected,
        onClick = onClick,
        enabled = !isLoading,
        label = {
            Text(
                text = skyObject.displayName,
                style = MaterialTheme.typography.labelMedium
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = backgroundColor.copy(alpha = 0.2f),
            labelColor = backgroundColor,
            selectedContainerColor = backgroundColor,
            selectedLabelColor = contentColor
        )
    )
}

@Preview(showBackground = true, name = "Object Grid - Normal")
@Composable
private fun ObjectGridPreview() {
    TelescopeControlTheme(darkTheme = true) {
        ObjectGrid(
            currentTarget = "Jupiter",
            isLoading = false,
            onObjectSelected = {}
        )
    }
}

@Preview(showBackground = true, name = "Object Grid - Night Vision")
@Composable
private fun ObjectGridNightVisionPreview() {
    TelescopeControlTheme(darkTheme = true, nightVisionEnabled = true) {
        ObjectGrid(
            currentTarget = "M31",
            isLoading = false,
            onObjectSelected = {}
        )
    }
}
