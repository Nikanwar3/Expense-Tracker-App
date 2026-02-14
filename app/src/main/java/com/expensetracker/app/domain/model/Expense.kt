package com.expensetracker.app.domain.model

import java.util.Date

data class Expense(
    val id: Long = 0,
    val title: String,
    val amount: Double,
    val category: ExpenseCategory,
    val date: Date
)
