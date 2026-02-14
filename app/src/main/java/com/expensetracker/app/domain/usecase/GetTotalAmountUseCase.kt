package com.expensetracker.app.domain.usecase

import com.expensetracker.app.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTotalAmountUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    operator fun invoke(): Flow<Double> {
        return repository.getTotalAmount()
    }
}
