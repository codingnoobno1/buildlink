package com.example.buildlink.ui.client

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Summarize
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

// --- Data Models ---

data class ProjectDetailsState(
    val projectName: String,
    val providerName: String,
    val startDate: String,
    val endDate: String?,
    val progress: Int,
    val status: String,
    val milestones: List<Milestone>,
    val budget: BudgetInfo,
    val documents: List<DocumentItem>,
    val workers: List<String>,
    val materialsCount: Int,
)

data class Milestone(
    val title: String,
    val dueDate: String,
    val completed: Boolean,
    val progress: Int,
    val description: String,
    val status: String // "Completed", "In Progress", "Delayed"
)

data class BudgetInfo(
    val total: Double,
    val paid: Double,
    val pending: Double,
    val materialCost: Double,
    val laborCost: Double,
    val miscCost: Double
)

data class DocumentItem(
    val name: String,
    val url: String,
    val type: String, // pdf, jpg, png
    val uploadedAt: String
)

data class TabItemData(val title: String, val icon: ImageVector)

// --- Main Composable ---

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ProjectDetailsScreen() {
    // Dummy state for preview and initial implementation
    val state = ProjectDetailsState(
        projectName = "Modern Kitchen Renovation",
        providerName = "BuildLink Construction",
        startDate = "2024-07-10",
        endDate = "2024-09-15",
        progress = 65,
        status = "In Progress",
        milestones = listOf(
            Milestone("Foundation", "2024-07-15", true, 100, "", "Completed"),
            Milestone("Framing", "2024-07-25", true, 100, "", "Completed"),
            Milestone("Plumbing & Electrical", "2024-08-10", false, 50, "", "In Progress"),
            Milestone("Final Inspection", "2024-09-05", false, 0, "", "Delayed")
        ),
        budget = BudgetInfo(20000.0, 12000.0, 8000.0, 8500.0, 10000.0, 1500.0),
        documents = listOf(
            DocumentItem("Contract.pdf", "", "pdf", "2024-07-01"),
            DocumentItem("Blueprint_v2.pdf", "", "pdf", "2024-07-05"),
            DocumentItem("Progress_Photo.jpg", "", "jpg", "2024-08-01")
        ),
        workers = listOf("John Doe", "Jane Smith", "Peter Jones"),
        materialsCount = 25
    )

    val tabs = listOf(
        TabItemData("Summary", Icons.Filled.Summarize),
        TabItemData("Timeline", Icons.Filled.Timeline),
        TabItemData("Budget", Icons.Filled.AccountBalanceWallet),
        TabItemData("Documents", Icons.Filled.Article)
    )
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {

        // ---- Tabs ----
        TabRow(selectedTabIndex = pagerState.currentPage) {
            tabs.forEachIndexed { index, item ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = { coroutineScope.launch { pagerState.animateScrollToPage(index) } },
                    text = {
                        Text(
                            text = item.title,
                            fontWeight = if (pagerState.currentPage == index) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    icon = { Icon(item.icon, contentDescription = item.title) }
                )
            }
        }

        // ---- Pager ----
        HorizontalPager(state = pagerState) { page ->
            when (page) {
                0 -> SummaryTab(state)
                1 -> TimelineTab(state.milestones)
                2 -> BudgetTab(state.budget)
                3 -> DocumentsTab(state.documents)
            }
        }
    }
}

// --- Tab Implementations ---

@Composable
fun SummaryTab(state: ProjectDetailsState) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
        // Header
        item {
            Text(state.projectName, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("Provided by: ${state.providerName}", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
            Spacer(Modifier.height(12.dp))
            Row {
                Text("Start: ${state.startDate}", style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.width(16.dp))
                Text("End: ${state.endDate ?: "Not Set"}", style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(16.dp))
        }

        // Progress & Status
        item {
            Text("Overall Progress: ${state.progress}%", fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = state.progress / 100f,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            StatusChip(state.status)
            Spacer(Modifier.height(24.dp))
        }

        // Stats
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatCard(label = "Workers", value = state.workers.size.toString(), modifier = Modifier.weight(1f))
                StatCard(label = "Materials", value = state.materialsCount.toString(), modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
        }

        // Milestones
        item {
            Text("Milestones", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
        }

        items(state.milestones) { m ->
            MilestoneSummaryCard(m)
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Text(text = value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MilestoneSummaryCard(m: Milestone) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(m.title, fontWeight = FontWeight.Bold)
            Text("Due: ${m.dueDate}")
            Text("Status: ${m.status}")
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(progress = m.progress / 100f)
        }
    }
}

@Composable
fun StatusChip(status: String) {
    val backgroundColor = when (status.lowercase()) {
        "in progress" -> Color(0xFFFFF9C4)
        "completed" -> Color(0xFFC8E6C9)
        "delayed" -> Color(0xFFFFCDD2)
        else -> Color.LightGray
    }
    Surface(color = backgroundColor, shape = CircleShape) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun TimelineTab(milestones: List<Milestone>) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            Text("Project Timeline", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        items(milestones.size) { index ->
            val m = milestones[index]
            Row(verticalAlignment = Alignment.Top) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    TimelineDot(status = m.status)
                    if (index != milestones.size - 1) {
                        TimelineLine(modifier = Modifier.height(80.dp) // Increased height for better spacing
                        )
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.padding(bottom = 16.dp)) {
                    Text(m.title, fontWeight = FontWeight.Bold)
                    Text("Due: ${m.dueDate}", style = MaterialTheme.typography.bodySmall)
                    Text("Progress: ${m.progress}%", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun TimelineDot(status: String) {
    val dotColor = when (status.lowercase()) {
        "completed" -> Color(0xFF4CAF50)
        "in progress" -> Color(0xFFFFC107)
        "delayed" -> Color(0xFFF44336)
        else -> Color.Gray
    }
    Box(
        modifier = Modifier
            .size(18.dp)
            .background(dotColor, shape = CircleShape)
    )
}

@Composable
fun TimelineLine(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .width(2.dp)
            .background(Color.LightGray)
    )
}

@Composable
fun BudgetTab(budget: BudgetInfo) {
    LazyColumn(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        item {
            Text("Budget & Expenses", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }

        item {
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    BudgetRow("Total Budget", budget.total, MaterialTheme.colorScheme.primary)
                    Divider(Modifier.padding(vertical = 8.dp))
                    BudgetRow("Paid", budget.paid, Color(0xFF4CAF50))
                    BudgetRow("Pending", budget.pending, Color(0xFFFFC107))
                }
            }
            Spacer(Modifier.height(24.dp))
        }

        item {
            Text("Cost Breakdown", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(8.dp))
        }

        item {
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 2.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    BudgetRow("Materials", budget.materialCost)
                    BudgetRow("Labor", budget.laborCost)
                    BudgetRow("Miscellaneous", budget.miscCost)
                }
            }
            Spacer(Modifier.height(24.dp))
        }

        item {
            Button(onClick = { /* TODO */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Download Invoice History")
            }
        }
    }
}

@Composable
fun BudgetRow(label: String, amount: Double, color: Color = Color.Unspecified) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontWeight = FontWeight.SemiBold)
        Text("₹${String.format("%.2f", amount)}", fontWeight = FontWeight.Bold, color = color)
    }
}

@Composable
fun DocumentsTab(list: List<DocumentItem>) {
    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            Text("Project Documents", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
        }
        items(list) { doc ->
            DocumentCard(doc)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun DocumentCard(doc: DocumentItem) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (doc.type) {
                    "pdf" -> Icons.Filled.PictureAsPdf
                    "jpg", "png" -> Icons.Filled.Image
                    else -> Icons.Filled.Article
                },
                contentDescription = "File type icon",
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(doc.name, fontWeight = FontWeight.Bold)
                Text("Uploaded: ${doc.uploadedAt}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            Button(onClick = { /* TODO: Open document */ }) {
                Text("Open")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProjectDetailsScreenPreview() {
    ProjectDetailsScreen()
}
