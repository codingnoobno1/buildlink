package com.example.buildlink.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun KycScreen(navController: NavController, role: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "KYC Verification")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = { /* TODO: Handle Aadhaar upload */ }) {
            Text(text = "Upload Aadhaar Card")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("profile_setup/$role") }) {
            Text(text = "Submit")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KycScreenPreview() {
    KycScreen(navController = rememberNavController(), role = "client")
}
