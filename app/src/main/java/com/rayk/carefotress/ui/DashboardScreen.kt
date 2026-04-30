package com.rayk.carefotress.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rayk.carefotress.data.SymptomDao
import com.rayk.carefotress.model.Severity
import com.rayk.carefotress.model.SymptomReport
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    symptomDao: SymptomDao,
    onReportClick: () -> Unit,
    onViewReportsClick: () -> Unit
) {
    val reports by symptomDao.getAllReports().collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Dashboard", fontWeight = FontWeight.Bold) },
                actions = {
                    TextButton(onClick = onViewReportsClick) {
                        Text("My Reports")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onReportClick,
                icon = { Icon(Icons.Default.Warning, contentDescription = null) },
                text = { Text("Report Symptoms") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                RiskSummaryCard()
            }
            item {
                Text(
                    text = "My Recent Reports",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            if (reports.isEmpty()) {
                item {
                    Text("No reports yet. Stay safe!", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
            } else {
                items(reports.take(3)) { report ->
                    ReportItem(report)
                }
                item {
                    TextButton(onClick = onViewReportsClick) {
                        Text("View All My Reports")
                    }
                }
            }
            item {
                Text(
                    text = "Nearby Alerts",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            items(3) { index ->
                AlertItem(
                    title = if (index == 0) "Malaria Warning" else "Dengue Alert",
                    location = "Central Region",
                    riskLevel = if (index == 0) "HIGH" else "MEDIUM",
                    color = if (index == 0) Color.Red else Color(0xFFFFA500)
                )
            }
        }
    }
}

@Composable
fun RiskSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Community Risk Level",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.DarkGray
            )
            Text(
                text = "LOW",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2E7D32)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Last updated: Just now",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun AlertItem(title: String, location: String, riskLevel: String, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = location, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
            Box(
                modifier = Modifier
                    .background(color.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(text = riskLevel, color = color, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}
