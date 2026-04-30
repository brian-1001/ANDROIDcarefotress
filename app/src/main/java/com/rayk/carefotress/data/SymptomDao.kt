package com.rayk.carefotress.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rayk.carefotress.model.SymptomReport
import kotlinx.coroutines.flow.Flow

@Dao
interface SymptomDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: SymptomReport)

    @Query("SELECT * FROM symptom_reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<SymptomReport>>
}
