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
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class ChangeOrder(val id: String, val description: String, val status: String, val date: String)

@Composable
fun ChangeOrderListScreen(navController: NavController) {
    val changeOrders = listOf(
        ChangeOrder("co1", "Add kitchen island", "Approved", "2024-07-25"),
        ChangeOrder("co2", "Change bathroom tiles", "Pending", "2024-07-28"),
        ChangeOrder("co3", "Upgrade to smart thermostat", "Rejected", "2024-07-29")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text("Change Order Requests", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        items(changeOrders) { order ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(modifier = Modifier.padding(16.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(order.description, fontWeight = FontWeight.Bold)
                        Text("Submitted: ${order.date}", style = MaterialTheme.typography.bodySmall)
                    }
                    Text(
                        text = order.status,
                        color = when (order.status) {
                            "Approved" -> Color(0xFF4CAF50)
                            "Pending" -> Color(0xFFFFC107)
                            else -> Color.Red
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChangeOrderListScreenPreview() {
    ChangeOrderListScreen(navController = rememberNavController())
}
