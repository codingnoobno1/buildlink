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

data class ServiceDetails(val id: String, val name: String, val description: String, val price: Double)

@Composable
fun ServiceSelectionScreen(navController: NavController, serviceId: String) {
    // In a real app, you would fetch this from a ViewModel based on the serviceId
    val serviceDetails = ServiceDetails(
        id = serviceId,
        name = "Professional Plumbing Services",
        description = "Our certified plumbers handle everything from leaky faucets to full pipe installations. We guarantee quality work and timely service.",
        price = 49.99 // Starting price
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(serviceDetails.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Starting at ₹${serviceDetails.price}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Service Scope", fontWeight = FontWeight.Bold)
                Text(serviceDetails.description)
            }
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { navController.navigate("service_request_form/${serviceDetails.id}") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Request This Service")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServiceSelectionScreenPreview() {
    ServiceSelectionScreen(navController = rememberNavController(), serviceId = "plumbing")
}
