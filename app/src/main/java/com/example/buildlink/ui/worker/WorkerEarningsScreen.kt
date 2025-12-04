package com.example.buildlink.ui.worker

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

data class WorkerTransaction(val id: String, val description: String, val amount: Double, val date: String)

@Composable
fun WorkerEarningsScreen(navController: NavController) {
    val weeklyEarnings = 1250.50
    val monthlyEarnings = 5230.75
    val recentTransactions = listOf(
        WorkerTransaction("txn1", "Payment for Kitchen Reno", 600.0, "2024-07-25"),
        WorkerTransaction("txn2", "Payment for Basement Framing", 650.50, "2024-07-22")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text("My Earnings", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("This Week", style = MaterialTheme.typography.titleMedium)
                        Text("₹$weeklyEarnings", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                }
                Card(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("This Month", style = MaterialTheme.typography.titleMedium)
                        Text("₹$monthlyEarnings", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }

        item {
            Text("Recent Transactions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
        }

        items(recentTransactions) { transaction ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(transaction.description, fontWeight = FontWeight.Bold)
                        Text(transaction.date, style = MaterialTheme.typography.bodySmall)
                    }
                    Text("₹${transaction.amount}")
                }
            }
        }

        item {
            Spacer(Modifier.height(16.dp))
            Button(onClick = { /* TODO: Navigate to full history */ }, modifier = Modifier.fillMaxWidth()) {
                Text("View Full Payment History")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkerEarningsScreenPreview() {
    WorkerEarningsScreen(navController = rememberNavController())
}
