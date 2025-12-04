# BuildLink Application: Complete Screen & Feature Breakdown

This document outlines the comprehensive list of screens required for the full BuildLink application, organized by the 8 mandatory modules for a complete construction management system.

---

## Core Modules (Shared Across Roles)

### 1. Authentication & Onboarding (10 Screens)
1.  **Splash Screen:** App logo and name.
2.  **Role Selection Screen:** Client, Worker, Builder, Associate.
3.  **Login Screen:** Phone number/email and password.
4.  **Forgot Password Screen:** Email/phone input for reset link.
5.  **Reset Password Screen:** New password entry and confirmation.
6.  **Phone Number Screen:** For OTP-based signup.
7.  **OTP Screen:** OTP verification.
8.  **KYC Screen:** Document upload (Aadhaar, etc.) and verification.
9.  **Profile Setup Screen:** Basic user information.
10. **Welcome/Tour Screen:** Brief feature tour.

### 2. Main Navigation & Common Screens (10 Screens)
1.  **Home Screen/Dashboard:** Role-specific overview.
2.  **Projects List Screen:** List of all associated projects.
3.  **Chat List Screen:** List of all conversations.
4.  **Conversation Screen:** Real-time messaging.
5.  **Payments Overview Screen:** Summary of transactions.
6.  **Profile Screen:** View and edit personal/professional details.
7.  **Settings Screen:** App and notification settings.
8.  **Notifications Screen:** List of recent notifications.
9.  **Help & Support Screen:** FAQs and support contact.
10. **Universal Search Screen:** Search for projects, users, etc.

---

## 1. Pre-Construction Module

-   **1.1 Site Visit Module**
    1.  **Site Visit Request Screen:** Client or builder requests a site visit.
    2.  **Associate Visit Log Screen:** Associate logs details of the visit.
    3.  **Site Geotag & Images Screen:** Capture GPS location and upload site photos.
    4.  **Soil Condition Checklist:** Digital checklist for soil testing.
    5.  **Challenge Reporting Form:** Form to report initial site challenges.
-   **1.2 Architectural Drawings Module**
    6.  **Upload Floor Plans Screen:** Interface for architect/client to upload PDFs.
    7.  **Final Plan Viewer:** Read-only viewer for the approved plan.
    8.  **Drawing Revision History Screen:** A log of all drawing versions.
    9.  **Client Approval Dashboard:** Interface for the client to approve/reject drawings.
-   **1.3 Structural Design Module**
    10. **Structural Drawings Viewer:** PDF viewer for RCC, beam/column schedules.
    11. **RCC Design Approval Screen:** Interface for structural engineer/builder approval.
    12. **BOQ Integration Viewer:** Shows how structural elements link to the Bill of Quantities.
-   **1.4 Government Approvals Module**
    13. **Required Documents Checklist:** Checklist of all docs for govt. submission.
    14. **Upload Submission Proofs Screen:** Upload challans, receipts, etc.
    15. **Approval Timeline Tracker:** Visual timeline for the approval process.
    16. **Govt. Status Dashboard:** Shows the current status of all applications.

---

## 2. Builder Execution Module

1.  **Project WBS Dashboard:** View all phases (Excavation, Footing, etc.).
2.  **Phase Details Screen:** Subtasks under a specific phase.
3.  **Task Completion Form:** Mark subtasks as complete.
4.  **Delay Alert Screen:** Log and view reasons for project delays.
5.  **Daily Construction Log Form:** For daily work updates, photos, worker count, etc.
6.  **Daily Log History Screen:** A calendar view of all past logs.
7.  **Weather Log Screen:** Auto-fetched weather data for the job site.
8.  **Worker Attendance Dashboard:** Shows daily attendance summary.
9.  **QR Attendance Scanner:** Uses the camera to scan worker QR codes.
10. **Daily Wage Summary Screen:** Auto-calculated daily wages.
11. **Shift Management Screen:** Create and manage worker shifts.
12. **Material Requisition Form:** Internal form for site managers to request materials.
13. **Warehouse Stock Viewer:** Real-time view of central warehouse inventory.
14. **Material Consumption Log:** History of all materials used on site.
15. **Shortage/Wastage Reporting Form:** Report material shortages or wastage.
16. **Subcontractor Allocation Screen:** Assign work to subcontractors.
17. **Subcontractor Payment Milestone Tracker:** Track and release payments.

