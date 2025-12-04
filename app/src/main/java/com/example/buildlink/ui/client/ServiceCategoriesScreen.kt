package com.example.buildlink.ui.client

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Carpenter
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.Foundation
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.Roofing
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class ServiceCategory(
    val id: String, 
    val name: String, 
    val icon: ImageVector, 
    val serviceCount: Int
)

@Composable
fun ServiceCategoriesScreen(navController: NavController) {
    val categories = listOf(
        ServiceCategory("plumbing", "Plumbing", Icons.Filled.Plumbing, 12),
        ServiceCategory("electrical", "Electrical", Icons.Filled.ElectricalServices, 8),
        ServiceCategory("painting", "Painting", Icons.Filled.FormatPaint, 15),
        ServiceCategory("carpentry", "Carpentry", Icons.Filled.Carpenter, 10),
        ServiceCategory("masonry", "Masonry", Icons.Filled.Foundation, 5),
        ServiceCategory("roofing", "Roofing", Icons.Filled.Roofing, 7)
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Browse Services", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            modifier = Modifier.padding(top = 16.dp)
        ) {
            items(categories) { category ->
                ServiceCategoryCard(category) { 
                    navController.navigate("service_selection/${category.id}") 
                }
            }
        }
    }
}

@Composable
fun ServiceCategoryCard(category: ServiceCategory, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .aspectRatio(1f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(16.dp).align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(category.icon, contentDescription = category.name, modifier = Modifier.padding(bottom = 8.dp), tint = MaterialTheme.colorScheme.primary)
                Text(text = category.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Surface(
                modifier = Modifier.align(Alignment.TopEnd).padding(8.dp),
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Text("${category.serviceCount}", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ServiceCategoriesScreenPreview() {
    ServiceCategoriesScreen(navController = rememberNavController())
}
