package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun DocumentUploadScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Upload Document", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))

        // In a real app, this would trigger a file picker
        Button(onClick = { /* TODO: Trigger file picker */ }) {
            Text("Select File")
        }

        // Placeholder for selected file name
        Text("No file selected", modifier = Modifier.padding(16.dp))

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { /* TODO: Upload file and navigate back */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Upload")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DocumentUploadScreenPreview() {
    DocumentUploadScreen(navController = rememberNavController())
}
