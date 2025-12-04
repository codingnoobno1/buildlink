package com.example.buildlink.ui.worker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class TaskDetails(val id: String, val title: String, val description: String, val materials: List<String>)

@Composable
fun TaskDetailsScreen(navController: NavController, taskId: String) {
    // In a real app, you would fetch this from a ViewModel based on the taskId
    val taskDetails = TaskDetails(
        id = taskId,
        title = "Install kitchen sink",
        description = "Install the new sink and faucet in the kitchen. Connect the hot and cold water lines and check for leaks.",
        materials = listOf("Sink", "Faucet", "Plumber's putty", "Wrench")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(taskDetails.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(taskDetails.description, style = MaterialTheme.typography.bodyLarge)

        Spacer(Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Required Materials", fontWeight = FontWeight.Bold)
                taskDetails.materials.forEach { material ->
                    Text("- $material")
                }
            }
        }

        Spacer(Modifier.weight(1f))

        Button(onClick = { /* TODO: Mark task as complete */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Mark as Complete")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskDetailsScreenPreview() {
    TaskDetailsScreen(navController = rememberNavController(), taskId = "task1")
}
