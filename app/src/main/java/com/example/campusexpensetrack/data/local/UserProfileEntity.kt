package com.example.campusexpensetrack.data.local
import androidx.room.*

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val studentId: String,
    val fullName: String,
    val monthlyBudget: Double
)
