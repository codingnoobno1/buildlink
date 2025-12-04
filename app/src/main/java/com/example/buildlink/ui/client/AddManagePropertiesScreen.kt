package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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

data class Property(val name: String, val address: String)

@Composable
fun AddManagePropertiesScreen(navController: NavController) {
    val properties = remember { mutableStateOf(listOf(
        Property("Main Residence", "123 Main St, Anytown, USA"),
        Property("Vacation Home", "456 Beach Dr, Elsewhere, USA")
    )) }
    val newPropertyName = remember { mutableStateOf("") }
    val newPropertyAddress = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Add/Manage Properties", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = newPropertyName.value,
                    onValueChange = { newPropertyName.value = it },
                    label = { Text("Property Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = newPropertyAddress.value,
                    onValueChange = { newPropertyAddress.value = it },
                    label = { Text("Address") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Button(onClick = { 
                    properties.value = properties.value + Property(newPropertyName.value, newPropertyAddress.value)
                    newPropertyName.value = ""
                    newPropertyAddress.value = ""
                }) {
                    Text("Add Property")
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(properties.value) { property ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Column {
                            Text(property.name, fontWeight = FontWeight.Bold)
                            Text(property.address)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddManagePropertiesScreenPreview() {
    AddManagePropertiesScreen(navController = rememberNavController())
}
