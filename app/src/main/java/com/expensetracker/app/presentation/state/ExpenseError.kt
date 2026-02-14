package com.expensetracker.app.presentation.state

sealed class ExpenseError {
    data class ValidationError(val message: String) : ExpenseError()
    data class DatabaseError(val message: String) : ExpenseError()
    data object UnknownError : ExpenseError()
}
