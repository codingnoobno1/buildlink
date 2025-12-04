package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class UserProfile(val name: String, val role: String, val contact: String, val rating: Float)

@Composable
fun UserProfileScreen(navController: NavController, userId: String) {
    // In a real app, you would fetch this from a ViewModel based on the userId
    val user = UserProfile(
        name = "John Doe",
        role = "Worker",
        contact = "j.doe@example.com",
        rating = 4.8f
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(user.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(user.role, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        Text("Contact: ${user.contact}")
        Text("Rating: ${user.rating} / 5.0")
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileScreenPreview() {
    UserProfileScreen(navController = rememberNavController(), userId = "user123")
}
