package com.example.buildlink.ui.preconstruction

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun SiteGeotagScreen(navController: NavController) {
    val location = remember { mutableStateOf<String?>(null) }
    val imageUri = remember { mutableStateOf<String?>(null) } // To hold the captured image URI

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Geotag & Photo", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))

        OutlinedButton(
            onClick = { /* TODO: Get current GPS location */ location.value = "19.0760° N, 72.8777° E" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.MyLocation, contentDescription = "Geotag Icon", modifier = Modifier.padding(end = 8.dp))
            Text("Capture GPS Location")
        }
        location.value?.let {
            Text("Location: $it", modifier = Modifier.padding(top = 8.dp))
        }

        Spacer(Modifier.height(32.dp))

        OutlinedButton(
            onClick = { /* TODO: Launch camera and get image URI */ imageUri.value = "file:///path/to/image.jpg" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.CameraAlt, contentDescription = "Camera Icon", modifier = Modifier.padding(end = 8.dp))
            Text("Take Site Photo")
        }
        imageUri.value?.let {
            Text("Image captured!", modifier = Modifier.padding(top = 8.dp))
            // In a real app, you would show the image thumbnail here
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { /* TODO: Save geotag and photo */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Geotag Data")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SiteGeotagScreenPreview() {
    SiteGeotagScreen(navController = rememberNavController())
}
