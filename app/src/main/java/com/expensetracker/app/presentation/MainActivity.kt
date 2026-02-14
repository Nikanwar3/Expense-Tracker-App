package com.expensetracker.app.presentation

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.expensetracker.app.R
import com.expensetracker.app.databinding.ActivityMainBinding
import com.expensetracker.app.domain.model.ExpenseCategory
import com.expensetracker.app.presentation.adapter.ExpenseAdapter
import com.expensetracker.app.presentation.state.ExpenseError
import com.expensetracker.app.presentation.viewmodel.ExpenseViewModel
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ExpenseViewModel by viewModels()
    private lateinit var expenseAdapter: ExpenseAdapter
    private var selectedDate: Date = Date()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupCategorySpinner()
        setupClickListeners()
        observeUiState()
    }

    private fun setupRecyclerView() {
        expenseAdapter = ExpenseAdapter { expense ->
            viewModel.deleteExpense(expense)
        }
        
        binding.rvExpenses.apply {
            adapter = expenseAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun setupCategorySpinner() {
        val categories = ExpenseCategory.values().map { it.displayName }
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }

    private fun setupClickListeners() {
        binding.btnAddExpense.setOnClickListener {
            addExpense()
        }

        binding.etDate.setOnClickListener {
            showDatePicker()
        }
        
        // Set initial date
        updateDateField()
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        calendar.time = selectedDate

        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                selectedDate = calendar.time
                updateDateField()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun updateDateField() {
        val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        binding.etDate.setText(formatter.format(selectedDate))
    }

    private fun addExpense() {
        val title = binding.etTitle.text.toString()
        val amount = binding.etAmount.text.toString()
        val categoryPosition = binding.spinnerCategory.selectedItemPosition
        val category = ExpenseCategory.values()[categoryPosition]

        viewModel.addExpense(title, amount, category, selectedDate)
        
        // Clear inputs after adding
        clearInputs()
    }

    private fun clearInputs() {
        binding.etTitle.text?.clear()
        binding.etAmount.text?.clear()
        binding.spinnerCategory.setSelection(0)
        selectedDate = Date()
        updateDateField()
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    // Update total amount
                    val formatter = NumberFormat.getCurrencyInstance(Locale.getDefault())
                    binding.tvTotalAmount.text = formatter.format(state.totalAmount)
                    
                    // Update expenses list
                    expenseAdapter.submitList(state.expenses)
                    
                    // Show/hide empty state
                    if (state.expenses.isEmpty()) {
                        binding.tvEmptyState.visibility = View.VISIBLE
                        binding.rvExpenses.visibility = View.GONE
                    } else {
                        binding.tvEmptyState.visibility = View.GONE
                        binding.rvExpenses.visibility = View.VISIBLE
                    }
                    
                    // Handle errors
                    state.error?.let { error ->
                        showError(error)
                        viewModel.clearError()
                    }
                }
            }
        }
    }

    private fun showError(error: ExpenseError) {
        val message = when (error) {
            is ExpenseError.ValidationError -> error.message
            is ExpenseError.DatabaseError -> error.message
            is ExpenseError.UnknownError -> "An unknown error occurred"
        }
        
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }
}
