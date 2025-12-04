package com.example.buildlink.ui.client

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DocumentViewer(documentUrl: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // In a real app, you would use a library to render the document (e.g., PDF, image)
        Text("Displaying document from: $documentUrl")
    }
}

@Preview(showBackground = true)
@Composable
fun DocumentViewerPreview() {
    DocumentViewer(documentUrl = "https://example.com/document.pdf")
}
