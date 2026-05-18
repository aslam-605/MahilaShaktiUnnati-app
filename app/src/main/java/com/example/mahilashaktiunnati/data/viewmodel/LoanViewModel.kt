package com.example.mahilashaktiunnati.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mahilashaktiunnati.data.Loan
import com.example.mahilashaktiunnati.data.LoanRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoanViewModel(private val loanRepository: LoanRepository) : ViewModel() {

    val allLoans: StateFlow<List<Loan>> = loanRepository.getAllLoans()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    private val _allLoansForCalculation = loanRepository.getAllLoans()
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())

    val totalOutstandingLoans: StateFlow<Double> = _allLoansForCalculation
        .map { loansList ->
            loansList.filter { !it.isPaid }
                .sumOf { it.principal + (it.principal * it.interestRate * it.timePeriod) / 100 }
        }
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, 0.0)

    val totalLoanValue: StateFlow<Double> = _allLoansForCalculation
        .map { loansList ->
            loansList.sumOf { it.principal }
        }
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, 0.0)

    private val _uiMessages = MutableSharedFlow<String>()
    val uiMessages = _uiMessages.asSharedFlow()

    fun getLoansByMember(memberId: Long): StateFlow<List<Loan>> {
        return loanRepository.getLoansByMember(memberId)
            .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.Lazily, emptyList())
    }

    fun calculateTotalWithInterest(loan: Loan): Double {
        val si = (loan.principal * loan.interestRate * loan.timePeriod) / 100
        return loan.principal + si
    }

    fun calculateMonthlyPayment(loan: Loan): Double {
        val totalAmount = calculateTotalWithInterest(loan)
        val months = loan.timePeriod
        return if (months > 0) totalAmount / months else 0.0
    }

    fun getTotalOutstandingByMember(memberLoans: List<Loan>): Double {
        return memberLoans.filter { !it.isPaid }
            .sumOf { it.principal + (it.principal * it.interestRate * it.timePeriod) / 100 }
    }

    fun addLoan(
        memberId: Long,
        principal: Double,
        interestRate: Double,
        timePeriod: Int
    ) {
        viewModelScope.launch {
            val validationResult = validateLoan(principal, interestRate, timePeriod, memberId)
            if (!validationResult.isValid) {
                _uiMessages.emit(validationResult.message)
                return@launch
            }
            runCatching {
                if (loanRepository.hasUnpaidLoans(memberId)) {
                    _uiMessages.emit("Member already has unpaid loan.")
                    return@launch
                }
                val loan = Loan(
                    memberId = memberId,
                    principal = principal,
                    interestRate = interestRate,
                    timePeriod = timePeriod,
                    isPaid = false
                )
                loanRepository.insert(loan)
            }.onFailure {
                _uiMessages.emit("Could not add loan.")
            }
        }
    }

    fun updateLoan(loan: Loan) {
        viewModelScope.launch {
            runCatching {
                loanRepository.update(loan)
            }.onFailure {
                _uiMessages.emit("Could not update loan.")
            }
        }
    }

    fun deleteLoan(loan: Loan) {
        viewModelScope.launch {
            runCatching {
                loanRepository.delete(loan)
            }.onFailure {
                _uiMessages.emit("Could not delete loan.")
            }
        }
    }

    fun markLoanAsPaid(loan: Loan) {
        viewModelScope.launch {
            runCatching {
                val paidLoan = loan.copy(isPaid = true)
                loanRepository.update(paidLoan)
            }.onFailure {
                _uiMessages.emit("Could not mark loan as paid.")
            }
        }
    }

    fun validateLoan(
        principal: Double,
        interestRate: Double,
        timePeriod: Int,
        memberId: Long
    ): LoanValidationResult {
        return when {
            memberId <= 0 -> LoanValidationResult(false, "Invalid member ID")
            principal <= 0 -> LoanValidationResult(false, "Principal amount must be greater than zero")
            interestRate < 0 -> LoanValidationResult(false, "Interest rate cannot be negative")
            interestRate > 100 -> LoanValidationResult(false, "Interest rate cannot exceed 100%")
            timePeriod <= 0 -> LoanValidationResult(false, "Time period must be at least 1 month")
            timePeriod > 360 -> LoanValidationResult(false, "Time period cannot exceed 30 years (360 months)")
            else -> LoanValidationResult(true, "Valid loan entry")
        }
    }
}

data class LoanValidationResult(
    val isValid: Boolean,
    val message: String
)
