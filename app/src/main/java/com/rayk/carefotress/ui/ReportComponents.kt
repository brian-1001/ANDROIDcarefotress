package com.rayk.carefotress.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rayk.carefotress.model.Severity
import com.rayk.carefotress.model.SymptomReport
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ReportItem(report: SymptomReport) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = report.symptoms,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                SeverityBadge(report.severity)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Location: ${report.location}", style = MaterialTheme.typography.bodyMedium)
            if (report.notes.isNotEmpty()) {
                Text(text = "Notes: ${report.notes}", style = MaterialTheme.typography.bodySmall)
            }
            Spacer(modifier = Modifier.height(8.dp))
            val date = Date(report.timestamp)
            val format = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
            Text(
                text = format.format(date),
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun SeverityBadge(severity: Severity) {
    val color = when (severity) {
        Severity.LOW -> Color(0xFF2E7D32)
        Severity.MEDIUM -> Color(0xFFFFA500)
        Severity.HIGH -> Color.Red
    }
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = severity.name,
            color = color,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontWeight = FontWeight.Bold
        )
    }
}
