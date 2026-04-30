package com.rayk.carefotress.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import java.util.UUID

@Entity(tableName = "symptom_reports")
data class SymptomReport(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val symptoms: String, // Changed from List<String> to String for Room simplicity
    val severity: Severity = Severity.LOW,
    val location: String,
    val timestamp: Long = System.currentTimeMillis(),
    val notes: String = ""
)

enum class Severity {
    LOW, MEDIUM, HIGH
}
