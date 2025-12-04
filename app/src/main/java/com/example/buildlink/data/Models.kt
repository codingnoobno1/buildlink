package com.example.buildlink.data

import java.time.LocalDate

enum class PhaseStatus {
    PENDING, IN_PROGRESS, COMPLETED, DELAYED
}

enum class ApprovalStatus {
    NOT_REQUIRED, PENDING, APPROVED, REJECTED
}

enum class LogType {
    INFO, ISSUE, MATERIAL, WORK
}

enum class IssueSeverity {
    LOW, MEDIUM, HIGH, CRITICAL
}

enum class WorkerRole {
    FOREMAN, PLUMBER, ELECTRICIAN, MASON, CARPENTER, PAINTER, LABORER, ARCHITECT, ENGINEER
}

enum class WorkerStatus {
    AVAILABLE, ON_SITE, ON_LEAVE, BUSY
}

data class TeamMember(
    val id: String,
    val name: String,
    val role: WorkerRole,
    val specialty: String,
    val phoneNumber: String,
    val email: String?,
    val rating: Float, // 0.0 to 5.0
    val yearsOfExperience: Int,
    val certifications: List<String>,
    val status: WorkerStatus,
    val photoUrl: String? = null
)

data class Project(
    val id: String,
    val name: String,
    val address: String,
    val budgetTotal: Double,
    val budgetUsed: Double,
    val plannedEndDate: LocalDate,
    val actualEndDate: LocalDate?,
    val overallProgress: Float, // 0.0 to 1.0
    val phases: List<Phase>,
    val boqCategories: List<BOQCategory>,
    val materialDeliveries: List<MaterialDelivery>,
    val logs: List<LogEntry>,
    val allTeamMembers: List<TeamMember> = listOf(),
    val imageUrl: String? = null
) {
    val budgetOverrunPercentage: Float
        get() = if (budgetTotal > 0) ((budgetUsed - budgetTotal) / budgetTotal * 100).toFloat().coerceAtLeast(0f) else 0f

    val delayDays: Long
        get() {
            val target = actualEndDate ?: LocalDate.now()
            return java.time.temporal.ChronoUnit.DAYS.between(plannedEndDate, target).coerceAtLeast(0)
        }
}

data class Phase(
    val id: String,
    val name: String,
    val plannedStart: LocalDate,
    val plannedEnd: LocalDate,
    val actualStart: LocalDate?,
    val actualEnd: LocalDate?,
    val status: PhaseStatus,
    val progress: Float, // 0.0 to 1.0
    val foreman: String,
    val approvalRequired: Boolean,
    val approvalStatus: ApprovalStatus,
    val subTasks: List<SubTask>,
    val teamMembers: List<TeamMember> = listOf(),
    val imageUrl: String? = null
)

data class SubTask(
    val id: String,
    val name: String,
    val isCompleted: Boolean
)

data class BOQCategory(
    val name: String,
    val allocated: Double,
    val spent: Double
)

data class MaterialDelivery(
    val id: String,
    val materialName: String,
    val vendorName: String,
    val quantity: String,
    val cost: Double,
    val expectedDate: LocalDate,
    val deliveredDate: LocalDate?,
    val status: String, // "Ordered", "Delivered", "Delayed"
    val imageUrl: String? = null
)

data class LogEntry(
    val id: String,
    val message: String,
    val timestamp: LocalDate,
    val type: LogType,
    val severity: IssueSeverity? = null,
    val phaseId: String? = null,
    val imageUrl: String? = null
)
