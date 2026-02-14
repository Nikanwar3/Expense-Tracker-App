package com.expensetracker.app.data.repository

import com.expensetracker.app.data.local.dao.ExpenseDao
import com.expensetracker.app.data.local.entity.toDomain
import com.expensetracker.app.data.local.entity.toEntity
import com.expensetracker.app.domain.model.Expense
import com.expensetracker.app.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao
) : ExpenseRepository {
    
    override fun getAllExpenses(): Flow<List<Expense>> {
        return expenseDao.getAllExpenses().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense.toEntity())
    }
    
    override suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense.toEntity())
    }
    
    override fun getTotalAmount(): Flow<Double> {
        return expenseDao.getTotalAmount().map { it ?: 0.0 }
    }
}
