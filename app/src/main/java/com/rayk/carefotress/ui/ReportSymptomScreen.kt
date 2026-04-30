package com.rayk.carefotress.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rayk.carefotress.data.SymptomDao
import com.rayk.carefotress.model.Severity
import com.rayk.carefotress.model.SymptomReport
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportSymptomScreen(symptomDao: SymptomDao, onReportSubmitted: () -> Unit) {
    var symptoms by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf(Severity.LOW) }
    var notes by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Report Symptoms") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = symptoms,
                onValueChange = { symptoms = it },
                label = { Text("Symptoms (e.g., Fever, Headache)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Location") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Severity Level", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Severity.values().forEach { level ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = severity == level,
                            onClick = { severity = level }
                        )
                        Text(level.name)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }

            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Additional Notes (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    scope.launch {
                        val report = SymptomReport(
                            symptoms = symptoms,
                            location = location,
                            severity = severity,
                            notes = notes
                        )
                        symptomDao.insertReport(report)
                        onReportSubmitted()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = symptoms.isNotBlank() && location.isNotBlank()
            ) {
                Text("Submit Report")
            }
        }
    }
}
