package com.expensetracker.app.domain.repository

import com.expensetracker.app.domain.model.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getAllExpenses(): Flow<List<Expense>>
    suspend fun insertExpense(expense: Expense)
    suspend fun deleteExpense(expense: Expense)
    fun getTotalAmount(): Flow<Double>
}
