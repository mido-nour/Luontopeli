package com.example.luontopeli.ui.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.luontopeli.viewmodel.StatsViewModel
import com.example.luontopeli.viewmodel.formatDistance
import java.util.Locale

@Composable
fun StatsScreen(viewModel: StatsViewModel = viewModel()) {
    val totalSteps by viewModel.totalSteps.collectAsState()
    val totalDistance by viewModel.totalDistance.collectAsState()
    val totalSpotsCount by viewModel.totalSpotsCount.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tilastot",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 24.dp)
        )


        StatCard(
            label = "Kokonaisaskeleet",
            value = String.format(Locale.ENGLISH, "%d", totalSteps),
            unit = "askelta",
            icon = Icons.Default.DirectionsWalk
        )

        Spacer(modifier = Modifier.height(16.dp))


        StatCard(
            label = "Kokonaismatka",
            value = formatDistance(totalDistance),
            unit = "",
            icon = Icons.Default.Route
        )

        Spacer(modifier = Modifier.height(16.dp))


        StatCard(
            label = "Löydöt yhteensä",
            value = String.format(Locale.ENGLISH, "%d", totalSpotsCount),
            unit = "kpl",
            icon = Icons.Default.Nature
        )
    }
}

@Composable
fun StatCard(label: String, value: String, unit: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(24.dp))
            Column {
                Text(text = label, style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = value,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (unit.isNotEmpty()) {
                        Text(
                            text = " $unit",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
