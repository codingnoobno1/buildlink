package com.example.buildlink.ui.client

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.buildlink.R
import com.example.buildlink.data.*
import com.example.buildlink.ui.components.*
import com.example.buildlink.ui.theme.BluePrimary
import com.example.buildlink.ui.theme.OrangePrimary

@Composable
fun DashboardHeader(project: Project) {
    Column {
        Text(
            text = project.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = project.address,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        // Overall Progress
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Overall Progress", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${(project.overallProgress * 100).toInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = BluePrimary
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { project.overallProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = BluePrimary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }
    }
}

@Composable
fun MetricsGrid(project: Project) {
    Column {
        Row(modifier = Modifier.fillMaxWidth()) {
            MetricTile(
                title = "Budget Overrun",
                value = "${project.budgetOverrunPercentage.toInt()}%",
                subtitle = if (project.budgetOverrunPercentage > 0) "Critical" else "On Track",
                isAlert = project.budgetOverrunPercentage > 10,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            MetricTile(
                title = "Delays",
                value = "${project.delayDays} Days",
                subtitle = "Behind Schedule",
                isAlert = project.delayDays > 5,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            MetricTile(
                title = "Next Payment",
                value = "$50k",
                subtitle = "Due in 5 days",
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            MetricTile(
                title = "Inspection",
                value = "Pending",
                subtitle = "Foundation Check",
                isAlert = true,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun PhaseTimeline(phases: List<Phase>) {
    Column {
        phases.forEach { phase ->
            var isExpanded by remember { mutableStateOf(phase.status == PhaseStatus.IN_PROGRESS) }
            
            PhaseCard(
                phaseName = phase.name,
                dates = "${phase.plannedStart} - ${phase.plannedEnd}",
                status = phase.status.name,
                progress = phase.progress,
                foreman = phase.foreman,
                isExpanded = isExpanded,
                onExpandClick = { isExpanded = !isExpanded }
            ) {
                Column {
                    // Team Members Section
                    if (phase.teamMembers.isNotEmpty()) {
                        Text(
                            text = "Assigned Team",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        phase.teamMembers.forEach { member ->
                            TeamMemberCompactCard(member)
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                    
                    // Site Photo
                    if (phase.imageUrl != null) {
                        Text(
                            text = "Latest Site Photo",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        ImageContainer(
                            imageUrl = phase.imageUrl,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    // Subtasks
                    Text(
                        text = "Tasks",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    phase.subTasks.forEach { task ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = if (task.isCompleted) Icons.Default.CheckCircle else Icons.Default.Info,
                                contentDescription = null,
                                tint = if (task.isCompleted) Color(0xFF4CAF50) else Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = task.name,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (task.isCompleted) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun TeamMemberCompactCard(member: TeamMember) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(BluePrimary.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = member.name.first().toString(),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = BluePrimary
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = member.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${member.role.name} • ${member.yearsOfExperience} yrs exp",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            // Status indicator
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(
                        when (member.status) {
                            WorkerStatus.ON_SITE -> Color(0xFF4CAF50)
                            WorkerStatus.AVAILABLE -> BluePrimary
                            WorkerStatus.BUSY -> OrangePrimary
                            WorkerStatus.ON_LEAVE -> Color.Gray
                        }
                    )
            )
        }
    }
}

@Composable
fun TeamMemberCard(member: TeamMember, onClick: () -> Unit = {}) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(BluePrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = member.name.split(" ").map { it.first() }.joinToString(""),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = BluePrimary
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = member.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = member.role.name.replace("_", " "),
                        style = MaterialTheme.typography.bodyMedium,
                        color = BluePrimary
                    )
                    Text(
                        text = member.specialty,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Status badge
                StatusChip(
                    status = member.status.name,
                    color = when (member.status) {
                        WorkerStatus.ON_SITE -> Color(0xFF4CAF50)
                        WorkerStatus.AVAILABLE -> BluePrimary
                        WorkerStatus.BUSY -> OrangePrimary
                        WorkerStatus.ON_LEAVE -> Color.Gray
                    }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))
            
            // Details
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    DetailRow(icon = Icons.Default.Star, text = "${member.rating}/5.0")
                    Spacer(modifier = Modifier.height(8.dp))
                    DetailRow(icon = Icons.Default.WorkHistory, text = "${member.yearsOfExperience} years")
                }
                
                Column(modifier = Modifier.weight(1f)) {
                    DetailRow(icon = Icons.Default.Phone, text = member.phoneNumber)
                    if (member.email != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        DetailRow(icon = Icons.Default.Email, text = member.email)
                    }
                }
            }
            
            if (member.certifications.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Certifications",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                member.certifications.forEach { cert ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = null,
                            tint = Color(0xFF4CAF50),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = cert,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }
        }
    }
}

@Composable
fun DetailRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun TeamMembersList(teamMembers: List<TeamMember>) {
    Column {
        teamMembers.forEach { member ->
            TeamMemberCard(member)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun MaterialDeliveriesList(deliveries: List<MaterialDelivery>) {
    Column {
        deliveries.forEach { material ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Material Thumbnail Placeholder
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                         if (material.imageUrl != null) {
                            // In real app: AsyncImage
                            Icon(
                                painter = painterResource(id = R.drawable.dashboard_projects), // Fallback
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            Icon(
                                painter = painterResource(id = R.drawable.dashboard_projects),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = material.materialName,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${material.vendorName} • ${material.quantity}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    Column(horizontalAlignment = Alignment.End) {
                        StatusChip(
                            status = material.status,
                            color = if (material.status == "Delivered") Color(0xFF4CAF50) else OrangePrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = material.expectedDate.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun SiteLogsList(logs: List<LogEntry>) {
    Column {
        logs.forEach { log ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (log.type == LogType.ISSUE) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.1f) else MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = when (log.type) {
                                LogType.ISSUE -> Icons.Default.Warning
                                LogType.INFO -> Icons.Default.Info
                                else -> Icons.Default.DateRange
                            },
                            contentDescription = null,
                            tint = if (log.type == LogType.ISSUE) MaterialTheme.colorScheme.error else BluePrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = log.type.name,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (log.type == LogType.ISSUE) MaterialTheme.colorScheme.error else BluePrimary
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = log.timestamp.toString(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = log.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (log.imageUrl != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        ImageContainer(
                            imageUrl = log.imageUrl,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun BOQBreakdown(boqCategories: List<BOQCategory>) {
    Column {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                boqCategories.forEachIndexed { index, boq ->
                    BOQBar(
                        category = boq.name,
                        spent = boq.spent,
                        allocated = boq.allocated
                    )
                    if (index < boqCategories.size - 1) {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}
