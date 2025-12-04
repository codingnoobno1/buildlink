package com.example.buildlink.ui.worker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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

data class TaskSummary(val assignedTasks: Int, val completedTasks: Int)
data class ScheduleSummary(val today: String, val nextTask: String)
data class EarningsSummary(val weekly: Double, val monthly: Double)

@Composable
fun WorkerDashboard(navController: NavController) {
    val tasks = TaskSummary(assignedTasks = 10, completedTasks = 3)
    val schedule = ScheduleSummary(today = "Site A - Framing", nextTask = "Site B - Plumbing Prep")
    val earnings = EarningsSummary(weekly = 1200.0, monthly = 4800.0)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text("Worker Dashboard", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        item {
            Button(onClick = { /* TODO: Clock in/out */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Clock In")
            }
            Spacer(Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth().clickable { navController.navigate("task_list") }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Tasks", style = MaterialTheme.typography.titleLarge)
                    Text("Assigned: ${tasks.assignedTasks}")
                    Text("Completed: ${tasks.completedTasks}")
                }
            }
            Spacer(Modifier.height(16.dp))
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Schedule", style = MaterialTheme.typography.titleLarge)
                    Text("Today: ${schedule.today}")
                    Text("Next: ${schedule.nextTask}")
                }
            }
            Spacer(Modifier.height(16.dp))
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth().clickable { navController.navigate("worker_earnings") }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Earnings", style = MaterialTheme.typography.titleLarge)
                    Text("This Week: ₹${earnings.weekly}")
                    Text("This Month: ₹${earnings.monthly}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkerDashboardPreview() {
    WorkerDashboard(navController = rememberNavController())
}
