package com.example.campusexpensetrack
import android.app.Application
import androidx.lifecycle.*
import com.example.campusexpensetrack.data.local.*
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val repo = ExpenseRepository(AppDatabase.getDatabase(application).expenseDao())
    val profile = repo.profile.asLiveData()
    val allExpenses = repo.allExpenses.asLiveData()
    fun saveProfile(p: UserProfileEntity) = viewModelScope.launch { repo.saveProfile(p) }
    fun insertExpense(e: ExpenseEntity) = viewModelScope.launch { repo.insertExpense(e) }
    fun deleteExpense(e: ExpenseEntity) = viewModelScope.launch { repo.deleteExpense(e) }
}
