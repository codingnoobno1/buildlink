package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class MilestoneStatus(val name: String, val completed: Boolean, val progress: Float)

@Composable
fun MilestoneTrackerScreen(navController: NavController) {
    val milestones = listOf(
        MilestoneStatus("Foundation", true, 1.0f),
        MilestoneStatus("Framing", true, 1.0f),
        MilestoneStatus("Plumbing & Electrical", false, 0.5f),
        MilestoneStatus("Drywall", false, 0.0f),
        MilestoneStatus("Painting", false, 0.0f),
        MilestoneStatus("Final Inspection", false, 0.0f)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text("Milestone Tracker", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        items(milestones) { milestone ->
            MilestoneItem(milestone)
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun MilestoneItem(milestone: MilestoneStatus) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (milestone.completed) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                contentDescription = if (milestone.completed) "Completed" else "Incomplete",
                tint = if (milestone.completed) Color(0xFF4CAF50) else Color.Gray
            )
            Column(modifier = Modifier.padding(start = 16.dp).weight(1f)) {
                Text(milestone.name, fontWeight = FontWeight.Bold)
                LinearProgressIndicator(progress = milestone.progress, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MilestoneTrackerScreenPreview() {
    MilestoneTrackerScreen(navController = rememberNavController())
}
