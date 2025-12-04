package com.example.buildlink

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.buildlink.ui.auth.*
import com.example.buildlink.ui.associate.AssociateDashboard
import com.example.buildlink.ui.builder.BuilderDashboard
import com.example.buildlink.ui.client.*
import com.example.buildlink.ui.preconstruction.AssociateVisitLogScreen
import com.example.buildlink.ui.preconstruction.SiteGeotagScreen
import com.example.buildlink.ui.preconstruction.SiteVisitRequestScreen
import com.example.buildlink.ui.theme.BuildLinkTheme
import com.example.buildlink.ui.worker.TaskDetailsScreen
import com.example.buildlink.ui.worker.TaskListScreen
import com.example.buildlink.ui.worker.WorkerDashboard
import com.example.buildlink.ui.worker.WorkerEarningsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BuildLinkTheme {
                BuildLinkApp()
            }
        }
    }
}

@Composable
fun BuildLinkApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "auth") {
        authGraph(navController)
        preConstructionGraph(navController)
        clientGraph(navController)
        workerGraph(navController) 
        composable("builder") { BuilderDashboard() } // Placeholder
        composable("associate") { AssociateDashboard() } // Placeholder
    }
}

fun NavGraphBuilder.authGraph(navController: NavController) {
    navigation(startDestination = "splash", route = "auth") {
        composable("splash") { SplashScreen(navController) }
        composable("role_selection") { RoleSelectionScreen(navController) }
        composable("phone_number/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role")
            if (role != null) { PhoneNumberScreen(navController, role) }
        }
        composable("otp/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role")
            if (role != null) { OTPScreen(navController, role) }
        }
        composable("kyc/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role")
            if (role != null) { KycScreen(navController, role) }
        }
        composable("profile_setup/{role}") { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role")
            if (role != null) { ProfileSetupScreen(navController, role) }
        }
    }
}

fun NavGraphBuilder.preConstructionGraph(navController: NavController) {
    navigation(startDestination = "site_visit_request", route = "pre_construction") {
        composable("site_visit_request") { SiteVisitRequestScreen(navController) }
        composable("associate_visit_log") { AssociateVisitLogScreen(navController) }
        composable("site_geotag") { SiteGeotagScreen(navController) }
    }
}

fun NavGraphBuilder.clientGraph(navController: NavController) {
    navigation(startDestination = "client_dashboard", route = "client") {
        composable("client_dashboard") { ClientDashboard(navController) }
        composable("project_details") { ProjectDetailsScreen() }
        composable("service_categories") { ServiceCategoriesScreen(navController) }
        composable("material_requests") { MaterialRequestsScreen(navController) } 
        composable("client_payments") { ClientPaymentsScreen(navController) } 

        composable(
            route = "service_selection/{serviceId}",
            arguments = listOf(navArgument("serviceId") { type = NavType.StringType })
        ) {
            backStackEntry ->
            val serviceId = backStackEntry.arguments?.getString("serviceId") ?: ""
            ServiceSelectionScreen(navController, serviceId)
        }

        composable(
            route = "service_request_form/{serviceId}",
            arguments = listOf(navArgument("serviceId") { type = NavType.StringType })
        ) {
            backStackEntry ->
            val serviceId = backStackEntry.arguments?.getString("serviceId") ?: ""
            ServiceRequestForm(navController, serviceId)
        }
        
        composable("material_request_form") { MaterialRequestForm(navController) } 
        composable("request_details/{requestId}") { backStackEntry -> 
            val requestId = backStackEntry.arguments?.getString("requestId") ?: ""
            RequestDetailsScreen(navController, requestId)
        }
        composable("material_request_details/{requestId}") { backStackEntry -> 
            val requestId = backStackEntry.arguments?.getString("requestId") ?: ""
            MaterialRequestDetailsScreen(navController, requestId)
        }
        
        composable("payment_dashboard") { PaymentDashboard(navController) } 
        composable("payment_history") { PaymentHistoryScreen(navController) } 
        composable("invoice_details/{invoiceId}") { backStackEntry -> 
            val invoiceId = backStackEntry.arguments?.getString("invoiceId") ?: ""
            InvoiceDetailsScreen(navController, invoiceId)
        }

        composable("document_upload") { DocumentUploadScreen(navController) } 
        composable("document_viewer/{documentUrl}") { backStackEntry -> 
            val documentUrl = backStackEntry.arguments?.getString("documentUrl") ?: ""
            DocumentViewer(documentUrl)
        }
        composable("user_profile/{userId}") { backStackEntry -> 
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            UserProfileScreen(navController, userId)
        }
        composable("review_rating_form/{projectId}") { backStackEntry -> 
            val projectId = backStackEntry.arguments?.getString("projectId") ?: ""
            ReviewRatingForm(navController, projectId)
        }
        composable("my_reviews") { MyReviewsScreen(navController) } 
        composable("project_gallery") { ProjectGalleryScreen(navController) } 

        composable("budget_tracker") { BudgetTrackerScreen(navController) } 
        composable("milestone_tracker") { MilestoneTrackerScreen(navController) } 
        composable("add_manage_properties") { AddManagePropertiesScreen(navController) } 
        composable("team_overview") { TeamOverviewScreen(navController) } 
        composable("change_order_request_form") { ChangeOrderRequestForm(navController) } 
        composable("change_order_list") { ChangeOrderListScreen(navController) } 
        composable("get_a_quote") { GetAQuoteScreen(navController) } 
        composable("saved_items") { SavedItemsScreen(navController) } 
        composable("refer_a_friend") { ReferAFriendScreen(navController) } 
    }
}

fun NavGraphBuilder.workerGraph(navController: NavController) {
    navigation(startDestination = "worker_dashboard", route = "worker") {
        composable("worker_dashboard") { WorkerDashboard(navController) }
        composable("task_list") { TaskListScreen(navController) } // New
        composable("task_details/{taskId}") { backStackEntry -> // New
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            TaskDetailsScreen(navController, taskId)
        }
        composable("worker_earnings") { WorkerEarningsScreen(navController) } // New
    }
}