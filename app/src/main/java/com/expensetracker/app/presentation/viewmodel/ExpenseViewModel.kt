package com.expensetracker.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expensetracker.app.domain.model.Expense
import com.expensetracker.app.domain.model.ExpenseCategory
import com.expensetracker.app.domain.usecase.AddExpenseUseCase
import com.expensetracker.app.domain.usecase.DeleteExpenseUseCase
import com.expensetracker.app.domain.usecase.GetAllExpensesUseCase
import com.expensetracker.app.domain.usecase.GetTotalAmountUseCase
import com.expensetracker.app.presentation.state.ExpenseError
import com.expensetracker.app.presentation.state.ExpenseUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val getAllExpensesUseCase: GetAllExpensesUseCase,
    private val addExpenseUseCase: AddExpenseUseCase,
    private val deleteExpenseUseCase: DeleteExpenseUseCase,
    private val getTotalAmountUseCase: GetTotalAmountUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExpenseUiState())
    val uiState: StateFlow<ExpenseUiState> = _uiState.asStateFlow()

    init {
        loadExpenses()
        loadTotalAmount()
    }

    private fun loadExpenses() {
        viewModelScope.launch {
            getAllExpensesUseCase()
                .catch { e ->
                    _uiState.update { 
                        it.copy(
                            error = ExpenseError.DatabaseError(
                                e.message ?: "Failed to load expenses"
                            )
                        )
                    }
                }
                .collect { expenses ->
                    _uiState.update { it.copy(expenses = expenses, error = null) }
                }
        }
    }

    private fun loadTotalAmount() {
        viewModelScope.launch {
            getTotalAmountUseCase()
                .catch { e ->
                    _uiState.update { 
                        it.copy(
                            error = ExpenseError.DatabaseError(
                                e.message ?: "Failed to calculate total"
                            )
                        )
                    }
                }
                .collect { total ->
                    _uiState.update { it.copy(totalAmount = total) }
                }
        }
    }

    fun addExpense(
        title: String,
        amount: String,
        category: ExpenseCategory,
        date: Date
    ) {
        // Validation
        val validationError = validateExpense(title, amount)
        if (validationError != null) {
            _uiState.update { it.copy(error = validationError) }
            return
        }

        viewModelScope.launch {
            try {
                val expense = Expense(
                    title = title.trim(),
                    amount = amount.toDouble(),
                    category = category,
                    date = date
                )
                addExpenseUseCase(expense)
                _uiState.update { it.copy(error = null) }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        error = ExpenseError.DatabaseError(
                            e.message ?: "Failed to add expense"
                        )
                    )
                }
            }
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            try {
                deleteExpenseUseCase(expense)
                _uiState.update { it.copy(error = null) }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        error = ExpenseError.DatabaseError(
                            e.message ?: "Failed to delete expense"
                        )
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    private fun validateExpense(title: String, amount: String): ExpenseError? {
        return when {
            title.isBlank() -> ExpenseError.ValidationError("Title cannot be empty")
            amount.isBlank() -> ExpenseError.ValidationError("Amount cannot be empty")
            amount.toDoubleOrNull() == null -> ExpenseError.ValidationError("Invalid amount")
            amount.toDouble() <= 0 -> ExpenseError.ValidationError("Amount must be greater than 0")
            else -> null
        }
    }
}
