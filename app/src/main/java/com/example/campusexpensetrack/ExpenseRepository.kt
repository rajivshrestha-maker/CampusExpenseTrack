package com.example.campusexpensetrack
import com.example.campusexpensetrack.data.local.*

class ExpenseRepository(private val dao: ExpenseDao) {
    val profile = dao.getProfile()
    val allExpenses = dao.getAllExpenses()
    suspend fun saveProfile(p: UserProfileEntity) = dao.insertProfile(p)
    suspend fun insertExpense(e: ExpenseEntity) = dao.insertExpense(e)
    suspend fun deleteExpense(e: ExpenseEntity) = dao.deleteExpense(e)
}
