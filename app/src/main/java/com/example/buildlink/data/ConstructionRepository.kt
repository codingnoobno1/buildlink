package com.example.buildlink.data

import java.time.LocalDate

object ConstructionRepository {

    fun getProjectDetails(): Project {
        val today = LocalDate.now()
        
        // Mock SubTasks
        val foundationTasks = listOf(
            SubTask("1", "Excavation", true),
            SubTask("2", "Footings", true),
            SubTask("3", "Rebar Installation", true),
            SubTask("4", "Concrete Pour", false),
            SubTask("5", "Curing", false)
        )

        val framingTasks = listOf(
            SubTask("6", "Wall Framing", false),
            SubTask("7", "Roof Trusses", false),
            SubTask("8", "Sheathing", false)
        )

        // Mock Team Members
        val teamMembers = listOf(
            TeamMember(
                id = "tm1",
                name = "Rajesh Patel",
                role = WorkerRole.PLUMBER,
                specialty = "Residential Plumbing & Drainage",
                phoneNumber = "+91 98765 43210",
                email = "rajesh.plumber@buildlink.com",
                rating = 4.8f,
                yearsOfExperience = 12,
                certifications = listOf("Licensed Plumber", "Gas Fitting Certified"),
                status = WorkerStatus.AVAILABLE
            ),
            TeamMember(
                id = "tm2",
                name = "Amit Sharma",
                role = WorkerRole.ELECTRICIAN,
                specialty = "Electrical Wiring & Panel Installation",
                phoneNumber = "+91 98765 43211",
                email = "amit.electrician@buildlink.com",
                rating = 4.9f,
                yearsOfExperience = 15,
                certifications = listOf("Licensed Electrician", "Solar Panel Installation", "Safety Certified"),
                status = WorkerStatus.ON_SITE
            ),
            TeamMember(
                id = "tm3",
                name = "Vikram Singh",
                role = WorkerRole.MASON,
                specialty = "Brickwork & Concrete Finishing",
                phoneNumber = "+91 98765 43212",
                email = null,
                rating = 4.6f,
                yearsOfExperience = 10,
                certifications = listOf("Masonry Expert"),
                status = WorkerStatus.ON_SITE
            ),
            TeamMember(
                id = "tm4",
                name = "Sunil Kumar",
                role = WorkerRole.CARPENTER,
                specialty = "Woodwork & Furniture Fitting",
                phoneNumber = "+91 98765 43213",
                email = "sunil.carpenter@buildlink.com",
                rating = 4.7f,
                yearsOfExperience = 8,
                certifications = listOf("Carpentry Certified"),
                status = WorkerStatus.AVAILABLE
            ),
            TeamMember(
                id = "tm5",
                name = "Ramesh Kumar",
                role = WorkerRole.FOREMAN,
                specialty = "Site Management & Coordination",
                phoneNumber = "+91 98765 43214",
                email = "ramesh.foreman@buildlink.com",
                rating = 4.9f,
                yearsOfExperience = 20,
                certifications = listOf("Site Supervisor License", "Safety Officer"),
                status = WorkerStatus.ON_SITE
            ),
            TeamMember(
                id = "tm6",
                name = "Priya Reddy",
                role = WorkerRole.ARCHITECT,
                specialty = "Residential Design & Planning",
                phoneNumber = "+91 98765 43215",
                email = "priya.architect@buildlink.com",
                rating = 5.0f,
                yearsOfExperience = 18,
                certifications = listOf("Registered Architect", "Green Building Certified"),
                status = WorkerStatus.AVAILABLE
            ),
            TeamMember(
                id = "tm7",
                name = "Deepak Verma",
                role = WorkerRole.PAINTER,
                specialty = "Interior & Exterior Painting",
                phoneNumber = "+91 98765 43216",
                email = null,
                rating = 4.5f,
                yearsOfExperience = 7,
                certifications = listOf("Professional Painter"),
                status = WorkerStatus.AVAILABLE
            )
        )

        // Assign team members to phases
        val foundationTeam = listOf(
            teamMembers[4], // Ramesh Kumar (Foreman)
            teamMembers[2], // Vikram Singh (Mason)
            teamMembers[1]  // Amit Sharma (Electrician)
        )

        val framingTeam = listOf(
            teamMembers[3]  // Sunil Kumar (Carpenter)
        )

        // Mock Phases
        val phases = listOf(
            Phase(
                id = "p1",
                name = "Foundation",
                plannedStart = today.minusDays(20),
                plannedEnd = today.minusDays(5),
                actualStart = today.minusDays(21),
                actualEnd = null, // Still ongoing technically or just finished
                status = PhaseStatus.IN_PROGRESS,
                progress = 0.8f,
                foreman = "Ramesh Kumar",
                approvalRequired = true,
                approvalStatus = ApprovalStatus.APPROVED,
                subTasks = foundationTasks,
                teamMembers = foundationTeam,
                imageUrl = "site_foundation" // Placeholder for generated image
            ),
            Phase(
                id = "p2",
                name = "Framing",
                plannedStart = today.minusDays(4),
                plannedEnd = today.plusDays(10),
                actualStart = null,
                actualEnd = null,
                status = PhaseStatus.PENDING,
                progress = 0.0f,
                foreman = "Suresh Singh",
                approvalRequired = true,
                approvalStatus = ApprovalStatus.PENDING,
                subTasks = framingTasks,
                teamMembers = framingTeam,
                imageUrl = "site_framing"
            ),
            Phase(
                id = "p3",
                name = "MEP Works",
                plannedStart = today.plusDays(11),
                plannedEnd = today.plusDays(25),
                actualStart = null,
                actualEnd = null,
                status = PhaseStatus.PENDING,
                progress = 0.0f,
                foreman = "Electrician Team",
                approvalRequired = false,
                approvalStatus = ApprovalStatus.NOT_REQUIRED,
                subTasks = listOf(),
                imageUrl = null
            )
        )

        // Mock BOQ
        val boq = listOf(
            BOQCategory("Civil Work", 500000.0, 350000.0),
            BOQCategory("Steel", 200000.0, 210000.0), // Overrun
            BOQCategory("Cement", 150000.0, 100000.0),
            BOQCategory("Flooring", 300000.0, 0.0),
            BOQCategory("Electrical", 100000.0, 0.0),
            BOQCategory("Plumbing", 120000.0, 0.0),
            BOQCategory("Finishing", 400000.0, 0.0)
        )

        // Mock Materials
        val materials = listOf(
            MaterialDelivery(
                id = "m1",
                materialName = "Cement Bags (50kg)",
                vendorName = "UltraTech Suppliers",
                quantity = "100 Bags",
                cost = 45000.0,
                expectedDate = today.plusDays(1),
                deliveredDate = null,
                status = "Ordered",
                imageUrl = "material_cement"
            ),
            MaterialDelivery(
                id = "m2",
                materialName = "TMT Bars (12mm)",
                vendorName = "Tata Steel",
                quantity = "500 kg",
                cost = 32000.0,
                expectedDate = today.minusDays(5),
                deliveredDate = today.minusDays(5),
                status = "Delivered",
                imageUrl = null
            )
        )

        // Mock Logs
        val logs = listOf(
            LogEntry(
                id = "l1",
                message = "Foundation concrete pour scheduled for tomorrow.",
                timestamp = today,
                type = LogType.INFO
            ),
            LogEntry(
                id = "l2",
                message = "Minor crack observed in boundary wall.",
                timestamp = today.minusDays(2),
                type = LogType.ISSUE,
                severity = IssueSeverity.LOW,
                imageUrl = "issue_crack"
            ),
            LogEntry(
                id = "l3",
                message = "Steel delivery delayed by 1 day due to rain.",
                timestamp = today.minusDays(6),
                type = LogType.MATERIAL
            )
        )

        return Project(
            id = "proj_001",
            name = "Villa Serenity",
            address = "Plot 45, Green Valley, Bangalore",
            budgetTotal = 2500000.0,
            budgetUsed = 660000.0,
            plannedEndDate = today.plusMonths(6),
            actualEndDate = null, // On track mostly
            overallProgress = 0.15f,
            phases = phases,
            boqCategories = boq,
            materialDeliveries = materials,
            logs = logs,
            allTeamMembers = teamMembers,
            imageUrl = "site_foundation"
        )
    }
}
