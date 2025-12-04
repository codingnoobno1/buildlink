package com.example.buildlink.ui.client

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

data class MaterialRequestDetails(val id: String, val name: String, val quantity: Int, val date: String, val status: String, val supplier: String, val trackingNumber: String)

@Composable
fun MaterialRequestDetailsScreen(navController: NavController, requestId: String) {
    // In a real app, you would fetch this from a ViewModel based on the requestId
    val details = MaterialRequestDetails(
        id = requestId,
        name = "Steel Rebar (1 Ton)",
        quantity = 1,
        date = "2024-07-22",
        status = "Shipped",
        supplier = "Global Steel Corp",
        trackingNumber = "GSC-987654321"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(details.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Quantity: ${details.quantity}", style = MaterialTheme.typography.bodyLarge)
        Text("Requested on: ${details.date}", style = MaterialTheme.typography.bodySmall)

        Spacer(Modifier.height(24.dp))

        StatusTracker(status = details.status)

        Spacer(Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Supplier Information", fontWeight = FontWeight.Bold)
                Text("Supplier: ${details.supplier}")
                Text("Tracking #: ${details.trackingNumber}")
            }
        }

        Spacer(Modifier.weight(1f))

        Button(onClick = { /* TODO: Contact supplier */ }, modifier = Modifier.fillMaxWidth()) {
            Text("Contact Supplier")
        }
    }
}

@Composable
fun StatusTracker(status: String) {
    // This would be a more complex, visually rich component in a real app
    Column {
        Text("Status: $status", fontWeight = FontWeight.Bold)
        // TODO: Implement a visual tracker (e.g., with icons and lines)
    }
}

@Preview(showBackground = true)
@Composable
fun MaterialRequestDetailsScreenPreview() {
    MaterialRequestDetailsScreen(navController = rememberNavController(), requestId = "req2")
}
