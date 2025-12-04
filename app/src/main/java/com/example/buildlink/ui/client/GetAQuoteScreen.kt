package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun GetAQuoteScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Get a Quote Screen")
        // TODO: Implement a simplified form for potential clients to get a cost estimate.
    }
}

@Preview(showBackground = true)
@Composable
fun GetAQuoteScreenPreview() {
    GetAQuoteScreen(navController = rememberNavController())
}
