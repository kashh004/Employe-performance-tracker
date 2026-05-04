package com.sixthsense.ept.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sixthsense.ept.ui.screens.*

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Dashboard : Screen("dashboard")
    object EmployeeDashboard : Screen("employee_dashboard/{employeeId}") {
        fun createRoute(id: Long) = "employee_dashboard/$id"
    }
    object EmployeeList : Screen("employee_list")
    object AddEmployee : Screen("add_employee")
    object EditEmployee : Screen("edit_employee/{employeeId}") {
        fun createRoute(id: Long) = "edit_employee/$id"
    }
    object EmployeeDetail : Screen("employee_detail/{employeeId}") {
        fun createRoute(id: Long) = "employee_detail/$id"
    }
    object AddTask : Screen("add_task/{employeeId}") {
        fun createRoute(id: Long) = "add_task/$id"
    }
    object AddPerformance : Screen("add_performance/{employeeId}") {
        fun createRoute(id: Long) = "add_performance/$id"
    }
    object Analytics : Screen("analytics")
    object Reports : Screen("reports")
    object Attendance : Screen("attendance/{employeeId}") {
        fun createRoute(id: Long) = "attendance/$id"
    }
    object Settings : Screen("settings")
    object Notifications : Screen("notifications")
    object Leaderboard : Screen("leaderboard")
    object Goals : Screen("goals/{employeeId}/{isAdmin}") {
        fun createRoute(employeeId: Long, isAdmin: Boolean) = "goals/$employeeId/$isAdmin"
    }
    object BatchAttendance : Screen("batch_attendance")
}

@Composable
fun EPTNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }
        composable(Screen.Login.route) {
            LoginScreen(navController = navController)
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(navController = navController)
        }
        composable(
            Screen.EmployeeDashboard.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            EmployeeDashboardScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L
            )
        }
        composable(Screen.EmployeeList.route) {
            EmployeeListScreen(navController = navController)
        }
        composable(Screen.AddEmployee.route) {
            AddEditEmployeeScreen(navController = navController, employeeId = null)
        }
        composable(
            Screen.EditEmployee.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            AddEditEmployeeScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId")
            )
        }
        composable(
            Screen.EmployeeDetail.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            EmployeeDetailScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L
            )
        }
        composable(
            Screen.AddTask.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            AddTaskScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L
            )
        }
        composable(
            Screen.AddPerformance.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            AddPerformanceScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L
            )
        }
        composable(Screen.Analytics.route) {
            AnalyticsScreen(navController = navController)
        }
        composable(Screen.Reports.route) {
            ReportsScreen(navController = navController)
        }
        composable(
            Screen.Attendance.route,
            arguments = listOf(navArgument("employeeId") { type = NavType.LongType })
        ) { backStack ->
            AttendanceScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(navController = navController)
        }
        composable(Screen.Leaderboard.route) {
            LeaderboardScreen(navController = navController)
        }
        composable(
            Screen.Goals.route,
            arguments = listOf(
                navArgument("employeeId") { type = NavType.LongType },
                navArgument("isAdmin") { type = NavType.BoolType }
            )
        ) { backStack ->
            GoalScreen(
                navController = navController,
                employeeId = backStack.arguments?.getLong("employeeId") ?: 0L,
                isAdmin = backStack.arguments?.getBoolean("isAdmin") ?: false
            )
        }
        composable(Screen.BatchAttendance.route) {
            BatchAttendanceScreen(navController = navController)
        }
    }
}
