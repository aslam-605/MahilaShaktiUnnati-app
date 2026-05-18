package com.example.mahilashaktiunnati.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mahilashaktiunnati.data.Savings
import com.example.mahilashaktiunnati.data.SavingsRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SavingsViewModel(private val savingsRepository: SavingsRepository) : ViewModel() {

    val allSavings: StateFlow<List<Savings>> = savingsRepository.getAllSavings()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    private val _allSavingsForCalculation = savingsRepository.getAllSavings()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    val totalSavings: StateFlow<Double> = _allSavingsForCalculation
        .map { savingsList ->
            savingsList.filter { it.status.equals("Paid", ignoreCase = true) }
                .sumOf { it.amount }
        }
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, 0.0)

    private val _uiMessages = MutableSharedFlow<String>()
    val uiMessages = _uiMessages.asSharedFlow()

    fun getSavingsByMember(memberId: Long): StateFlow<List<Savings>> {
        return savingsRepository.getSavingsByMember(memberId)
            .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())
    }

    fun getTotalSavingsByMember(savingsList: List<Savings>): Double {
        return savingsList.filter { it.status.equals("Paid", ignoreCase = true) }
            .sumOf { it.amount }
    }

    fun addSavings(memberId: Long, amount: Double, date: Long, status: String) {
        viewModelScope.launch {
            val validation = validateSavings(amount, memberId)
            if (!validation.isValid) {
                _uiMessages.emit(validation.message)
                return@launch
            }

            runCatching {
                val savings = Savings(
                    memberId = memberId,
                    amount = amount,
                    date = date,
                    status = status
                )
                savingsRepository.insert(savings)
            }.onFailure {
                _uiMessages.emit("Could not add savings entry.")
            }
        }
    }

    fun updateSavings(savings: Savings) {
        viewModelScope.launch {
            runCatching {
                savingsRepository.update(savings)
            }.onFailure {
                _uiMessages.emit("Could not update savings entry.")
            }
        }
    }

    fun deleteSavings(savings: Savings) {
        viewModelScope.launch {
            runCatching {
                savingsRepository.delete(savings)
            }.onFailure {
                _uiMessages.emit("Could not delete savings entry.")
            }
        }
    }

    fun validateSavings(amount: Double, memberId: Long): ValidationResult {
        return when {
            amount <= 0 -> ValidationResult(false, "Amount must be greater than zero")
            memberId <= 0 -> ValidationResult(false, "Invalid member ID")
            else -> ValidationResult(true, "Valid savings entry")
        }
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val message: String
)
