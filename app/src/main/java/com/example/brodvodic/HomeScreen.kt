package com.example.brodvodic

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

val categories = listOf("Sve", "Povijest", "Kultura", "Priroda")

@Composable
fun HomeScreen() {
    // State: lista znamenitosti, tekst pretrage i odabrana kategorija
    val landmarks = remember { mutableStateListOf(*allLandmarks.toTypedArray()) }
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Sve") }

    // Lista koja se prikazuje računa se iz originalne liste, pretrage i kategorije
    val visibleLandmarks = landmarks.filter { landmark ->
        (selectedCategory == "Sve" || landmark.category == selectedCategory) &&
            landmark.name.contains(query.trim(), ignoreCase = true)
    }

    val visitedCount = landmarks.count { it.visited }
    val progress = visitedCount.toFloat() / landmarks.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Brod Vodič",
            style = MaterialTheme.typography.headlineMedium
        )

        ProgressCard(visitedCount = visitedCount, total = landmarks.size, progress = progress)

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Pretraži znamenitosti") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = { selectedCategory = category },
                    label = { Text(category) }
                )
            }
        }

        if (visibleLandmarks.isEmpty()) {
            Text("Nema rezultata")
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(visibleLandmarks, key = { it.id }) { landmark ->
                LandmarkCard(
                    landmark = landmark,
                    onVisitedChange = { checked ->
                        // Pronađi znamenitost u originalnoj listi i zamijeni je kopijom
                        val index = landmarks.indexOfFirst { it.id == landmark.id }
                        landmarks[index] = landmark.copy(visited = checked)
                    }
                )
            }
        }
    }
}

@Composable
fun ProgressCard(visitedCount: Int, total: Int, progress: Float) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Moj obilazak",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Posjećeno: $visitedCount/$total")
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun LandmarkCard(landmark: Landmark, onVisitedChange: (Boolean) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = landmark.visited,
                onCheckedChange = onVisitedChange
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = landmark.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(text = landmark.category)
                Text(text = landmark.description)
            }
        }
    }
}
