package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

data class Review(val projectName: String, val rating: Float, val reviewText: String)

@Composable
fun MyReviewsScreen(navController: NavController) {
    val reviews = listOf(
        Review("Modern Kitchen Renovation", 4.5f, "Great work, but a bit over budget."),
        Review("Bathroom Remodel", 5.0f, "Absolutely perfect! On time and under budget.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("My Reviews", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(reviews) { review ->
                Card(modifier = Modifier.padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(review.projectName, fontWeight = FontWeight.Bold)
                        Text("Rating: ${review.rating} / 5.0")
                        Text(review.reviewText)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyReviewsScreenPreview() {
    MyReviewsScreen(navController = rememberNavController())
}
