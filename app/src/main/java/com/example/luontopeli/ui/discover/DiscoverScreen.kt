package com.example.luontopeli.ui.discover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.luontopeli.data.local.entity.NatureSpot
import com.example.luontopeli.viewmodel.DiscoverViewModel
import com.example.luontopeli.viewmodel.toFormattedDate
import java.io.File
import java.util.Locale

@Composable
fun DiscoverScreen(viewModel: DiscoverViewModel = viewModel()) {
    val spots by viewModel.allSpots.collectAsState(initial = emptyList())

    if (spots.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Nature, null,
                    modifier = Modifier.size(64.dp), tint = Color.Gray)
                Text("Ei löytöjä vielä", modifier = Modifier.padding(8.dp))
                Text("Ota kuva kasveista kameralla!",
                    style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = String.format(Locale.ENGLISH, "%d löytöä", spots.size),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(spots, key = { it.id }) { spot ->
                NatureSpotCard(
                    spot = spot,
                    onDelete = { viewModel.deleteSpot(spot) }
                )
            }
        }
    }
}

@Composable
fun NatureSpotCard(
    spot: NatureSpot,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {

                val imageModel = spot.imageLocalPath?.let { File(it) }
                if (imageModel != null) {
                    AsyncImage(
                        model = imageModel,
                        contentDescription = spot.plantLabel,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(110.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                } else {
                    Box(
                        modifier = Modifier.size(110.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Nature, null, modifier = Modifier.size(40.dp))
                    }
                }

                Spacer(Modifier.width(16.dp))


                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = spot.plantLabel ?: "Tuntematon",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(Modifier.height(4.dp))

                    spot.confidence?.let { conf ->
                        Text(
                            text = String.format(Locale.ENGLISH, "%.0f%% varmuus", conf * 100),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = spot.timestamp.toFormattedDate(),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }


            IconButton(
                onClick = onDelete,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Poista",
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                )
            }
        }
    }
}
