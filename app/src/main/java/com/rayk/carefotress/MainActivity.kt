package com.rayk.carefotress

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rayk.carefotress.data.AppDatabase
import com.rayk.carefotress.ui.DashboardScreen
import com.rayk.carefotress.ui.ReportSymptomScreen
import com.rayk.carefotress.ui.ReportsListScreen
import com.rayk.carefotress.ui.theme.CareFotressTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CareFotressTheme {
                CareFortressApp()
            }
        }
    }
}

@Composable
fun CareFortressApp() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = remember { AppDatabase.getDatabase(context) }
    val symptomDao = remember { database.symptomDao() }

    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                symptomDao = symptomDao,
                onReportClick = { navController.navigate("report") },
                onViewReportsClick = { navController.navigate("reports_list") }
            )
        }
        composable("report") {
            ReportSymptomScreen(
                symptomDao = symptomDao,
                onReportSubmitted = {
                    navController.popBackStack()
                }
            )
        }
        composable("reports_list") {
            ReportsListScreen(
                symptomDao = symptomDao,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
