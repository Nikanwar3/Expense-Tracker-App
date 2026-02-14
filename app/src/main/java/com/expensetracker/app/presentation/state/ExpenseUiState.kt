package com.expensetracker.app.presentation.state

import com.expensetracker.app.domain.model.Expense

data class ExpenseUiState(
    val expenses: List<Expense> = emptyList(),
    val totalAmount: Double = 0.0,
    val isLoading: Boolean = false,
    val error: ExpenseError? = null
)
