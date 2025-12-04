package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class BudgetSummary(val total: Double, val spent: Double, val remaining: Double)
data class Expense(val name: String, val category: String, val amount: Double, val date: String, val icon: ImageVector)

@Composable
fun BudgetTrackerScreen(navController: NavController) {
    val summary = BudgetSummary(total = 20000.0, spent = 12500.0, remaining = 7500.0)
    val expenses = listOf(
        Expense("Cement Bags", "Materials", 1200.0, "2024-07-20", Icons.Default.Home),
        Expense("Labor: Framing", "Labor", 3000.0, "2024-07-22", Icons.Default.Handyman),
        Expense("Kitchen Tiles", "Materials", 800.0, "2024-07-25", Icons.Default.Home),
    )

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                Text("Budget Tracker", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
            }

            item {
                BudgetSummaryCard(summary)
                Spacer(Modifier.height(24.dp))
            }

            item {
                Text("Expenses", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
            }

            items(expenses) { expense ->
                ExpenseItem(expense)
                Spacer(Modifier.height(8.dp))
            }
        }

        FloatingActionButton(
            onClick = { /* TODO: Navigate to an Add Expense screen */ },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add Expense")
        }
    }
}

@Composable
fun BudgetSummaryCard(summary: BudgetSummary) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Total Budget: ₹${summary.total}", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = (summary.spent / summary.total).toFloat(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Spent: ₹${summary.spent}", color = Color.Red, fontWeight = FontWeight.SemiBold)
                Text("Remaining: ₹${summary.remaining}", color = Color(0xFF4CAF50), fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = expense.icon,
                contentDescription = expense.category,
                modifier = Modifier.size(40.dp).padding(end = 16.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(expense.name, fontWeight = FontWeight.Bold)
                Text(expense.category, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Text("₹${expense.amount}", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BudgetTrackerScreenPreview() {
    BudgetTrackerScreen(navController = rememberNavController())
}
