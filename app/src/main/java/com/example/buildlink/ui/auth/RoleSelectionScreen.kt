package com.example.buildlink.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.buildlink.R
import com.example.buildlink.ui.components.AnimatedGradientBackground
import com.example.buildlink.ui.components.RoleCard

@Composable
fun RoleSelectionScreen(navController: NavController) {
    AnimatedGradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Header
            Text(
                text = "Welcome to BuildLink",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Select your role to continue",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Role Cards
            RoleCard(
                title = "Client",
                description = "Manage your construction projects",
                iconResId = R.drawable.role_client,
                onClick = { navController.navigate("phone_number/client") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            RoleCard(
                title = "Worker",
                description = "Find and manage construction work",
                iconResId = R.drawable.role_worker,
                onClick = { navController.navigate("phone_number/worker") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            RoleCard(
                title = "Builder",
                description = "Oversee construction operations",
                iconResId = R.drawable.role_builder,
                onClick = { navController.navigate("phone_number/builder") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            RoleCard(
                title = "Associate",
                description = "Connect and collaborate on projects",
                iconResId = R.drawable.role_associate,
                onClick = { navController.navigate("phone_number/associate") }
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RoleSelectionScreenPreview() {
    RoleSelectionScreen(navController = rememberNavController())
}