---

## 3. Associate / PMC (Project Manager) Module

1.  **Daily Site Visit Form:** For PMC to log their daily report.
2.  **PMC QC Checklist:** A checklist for the PMC to verify contractor work.
3.  **PMC Issue Logger:** Form to log issues and assign them to the builder.
4.  **GPS-Stamped Visit Proof Screen:** Takes a photo with a GPS/timestamp overlay.
5.  **Issue/Escalation Dashboard:** A board to track all open issues.
6.  **Issue Details Screen:** Detailed view of an issue with photos and chat history.
7.  **Client Communication Hub:** Form to send automated updates to the client.

---

## 4. QA/Quality Assurance Module

1.  **QC Checklist Templates Screen:** A library of checklists (Footing, Waterproofing, etc.).
2.  **Create/Edit Checklist Template:** Form to build new QC checklists.
3.  **Start Inspection Screen:** Select a project and a checklist to begin inspection.
4.  **Inspection Report Screen:** Shows pass/fail items for a completed inspection.
5.  **Snag List Screen:** A list of all defects found, with photos.
6.  **Assign Rework Form:** Assign a snag to a specific worker/subcontractor.
7.  **Re-inspection Scheduler:** Schedule a follow-up inspection.

---

## 5. Material Vendor / Logistics Module

1.  **Vendor Bidding Screen:** Where multiple vendors can bid on a material request.
2.  **Vendor Comparison Screen:** Compares pricing and terms from different vendors.
3.  **Vendor Approval & PO Screen:** Approve a vendor and generate a Purchase Order.
4.  **Delivery Scheduling Screen:** Schedule and track material delivery dates.
5.  **Live Delivery Tracker:** An in-app map to track the delivery vehicle.
6.  **Delivery Confirmation/GRN Screen:** Upload challan and create a Goods Received Note.
7.  **Warehouse Stock Ledger:** A detailed ledger of all incoming and outgoing stock.

---

## 6. Budget, Costing & Finance Module

1.  **Project BOQ Viewer:** A detailed, itemized view of the Bill of Quantities.
2.  **Rate Analysis Screen:** Shows the cost breakdown for a specific BOQ item.
3.  **Cost Variance Dashboard:** Graphs and alerts for Actual vs. Estimated costs.
4.  **Payment Schedule Dashboard:** View of stage-wise payment milestones.
5.  **Auto-Payment Trigger Screen:** Admin screen to configure QC-linked payments.
6.  **Escrow Management Dashboard:** View and manage funds held in escrow.

---

## 7. Drawings & Documents Module

1.  **Drawing Revisions Dashboard:** A list of all drawing versions (Rev 1, 2, 3...).
2.  **Revision Comparison Viewer:** Side-by-side view of two drawing versions.
3.  **PDF Annotation Screen:** (Optional) An advanced viewer to draw, highlight, and comment on PDFs.

---

## 8. Home Handover Module

1.  **Final Snag List Screen:** A definitive list of all final defects before handover.
2.  **Handover Checklist Screen:** A final checklist for both client and builder to sign off on.
3.  **Digital Signature Screen:** Capture signatures from client and builder.
4.  **Warranty Documents Manager:** Upload warranty cards and maintenance guides.
5.  **Maintenance Reminder Scheduler:** Set up automated service reminders.

---

## 9. Admin Backoffice Module

1.  **Full KYC Dashboard:** A central dashboard to verify builders, workers, and vendors.
2.  **Dispute Resolution Center:** A dashboard to manage and pass verdicts on all disputes.
3.  **Project Ledger Viewer:** A master ledger of all transactions across all projects.
4.  **AI Monitoring Dashboard:** View predictions for delays, cost overruns, and anomalies.
