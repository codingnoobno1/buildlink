package com.example.buildlink.ui.client

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class InvoiceItem(val description: String, val quantity: Int, val unitPrice: Double, val total: Double)
data class InvoiceDetails(val id: String, val date: String, val dueDate: String, val status: String, val items: List<InvoiceItem>, val totalAmount: Double)

@Composable
fun InvoiceDetailsScreen(navController: NavController, invoiceId: String) {

    val invoice = InvoiceDetails(
        id = invoiceId,
        date = "2024-07-28",
        dueDate = "2024-08-12",
        status = "Pending",
        items = listOf(
            InvoiceItem("Labor: Framing", 40, 25.0, 1000.0),
            InvoiceItem("Material: Plywood", 50, 15.0, 750.0),
            InvoiceItem("Rental: Scaffolding", 1, 500.0, 500.0)
        ),
        totalAmount = 2250.0
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F9FF))  // Paytm background tint
    ) {

        // ---------- HEADER ----------
        PaytmInvoiceHeader(invoice)

        // ---------- MAIN CONTENT ----------
        LazyColumn(
            Modifier
                .weight(1f)
                .padding(16.dp)
        ) {

            item {
                PaytmBillSummary(invoice)
                Spacer(Modifier.height(16.dp))
            }

            item {
                PaytmItemBreakdown(invoice.items)
                Spacer(Modifier.height(16.dp))
            }

            item {
                PaytmTotalRow(invoice.totalAmount)
            }
        }

        // ---------- PAY BUTTON ----------
        PaytmPayButton(amount = invoice.totalAmount)
    }
}

@Composable
fun PaytmInvoiceHeader(invoice: InvoiceDetails) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(Color(0xFF0F4EB3)) // Paytm blue
            .padding(20.dp)
    ) {
        Text(
            text = "Invoice ID: ${invoice.id}",
            color = Color.White,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Generated on ${invoice.date}",
            color = Color(0xFFBFD6FF),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun PaytmBillSummary(invoice: InvoiceDetails) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("Bill Summary",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(12.dp))

            LabelValueRow("Bill Date", invoice.date)
            LabelValueRow("Due Date", invoice.dueDate)
            LabelValueRow("Status", invoice.status)
        }
    }
}

@Composable
fun LabelValueRow(label: String, value: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.Gray)
        Text(value, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun PaytmItemBreakdown(items: List<InvoiceItem>) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("Itemized Breakdown",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(12.dp))

            items.forEach { item ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(item.description, fontWeight = FontWeight.Medium)
                        Text("${item.quantity} × ₹${item.unitPrice}", color = Color.Gray)
                    }
                    Text("₹${item.total}", fontWeight = FontWeight.Bold)
                }
                Divider()
            }
        }
    }
}

@Composable
fun PaytmTotalRow(total: Double) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            Modifier.padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Total Amount", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("₹$total", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
fun PaytmPayButton(amount: Double) {
    Button(
        onClick = { /* handle pay */ },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text("Pay Securely • ₹$amount", fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun InvoiceDetailsScreenPreview() {
    InvoiceDetailsScreen(navController = rememberNavController(), invoiceId = "INV-00123")
}
