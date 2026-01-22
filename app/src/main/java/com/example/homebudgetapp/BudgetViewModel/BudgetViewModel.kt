package com.example.homebudgetapp.BudgetViewModel

import android.icu.text.CaseMap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope

import com.example.homebudgetapp.data.ExpenseDao
import com.example.homebudgetapp.data.Expenses
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class BudgetViewModel(private val dao: ExpenseDao) : ViewModel() {
    val expenses: StateFlow<List<Expenses>> = dao.getAllExpenses().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )
    fun addExpense(title: String, amount: Double){
        viewModelScope.launch {
            dao.insert(Expenses(0,title,amount))
        }
    }
    fun deleteExpense(expense: Expenses) {
        viewModelScope.launch {
            dao.delete(expense)
        }
    }

    fun updateExpense(expense: Expenses) {
        viewModelScope.launch {
            dao.update(expense)
        }
    }

}