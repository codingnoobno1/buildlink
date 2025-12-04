package com.example.buildlink.ui.client

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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

data class MaterialRequest(
    val id: String, 
    val name: String, 
    val status: String, 
    val date: String,
    val icon: ImageVector
)

@Composable
fun MaterialRequestsScreen(navController: NavController) {
    val requests = listOf(
        MaterialRequest("req1", "Cement Bags (50)", "Delivered", "2024-07-20", Icons.Default.CheckCircle),
        MaterialRequest("req2", "Steel Rebar (1 Ton)", "Ordered", "2024-07-22", Icons.Default.LocalShipping),
        MaterialRequest("req3", "Kitchen Tiles (200 sqft)", "Pending Approval", "2024-07-25", Icons.Default.HourglassTop),
        MaterialRequest("req4", "Pipes and Fittings", "Delivered", "2024-07-18", Icons.Default.CheckCircle)
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Material Requests", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            LazyColumn(
                modifier = Modifier.padding(top = 16.dp)
            ) {
                items(requests) { request ->
                    MaterialRequestCard(request) { 
                        navController.navigate("material_request_details/${request.id}") 
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }
        }

        FloatingActionButton(
            onClick = { navController.navigate("material_request_form") },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Add Material Request")
        }
    }
}

@Composable
fun MaterialRequestCard(request: MaterialRequest, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(request.icon, contentDescription = request.status, tint = when (request.status) {
                "Delivered" -> Color(0xFF4CAF50)
                "Ordered" -> Color(0xFFFFC107)
                else -> Color.Gray
            })
            Column(modifier = Modifier.padding(start = 16.dp).weight(1f)) {
                Text(request.name, fontWeight = FontWeight.Bold)
                Text(request.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Text(request.status, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MaterialRequestsScreenPreview() {
    MaterialRequestsScreen(navController = rememberNavController())
}
