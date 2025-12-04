package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun ReviewRatingForm(navController: NavController, projectId: String) {
    val rating = remember { mutableStateOf(0f) } // This would be a star rating component
    val review = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Rate Your Project", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        // TODO: Replace with a proper star rating component
        Text("Rating: ${rating.value} / 5.0")

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = review.value,
            onValueChange = { review.value = it },
            label = { Text("Write a review") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 5
        )

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { /* TODO: Submit review */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit Review")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReviewRatingFormPreview() {
    ReviewRatingForm(navController = rememberNavController(), projectId = "proj123")
}
