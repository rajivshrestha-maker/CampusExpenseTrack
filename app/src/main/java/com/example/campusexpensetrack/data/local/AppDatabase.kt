package com.example.campusexpensetrack.data.local
import android.content.Context
import androidx.room.*

@Database(entities = [UserProfileEntity::class, ExpenseEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "expense_database")
                .fallbackToDestructiveMigration().build().also { INSTANCE = it }
        }
    }
}
