package com.example.buildlink.ui.client

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.buildlink.data.ConstructionRepository
import com.example.buildlink.data.Project
import com.example.buildlink.ui.components.AnimatedGradientBackground
import com.example.buildlink.ui.theme.BluePrimary
import com.example.buildlink.ui.theme.OrangePrimary
import kotlinx.coroutines.launch

data class DashboardTab(
    val title: String,
    val icon: ImageVector
)

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ClientDashboard(navController: NavController) {
    val project = remember { ConstructionRepository.getProjectDetails() }
    
    val tabs = listOf(
        DashboardTab("Overview", Icons.Default.Dashboard),
        DashboardTab("Projects", Icons.Default.Construction),
        DashboardTab("Team", Icons.Default.People),
        DashboardTab("Finance", Icons.Default.AccountBalance),
        DashboardTab("Activity", Icons.Default.Notifications)
    )
    
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val coroutineScope = rememberCoroutineScope()

    AnimatedGradientBackground {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = "BuildLink",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = project.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Notifications */ }) {
                            Badge(
                                containerColor = OrangePrimary
                            ) {
                                Text("3")
                            }
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Notifications"
                            )
                        }
                        IconButton(onClick = { /* Settings */ }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* Quick add */ },
                    containerColor = BluePrimary
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Quick Action",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            },
            containerColor = MaterialTheme.colorScheme.background.copy(alpha = 0f)
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Tab Row
                TabRow(
                    selectedTabIndex = pagerState.currentPage,
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                    contentColor = BluePrimary
                ) {
                    tabs.forEachIndexed { index, tab ->
                        Tab(
                            selected = pagerState.currentPage == index,
                            onClick = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            },
                            text = { Text(tab.title) },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.title
                                )
                            }
                        )
                    }
                }

                // Content Pager
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.weight(1f)
                ) { page ->
                    when (page) {
                        0 -> OverviewTab(project, navController)
                        1 -> ProjectsTab(project, navController)
                        2 -> TeamTab(project, navController)
                        3 -> FinanceTab(project, navController)
                        4 -> ActivityTab(project, navController)
                    }
                }
            }
        }
    }
}

@Composable
fun OverviewTab(project: Project, navController: NavController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Welcome Section
        Text(
            text = "Welcome Back!",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Here's your project overview",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Project Summary Card
        DashboardHeader(project = project)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Critical Alerts
        if (project.budgetOverrunPercentage > 10 || project.delayDays > 5) {
            SectionHeader(
                icon = Icons.Default.Warning,
                title = "Critical Alerts"
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            if (project.budgetOverrunPercentage > 10) {
                AlertCard(
                    title = "Budget Overrun",
                    message = "Project is ${project.budgetOverrunPercentage.toInt()}% over budget",
                    severity = AlertSeverity.ERROR
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            if (project.delayDays > 5) {
                AlertCard(
                    title = "Schedule Delay",
                    message = "Project is ${project.delayDays} days behind schedule",
                    severity = AlertSeverity.WARNING
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Key Metrics
        SectionHeader(
            icon = Icons.Default.Analytics,
            title = "Key Metrics"
        )
        Spacer(modifier = Modifier.height(12.dp))
        MetricsGrid(project = project)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Quick Actions
        SectionHeader(
            icon = Icons.Default.TouchApp,
            title = "Quick Actions"
        )
        Spacer(modifier = Modifier.height(12.dp))
        QuickActionsGrid(navController)
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ProjectsTab(project: Project, navController: NavController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        SectionHeader(
            icon = Icons.Default.Timeline,
            title = "Construction Timeline"
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        PhaseTimeline(phases = project.phases)
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun TeamTab(project: Project, navController: NavController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        SectionHeader(
            icon = Icons.Default.People,
            title = "Project Team"
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        // Team statistics
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${project.allTeamMembers.size}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = BluePrimary
                    )
                    Text(
                        text = "Total Members",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${project.allTeamMembers.count { it.status == com.example.buildlink.data.WorkerStatus.ON_SITE }}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = androidx.compose.ui.graphics.Color(0xFF4CAF50)
                    )
                    Text(
                        text = "On Site",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    val avgRating = if (project.allTeamMembers.isNotEmpty()) 
                        project.allTeamMembers.map { it.rating }.average() 
                    else 0.0
                    Text(
                        text = "%.1f".format(avgRating),
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = OrangePrimary
                    )
                    Text(
                        text = "Avg Rating",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Team members list
        TeamMembersList(teamMembers = project.allTeamMembers)
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun FinanceTab(project: Project, navController: NavController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Budget Summary
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Total Budget",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            text = "₹${project.budgetTotal.toInt()}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Spent",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            text = "₹${project.budgetUsed.toInt()}",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (project.budgetOverrunPercentage > 0) 
                                MaterialTheme.colorScheme.error 
                            else 
                                MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionHeader(
            icon = Icons.Default.AccountBalance,
            title = "Budget Breakdown (BOQ)"
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        BOQBreakdown(boqCategories = project.boqCategories)
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ActivityTab(project: Project, navController: NavController) {
    val scrollState = rememberScrollState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        SectionHeader(
            icon = Icons.Default.LocalShipping,
            title = "Material Deliveries"
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        MaterialDeliveriesList(deliveries = project.materialDeliveries)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        SectionHeader(
            icon = Icons.Default.Warning,
            title = "Site Logs & Issues"
        )
        Spacer(modifier = Modifier.height(12.dp))
        
        SiteLogsList(logs = project.logs)
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

enum class AlertSeverity {
    INFO, WARNING, ERROR
}

@Composable
fun AlertCard(
    title: String,
    message: String,
    severity: AlertSeverity
) {
    val containerColor = when (severity) {
        AlertSeverity.ERROR -> MaterialTheme.colorScheme.errorContainer
        AlertSeverity.WARNING -> MaterialTheme.colorScheme.tertiaryContainer
        AlertSeverity.INFO -> MaterialTheme.colorScheme.primaryContainer
    }
    
    val icon = when (severity) {
        AlertSeverity.ERROR -> Icons.Default.Error
        AlertSeverity.WARNING -> Icons.Default.Warning
        AlertSeverity.INFO -> Icons.Default.Info
    }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = BluePrimary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
    HorizontalDivider(
        thickness = 2.dp,
        color = BluePrimary.copy(alpha = 0.3f)
    )
}

@Composable
fun QuickActionsGrid(navController: NavController) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            QuickActionCard(
                icon = Icons.Default.Chat,
                title = "Messages",
                subtitle = "5 unread",
                onClick = { navController.navigate("chat") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            QuickActionCard(
                icon = Icons.Default.Payment,
                title = "Payments",
                subtitle = "1 pending",
                onClick = { navController.navigate("client_payments") },
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            QuickActionCard(
                icon = Icons.Default.Description,
                title = "Documents",
                subtitle = "View all",
                onClick = { /* Documents */ },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            QuickActionCard(
                icon = Icons.Default.Support,
                title = "Support",
                subtitle = "Get help",
                onClick = { /* Support */ },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun QuickActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = BluePrimary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClientDashboardPreview() {
    ClientDashboard(navController = rememberNavController())
}
