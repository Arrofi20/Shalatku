package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class LogCell(val day: String, val doneCount: Int)

val sampleLog = listOf(
    LogCell("Sen", 5),
    LogCell("Sel", 4),
    LogCell("Rab", 5),
    LogCell("Kam", 3),
    LogCell("Jum", 5),
    LogCell("Sab", 4),
    LogCell("Min", 2),
)

@Composable
fun LogScreen(cells: List<LogCell>, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Text("Log", style = MaterialTheme.typography.headlineMedium)
        Text("Prayers done per day (sample data)", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cells) { cell ->
                Card(Modifier.fillMaxWidth()) {
                    Column(
                        Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(cell.day, style = MaterialTheme.typography.labelLarge)
                        Text("${cell.doneCount}/5", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}