package com.example.buildlink.ui.preconstruction

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
fun AssociateVisitLogScreen(navController: NavController) {
    val visitDate = remember { mutableStateOf("") }
    val summary = remember { mutableStateOf("") }
    val challenges = remember { mutableStateOf("") }
    val soilIsRocky = remember { mutableStateOf(false) }
    val soilIsClay = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Log Site Visit", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = visitDate.value,
            onValueChange = { visitDate.value = it },
            label = { Text("Visit Date (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = summary.value,
            onValueChange = { summary.value = it },
            label = { Text("Summary of Visit") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = challenges.value,
            onValueChange = { challenges.value = it },
            label = { Text("Challenges Identified") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )
        Spacer(Modifier.height(16.dp))

        Text("Soil Condition", fontWeight = FontWeight.SemiBold)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = soilIsRocky.value, onCheckedChange = { soilIsRocky.value = it })
            Text("Rocky")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = soilIsClay.value, onCheckedChange = { soilIsClay.value = it })
            Text("Clay/Wet")
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = { /* TODO: Save log and navigate */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Log")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AssociateVisitLogScreenPreview() {
    AssociateVisitLogScreen(navController = rememberNavController())
}
